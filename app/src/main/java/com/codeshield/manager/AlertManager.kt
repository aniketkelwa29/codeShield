package com.codeshield.manager
import com.codeshield.R
import android.content.Context
import android.media.MediaPlayer
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager


/**
 * AlertManager - Handles vibration and audio alerts for scam detection
 */
class AlertManager(private val context: Context) {

    private var mediaPlayer: MediaPlayer? = null

    fun triggerAlertVibration() {
        val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager =
                context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            vibratorManager.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val vibrationPattern = longArrayOf(0, 500, 200, 500, 200, 500)
            vibrator.vibrate(
                VibrationEffect.createWaveform(
                    vibrationPattern,
                    -1
                )
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(longArrayOf(0, 500, 200, 500), -1)
        }
    }

    fun triggerAlertSound() {
        try {
            val soundUri = android.net.Uri.parse(
                "android.resource://" + context.packageName + "/" + R.raw.notification
            )

            mediaPlayer = MediaPlayer()
            mediaPlayer?.setDataSource(context, soundUri)
            mediaPlayer?.prepare()
            mediaPlayer?.start()

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    fun stopAlertSound() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }

    fun triggerCombinedAlert() {
        triggerAlertVibration()
        triggerAlertSound()
    }
}
