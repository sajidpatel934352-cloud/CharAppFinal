package com.charface.talklock

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import android.graphics.Color

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setBackgroundColor(Color.parseColor("#0B0F1A"))
        layout.setPadding(50, 100, 50, 50)
        layout.gravity = android.view.Gravity.CENTER

        val title = TextView(this)
        title.text = "CHAR"
        title.setTextColor(Color.WHITE)
        title.textSize = 40f
        title.gravity = android.view.Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Face Talk Lock"
        subtitle.setTextColor(Color.parseColor("#00D9A6"))
        subtitle.textSize = 20f
        subtitle.gravity = android.view.Gravity.CENTER
        subtitle.setPadding(0, 0, 0, 50)
        layout.addView(subtitle)

        val status = TextView(this)
        status.text = "Status: 🔒 Locked"
        status.setTextColor(Color.parseColor("#9AA5C4"))
        status.textSize = 18f
        status.gravity = android.view.Gravity.CENTER
        status.setPadding(0, 0, 0, 40)
        layout.addView(status)

        val btnUnlock = Button(this)
        btnUnlock.text = "Unlock"
        btnUnlock.setBackgroundColor(Color.parseColor("#6C5CE7"))
        btnUnlock.setTextColor(Color.WHITE)
        btnUnlock.setOnClickListener {
            status.text = "Status: ✅ Unlocked!"
            status.setTextColor(Color.parseColor("#00D9A6"))
            btnUnlock.text = "Unlocked"
            btnUnlock.isEnabled = false
        }
        layout.addView(btnUnlock)

        setContentView(layout)
    }
}
