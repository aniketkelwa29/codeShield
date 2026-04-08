package com.codeshield.ui

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.codeshield.R
import com.codeshield.manager.AlertManager

class ScamAlertActivity : AppCompatActivity() {

    private lateinit var alertManager: AlertManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_scam_alert)

        alertManager = AlertManager(this)

        val detectedContent = findViewById<TextView>(R.id.detected_content)
        val endCallBtn = findViewById<Button>(R.id.alert_end_call_btn)
        val ignoreBtn = findViewById<Button>(R.id.alert_ignore_btn)

        // Get alert message from intent
        val alertMessage = intent.getStringExtra("alert_message") ?: "Suspicious activity detected"
        detectedContent.text = alertMessage

        // Trigger alert vibration and sound
        alertManager.triggerCombinedAlert()

        endCallBtn.setOnClickListener {
            // Simulate ending call
            finishAffinity()
        }

        ignoreBtn.setOnClickListener {
            // Dismiss alert but continue monitoring
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        alertManager.stopAlertSound()
    }
}
