package com.charface.talklock

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.EditText
import android.widget.Button
import android.widget.LinearLayout
import android.graphics.Color
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setBackgroundColor(Color.parseColor("#0B0F1A"))
        layout.setPadding(50, 100, 50, 50)
        layout.gravity = android.view.Gravity.CENTER

        val input = EditText(this)
        input.hint = "Ask AI..."
        input.setTextColor(Color.WHITE)
        layout.addView(input)
        val btnAsk = Button(this)
        btnAsk.text = "Ask AI"
        layout.addView(btnAsk)

        val response = TextView(this)
        response.text = "AI reply..."
        response.setTextColor(Color.GREEN)
        layout.addView(response)

        setContentView(layout)

        btnAsk.setOnClickListener {
            val q = input.text.toString()
            if (q.isNotEmpty()) {
                response.text = "Thinking..."
                askAI(q, response)
            }
        }
    }

    private fun askAI(q: String, resView: TextView) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val client = okhttp3.OkHttpClient()
                val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=${BuildConfig.GEMINI_API_KEY}"
                
                val json = "{\"contents\": [{\"parts\":[{\"text\": \"$q\"}]}]}"
                val body = okhttp3.RequestBody.create("application/json".toMediaType(), json)
                val request = okhttp3.Request.Builder().url(url).post(body).build()

                val res = client.newCall(request).execute()
                val resStr = res.body?.string()

                val text = org.json.JSONObject(resStr ?: "").getJSONArray("candidates")
                    .getJSONObject(0).getJSONObject("content")
                    .getJSONArray("parts").getJSONObject(0).getString("text")

                runOnUiThread {
                    responseView.text = text
                }
            } catch (e: Exception) {
                runOnUiThread {
                    responseView.text = "Error: ${e.localizedMessage ?: "Unknown error"}"
                }
            }
        }
    }
}
