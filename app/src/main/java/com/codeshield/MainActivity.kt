package com.codeshield

import android.Manifest
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.codeshield.service.CallDetectionService
import com.codeshield.util.CallHistoryItem
import java.util.*
import android.view.ViewGroup

class MainActivity : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences
    private var isProtectionEnabled = false
    private lateinit var statusText: TextView
    private lateinit var statusIndicator: TextView
    private lateinit var toggleButton: Button
    private lateinit var historyContainer: LinearLayout

    companion object {
        private const val PERMISSION_REQUEST_CODE = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        sharedPreferences = getSharedPreferences("CodeShield", MODE_PRIVATE)
        statusText = findViewById(R.id.status_text)
        statusIndicator = findViewById(R.id.status_indicator)
        toggleButton = findViewById(R.id.toggle_protection_btn)
        historyContainer = findViewById(R.id.history_container)

        // Request permissions
        requestRequiredPermissions()

        // Check current protection status
        isProtectionEnabled = sharedPreferences.getBoolean("protection_enabled", false)
        updateUI()

        // Load call history
        loadCallHistory()

        // Toggle Protection Button
        toggleButton.setOnClickListener {
            isProtectionEnabled = !isProtectionEnabled
            sharedPreferences.edit().apply {
                putBoolean("protection_enabled", isProtectionEnabled)
                apply()
            }
            updateUI()

            if (isProtectionEnabled) {
                startCallDetectionService()
            } else {
                stopCallDetectionService()
            }
        }
    }

    private fun updateUI() {
        if (isProtectionEnabled) {
            statusText.text = getString(R.string.protection_enabled)
            statusText.setTextColor(resources.getColor(R.color.green_success, null))
            statusIndicator.background = ContextCompat.getDrawable(this, R.drawable.status_indicator_on)
            toggleButton.text = getString(R.string.disable_protection)
            toggleButton.setBackgroundResource(R.drawable.btn_protection_disable)
        } else {
            statusText.text = getString(R.string.protection_disabled)
            statusText.setTextColor(resources.getColor(R.color.alert_red, null))
            statusIndicator.background = ContextCompat.getDrawable(this, R.drawable.status_indicator_off)
            toggleButton.text = getString(R.string.enable_protection)
            toggleButton.setBackgroundResource(R.drawable.btn_protection_toggle)
        }
    }

    private fun loadCallHistory() {
        // Sample call history data
        val now = Calendar.getInstance().timeInMillis
        val twoHoursAgo = now - (2 * 60 * 60 * 1000)
        val nineHoursAgo = now - (9 * 60 * 60 * 1000)
        val oneDayAgo = now - (24 * 60 * 60 * 1000)

        val sampleHistory = listOf(
            CallHistoryItem(
                phoneNumber = "+91 9876543210",
                timestamp = now,
                status = CallHistoryItem.CallStatus.WARNING,
                detectedKeywords = listOf("OTP", "Bank Details")
            ),
            CallHistoryItem(
                phoneNumber = "+91 9123456789",
                timestamp = twoHoursAgo,
                status = CallHistoryItem.CallStatus.WARNING,
                detectedKeywords = listOf("PIN")
            ),
            CallHistoryItem(
                phoneNumber = "Mom",
                callerName = "Mom (Known Number)",
                timestamp = nineHoursAgo,
                status = CallHistoryItem.CallStatus.SAFE,
                detectedKeywords = emptyList()
            ),
            CallHistoryItem(
                phoneNumber = "+91 9711223344",
                timestamp = oneDayAgo,
                status = CallHistoryItem.CallStatus.BLOCKED_HIGH_RISK,
                detectedKeywords = listOf("OTP", "CVV", "Password")
            )
        )

        displayCallHistory(sampleHistory)
    }

    private fun displayCallHistory(history: List<CallHistoryItem>) {
        // History is displayed in the layout (activity_main.xml) with sample data
        // In future enhancement: Replace with RecyclerView for dynamic data
        // For now: UI has hardcoded sample call history items
    }

    private fun startCallDetectionService() {
        try {
            val intent = Intent(this, CallDetectionService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(intent)
            } else {
                startService(intent)
            }
        } catch (e: Exception) {
            // Service might not be available or permissions not granted
            isProtectionEnabled = false
            updateUI()
        }
    }

    private fun stopCallDetectionService() {
        val intent = Intent(this, CallDetectionService::class.java)
        stopService(intent)
    }

    private fun requestRequiredPermissions() {
        val permissions = arrayOf(
            Manifest.permission.READ_CALL_LOG,
            Manifest.permission.READ_PHONE_STATE,
            Manifest.permission.RECORD_AUDIO,
            Manifest.permission.VIBRATE
        )

        val permissionsToRequest = mutableListOf<String>()
        for (permission in permissions) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    permission
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                permissionsToRequest.add(permission)
            }
        }

        if (permissionsToRequest.isNotEmpty()) {
            ActivityCompat.requestPermissions(
                this,
                permissionsToRequest.toTypedArray(),
                PERMISSION_REQUEST_CODE
            )
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_REQUEST_CODE) {
            // Check if all permissions are granted
            val allGranted = grantResults.all { it == PackageManager.PERMISSION_GRANTED }
            if (allGranted) {
                // All permissions granted, proceed
                loadCallHistory()
            } else {
                // Some permissions denied, disable protection
                isProtectionEnabled = false
                updateUI()
            }
        }
    }
}

