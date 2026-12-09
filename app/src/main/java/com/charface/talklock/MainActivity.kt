package com.charface.talklock

import android.content.Intent
import android.hardware.camera2.CameraManager
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button
import android.graphics.Color
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    
    private var isTorchOn = false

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
        btnUnlock.text = "Unlock with Face / PIN"
        btnUnlock.setBackgroundColor(Color.parseColor("#6C5CE7"))
        btnUnlock.setTextColor(Color.WHITE)
        btnUnlock.setOnClickListener {
            showBiometricPrompt(status, btnUnlock)
        }
        layout.addView(btnUnlock)

        val btnTorch = Button(this)
        btnTorch.text = "💡 Toggle Flashlight"
        btnTorch.setBackgroundColor(Color.parseColor("#151B2E"))
        btnTorch.setTextColor(Color.WHITE)
        btnTorch.setOnClickListener {
            toggleTorch()
        }
        layout.addView(btnTorch)

        val btnYoutube = Button(this)
        btnYoutube.text = "▶️ Open YouTube"
        btnYoutube.setBackgroundColor(Color.parseColor("#FF0000"))
        btnYoutube.setTextColor(Color.WHITE)
        btnYoutube.setOnClickListener {
            openApp("com.google.android.youtube")
        }
        layout.addView(btnYoutube)

        setContentView(layout)
    }
    private fun showBiometricPrompt(status: TextView, btnUnlock: Button) {
        val executor = ContextCompat.getMainExecutor(this)
        val biometricPrompt = BiometricPrompt(this, executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    status.text = "Status: ✅ Unlocked!"
                    status.setTextColor(Color.parseColor("#00D9A6"))
                    btnUnlock.text = "UNLOCKED"
                    btnUnlock.isEnabled = false
                }
            })

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("CHAR Face Talk Lock")
            .setSubtitle("Confirm your identity")
            .setAllowedAuthenticators(BiometricManager.Authenticators.BIOMETRIC_STRONG or BiometricManager.Authenticators.DEVICE_CREDENTIAL)
            .build()

        biometricPrompt.authenticate(promptInfo)
    }

    private fun toggleTorch() {
        try {
            val cameraManager = getSystemService(CAMERA_SERVICE) as CameraManager
            val cameraId = cameraManager.cameraIdList[0]
            isTorchOn = !isTorchOn
            cameraManager.setTorchMode(cameraId, isTorchOn)
        } catch (e: Exception) {
            }
    }

    private fun openApp(packageName: String) {
        try {
            val intent = packageManager.getLaunchIntentForPackage(packageName)
            if (intent != null) {
                startActivity(intent)
            }
        } catch (e: Exception) {
        }
    }
}
