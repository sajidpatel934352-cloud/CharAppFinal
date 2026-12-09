package com.charface.talklock

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.EditText
import android.widget.Button
import android.widget.LinearLayout
import android.graphics.Color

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
input.setHintTextColor(Color.GRAY)
layout.addView(input)

val btnAsk = Button(this)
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
                response.text = "AI is thinking..."
                askAI(question, response)
            }
        }
    }

    private fun askAI(question: String, responseView: TextView) {
        responseView.text = "AI reply for: $question\n\n(API code will be added next)"
    }
}
