package com.codeshield.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import com.codeshield.R

class CallDetectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_call_detection)

        val yesBtn = findViewById<Button>(R.id.yes_btn)
        val noBtn = findViewById<Button>(R.id.no_btn)

        yesBtn.setOnClickListener {
            // Enable protection for this call and move to monitoring screen
            val intent = android.content.Intent(this, CallMonitoringActivity::class.java)
            startActivity(intent)
            finish()
        }

        noBtn.setOnClickListener {
            // Dismiss and continue call without protection
            finish()
        }
    }
}
