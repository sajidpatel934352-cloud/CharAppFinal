package com.charface.talklock

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import android.widget.EditText
import android.graphics.Color
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setBackgroundColor(Color.parseColor("#0B0F1A"))
        layout.setPadding(50, 100, 50, 50)
        layout.gravity = android.view.Gravity.CENTER

        val title = TextView(this)
        title.text = "CHAR AI"
        title.setTextColor(Color.WHITE)
        title.textSize = 40f
        layout.addView(title)

        val input = EditText(this)
        input.hint = "Ask me anything..."
        input.setTextColor(Color.WHITE)
        input.setHintTextColor(Color.GRAY)
        layout.addView(input)val btnAsk = Button(this)
        btnAsk.text = "Ask AI"
        btnAsk.setBackgroundColor(Color.parseColor("#6C5CE7"))
        btnAsk.setTextColor(Color.WHITE)
        layout.addView(btnAsk)

        val response = TextView(this)
        response.text = "AI reply will appear here..."
        response.setTextColor(Color.parseColor("#00D9A6"))
        response.textSize = 18f
        response.setPadding(0, 40, 0, 0)
        layout.addView(response)

        setContentView(layout)

        btnAsk.setOnClickListener {
            val question = input.text.toString()
            if (question.isNotEmpty()) {
                response.text = "Thinking..."
                askAI(question, response)
            }
        }
    }

    private fun askAI(question: String, responseView: TextView) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val apiKey = BuildConfig.GEMINI_API_KEY
                val client = OkHttpClient()
                val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-pro:generateContent?key=$apiKey"
                val json = "{\"contents\": [{\"parts\":[{\"text\": \"$question\"}]}]}"
                val body = json.toRequestBody("application/json".toMediaType())
                val request = Request.Builder().url(url).post(body).build()
                val res = client.newCall(request).execute()
                val resStr = res.body?.string()
                
                val jsonObj = JSONObject(resStr ?: "")
                val text = jsonObj.getJSONArray("candidates")
                    .getJSONObject(0)
                    .getJSONObject("content")
                    .getJSONArray("parts")
                    .getJSONObject(0)
                    .getString("text")
                    
                withContext(Dispatchers.Main) {
                    responseView.text = text
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    responseView.text = "Error: ${e.message}"
                }
            }
        }
    }
}
