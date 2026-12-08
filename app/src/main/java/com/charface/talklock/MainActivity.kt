package com.charface.talklock

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.graphics.Color

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val textView = TextView(this)
        textView.text = "CHAR Face Talk Lock\nAPK is Working!"
        textView.setTextColor(Color.WHITE)
        textView.textSize = 24f
        textView.setBackgroundColor(Color.parseColor("#0B0F1A"))
        textView.setPadding(50, 100, 50, 50)
        
        setContentView(textView)
    }
}
