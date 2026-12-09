package com.charface.talklock

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import android.widget.EditText
import android.graphics.Color
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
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
        layout.setPadding(40, 80, 40, 40)
        layout.gravity = android.view.Gravity.CENTER_HORIZONTAL

        val title = TextView(this)
        title.text = "CHAR AI"
        title.setTextColor(Color.WHITE)
        title.textSize = 32f
        title.setPadding(0, 0, 0, 30)
        layout.addView(title)

        val input = EditText(this)
        input.hint = "Type your question..."
        input.setTextColor(Color.WHITE)
        input.setHintTextColor(Color.GRAY)input.setBackgroundColor(Color.parseColor("#151B2E"))
        input.setPadding(20, 20, 20, 20)
        layout.addView(input)

        val btnAsk = Button(this)
        btnAsk.text = "Ask AI"
        btnAsk.setBackgroundColor(Color.parseColor("#6C5CE7"))
        btnAsk.setTextColor(Color.WHITE)
        layout.addView(btnAsk)

        val responseText = TextView(this)
        responseText.text = "AI response will appear here..."
        responseText.setTextColor(Color.parseColor("#00D9A6"))
        responseText.textSize = 16f
        responseText.setPadding(0, 30, 0, 30)
        layout.addView(responseText)

        btnAsk.setOnClickListener {
            val query = input.text.toString()
            if (query.isNotEmpty()) {
                responseText.text = "Thinking..."
                askGemini(query, responseText)
            }
        }

        setContentView(layout)
    }

    // Gemini AI से सवाल पूछने का फंक्शनprivate fun askGemini(prompt: String, responseView: TextView) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val apiKey = BuildConfig.GEMINI_API_KEY
                if (apiKey.isEmpty() || apiKey == "null") {
                    withContext(Dispatchers.Main) { responseView.text = "API Key missing!" }
                    return@launch
                }

                val client = OkHttpClient()
                val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-pro:generateContent?key=$apiKey"
                
                val jsonBody = """
                    {
                      "contents": [{
                        "parts":[{"text": "$prompt"}]
                      }]
                    }
                """.trimIndent()

                val body = jsonBody.toRequestBody("application/json".toMediaType())
                val request = Request.Builder().url(url).post(body).build()

                val response = client.newCall(request).execute()
                val responseStr = response.body?.string()

                val jsonObj = JSONObject(responseStr ?: "")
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
