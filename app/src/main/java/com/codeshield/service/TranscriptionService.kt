package com.codeshield.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.speech.RecognitionListener
import android.speech.SpeechRecognizer
import com.codeshield.engine.ScamDetectionEngine

/**
 * TranscriptionService - Transcribes call audio and sends for scam detection
 */
class TranscriptionService : Service() {

    private var speechRecognizer: SpeechRecognizer? = null
    private val scamDetectionEngine = ScamDetectionEngine()
    private var isListening = false

    override fun onCreate() {
        super.onCreate()
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this)
        speechRecognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: android.os.Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onError(error: Int) {
                when (error) {
                    SpeechRecognizer.ERROR_AUDIO -> {}
                    SpeechRecognizer.ERROR_CLIENT -> {}
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> {}
                    SpeechRecognizer.ERROR_NETWORK -> {}
                    SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> {}
                    SpeechRecognizer.ERROR_NO_MATCH -> {}
                    SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> {}
                    SpeechRecognizer.ERROR_SERVER -> {}
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> {}
                }
            }

            override fun onResults(results: android.os.Bundle?) {
                results?.let {
                    val matches = it.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    matches?.firstOrNull()?.let { transcribedText ->
                        processTranscription(transcribedText)
                    }
                }
            }

            override fun onPartialResults(partialResults: android.os.Bundle?) {}
            override fun onEvent(eventType: Int, params: android.os.Bundle?) {}
        })
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startTranscription()
        return START_STICKY
    }

    private fun startTranscription() {
        if (!isListening) {
            isListening = true
            val intent = android.content.Intent(android.speech.RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
            intent.putExtra(
                android.speech.RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                android.speech.RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            intent.putExtra(android.speech.RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            speechRecognizer?.startListening(intent)
        }
    }

    private fun processTranscription(text: String) {
        // Check for scam patterns
        val suspicious = scamDetectionEngine.detectSuspiciousContent(text)
        if (suspicious != null && suspicious.detected) {
            // Broadcast suspicious content detected
            val intent = Intent(ACTION_SUSPICIOUS_CONTENT_DETECTED)
            intent.putExtra("message", suspicious.message)
            intent.putExtra("severity", suspicious.severity.toString())
            sendBroadcast(intent)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        speechRecognizer?.stopListening()
        speechRecognizer?.destroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        const val ACTION_SUSPICIOUS_CONTENT_DETECTED = "com.codeshield.SUSPICIOUS_CONTENT_DETECTED"
    }
}
