package com.codeshield.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.app.Notification
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.telephony.PhoneStateListener
import android.telephony.TelephonyManager
import androidx.core.app.NotificationCompat
import com.codeshield.MainActivity
import com.codeshield.R

/**
 * CallDetectionService - Monitors incoming calls
 * SAFE & STABLE: Uses simple PhoneStateListener with error handling
 */
class CallDetectionService : Service() {

    private var telephonyManager: TelephonyManager? = null
    private var phoneStateListener: PhoneStateListener? = null

    override fun onCreate() {
        super.onCreate()
        telephonyManager = getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            createNotificationChannel()
            startForeground(NOTIFICATION_ID, createNotification())
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startListeningForCalls()
        return START_STICKY
    }

    @Suppress("DEPRECATION")
    private fun startListeningForCalls() {
        phoneStateListener = object : PhoneStateListener() {
            override fun onCallStateChanged(state: Int, incomingNumber: String?) {
                super.onCallStateChanged(state, incomingNumber)
                when (state) {
                    TelephonyManager.CALL_STATE_RINGING -> {
                        showCallNotification(incomingNumber ?: "Unknown")
                    }
                    TelephonyManager.CALL_STATE_IDLE -> {
                        // Call ended - do nothing
                    }
                    TelephonyManager.CALL_STATE_OFFHOOK -> {
                        // Call in progress - do nothing
                    }
                }
            }
        }
        
        try {
            @Suppress("DEPRECATION")
            telephonyManager?.listen(phoneStateListener, PhoneStateListener.LISTEN_CALL_STATE)
        } catch (@Suppress("UNUSED_PARAMETER") e: Exception) {
            // Silent fail - permissions might not be granted
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            @Suppress("DEPRECATION")
            telephonyManager?.listen(phoneStateListener, PhoneStateListener.LISTEN_NONE)
        } catch (@Suppress("UNUSED_PARAMETER") e: Exception) {
            // Already stopped
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "CodeShield",
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel)
        }
    }

    private fun createNotification(): Notification {
        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this, 0, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("CodeShield")
            .setContentText("Active")
            .setSmallIcon(R.drawable.ic_launcher)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .build()
    }

    private fun showCallNotification(phoneNumber: String) {
        try {
            val manager = getSystemService(NotificationManager::class.java)
            val notification = NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("Incoming Call")
                .setContentText(phoneNumber)
                .setSmallIcon(R.drawable.ic_launcher)
                .setAutoCancel(true)
                .build()
            manager?.notify(CALL_NOTIFICATION_ID, notification)
        } catch (@Suppress("UNUSED_PARAMETER") e: Exception) {
            // Silent fail
        }
    }

    companion object {
        private const val NOTIFICATION_ID = 1
        private const val CALL_NOTIFICATION_ID = 2
        private const val CHANNEL_ID = "codeshield"
    }
}
