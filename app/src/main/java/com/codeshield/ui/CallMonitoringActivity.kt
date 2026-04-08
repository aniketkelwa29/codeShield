package com.codeshield.ui

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.codeshield.R
import com.codeshield.engine.ScamDetectionEngine

class CallMonitoringActivity : AppCompatActivity() {

    private val scamDetectionEngine = ScamDetectionEngine()
    private lateinit var transcriptionText: TextView
    private lateinit var endCallBtn: Button
    private var conversationText = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_call_monitoring)

        transcriptionText = findViewById(R.id.transcription_text)
        endCallBtn = findViewById(R.id.end_call_btn)

        endCallBtn.setOnClickListener {
            finish()
        }

        // Simulate live transcription (in real app, integrate with speech-to-text)
        simulateLiveTranscription()
    }

    private fun simulateLiveTranscription() {
        val sampleTranscriptions = listOf(
            "Hello, how are you today?",
            "I'm calling from your bank",
            "We need to verify your account",
            "Can you provide your OTP?",
            "Don't share this with anyone",
            "Your account has been compromised",
            "Please transfer money immediately"
        )

        var index = 0
        val handler = Handler(Looper.getMainLooper())

        fun addTranscription() {
            if (index < sampleTranscriptions.size) {
                conversationText += sampleTranscriptions[index] + "\n"
                updateTranscriptionDisplay(conversationText)
                index++
                handler.postDelayed({ addTranscription() }, 3000) // Add new text every 3 seconds
            }
        }

        addTranscription()
    }

    private fun updateTranscriptionDisplay(text: String) {
        val spannableString = SpannableString(text)

        // Highlight sensitive keywords in red
        val keywords = listOf("OTP", "PIN", "bank details", "account", "password", "money")
        for (keyword in keywords) {
            val regex = Regex(keyword, RegexOption.IGNORE_CASE)
            var startIndex = 0
            regex.findAll(text, startIndex).forEach { matchResult ->
                spannableString.setSpan(
                    ForegroundColorSpan(android.graphics.Color.RED),
                    matchResult.range.first,
                    matchResult.range.last + 1,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
        }

        transcriptionText.text = spannableString

        // Check for suspicious content
        val suspicious = scamDetectionEngine.detectSuspiciousContent(text)
        if (suspicious != null && suspicious.detected) {
            when (suspicious.severity) {
                ScamDetectionEngine.SuspiciousSeverity.CRITICAL -> {
                    showScamAlert(suspicious.message)
                }
                else -> {
                    // Show non-critical alerts if needed
                }
            }
        }
    }

    private fun showScamAlert(message: String) {
        val intent = android.content.Intent(this, ScamAlertActivity::class.java)
        intent.putExtra("alert_message", message)
        intent.flags = android.content.Intent.FLAG_ACTIVITY_NEW_TASK or
                android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent)
    }
}
