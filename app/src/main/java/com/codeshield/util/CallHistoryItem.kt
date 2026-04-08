package com.codeshield.util

import java.text.SimpleDateFormat
import java.util.*

data class CallHistoryItem(
    val phoneNumber: String,
    val callerName: String? = null,
    val timestamp: Long, // milliseconds since epoch
    val status: CallStatus,
    val detectedKeywords: List<String> = emptyList()
) {
    enum class CallStatus {
        SAFE,              // No suspicious keywords
        WARNING,           // Some keywords detected
        BLOCKED_HIGH_RISK  // Blocked due to high risk
    }

    fun getFormattedTime(): String {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = timestamp
        val formatter = SimpleDateFormat("MMM dd, HH:mm a", Locale.getDefault())
        return formatter.format(calendar.time)
    }

    fun getKeywordDisplay(): String {
        return if (detectedKeywords.isNotEmpty()) {
            "Keywords: ${detectedKeywords.joinToString(", ")}"
        } else {
            "No suspicious keywords detected"
        }
    }

    fun getStatusIcon(): String {
        return when (status) {
            CallStatus.SAFE -> "✅"
            CallStatus.WARNING -> {
                if (detectedKeywords.size > 1) "🚨" else "⚠️"
            }
            CallStatus.BLOCKED_HIGH_RISK -> "🚫"
        }
    }

    fun getDisplayName(): String {
        return callerName ?: phoneNumber
    }
}