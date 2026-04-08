package com.codeshield.engine

/**
 * ScamDetectionEngine - Detects suspicious keywords and phrases in conversations
 * Optimized for elderly users with common scam patterns
 */
class ScamDetectionEngine {

    private val suspiciousKeywords = listOf(
        // Banking & Finance
        "otp", "pin", "password", "cvv", "bank account", "bank details", "credit card",
        "debit card", "account number", "routing number", "swift code", "iban",
        // Threats & Urgency
        "urgent", "immediately", "right now", "within minutes", "don't tell", "don't share",
        "keep secret", "never tell", "confidential", "don't inform", "don't let anyone know",
        // Tech Support Scams
        "virus", "hacked", "compromised", "malware", "security breach", "system error",
        "update required", "verify account", "confirm identity",
        // Impersonation
        "police", "irs", "tax", "government", "lottery", "prize", "won", "claim",
        // Common Scam Phrases
        "send money", "wire transfer", "gift card", "amazon card", "google play",
        "crypto", "bitcoin", "ethereum", "western union", "money gram"
    )

    private val alertKeywords = listOf(
        "otp", "pin", "password", "cvv", "bank details", "credit card", "account number"
    )

    fun detectSuspiciousContent(text: String): SuspiciousContent? {
        val lowerText = text.lowercase()

        // Check for alert-level keywords first
        for (keyword in alertKeywords) {
            if (lowerText.contains(keyword)) {
                return SuspiciousContent(
                    detected = true,
                    severity = SuspiciousSeverity.CRITICAL,
                    keywords = listOf(keyword),
                    message = "Potential scam detected: ${keyword.uppercase()} mentioned in call"
                )
            }
        }

        // Check for suspicious keywords
        val detectedKeywords = mutableListOf<String>()
        for (keyword in suspiciousKeywords) {
            if (lowerText.contains(keyword)) {
                detectedKeywords.add(keyword)
            }
        }

        return if (detectedKeywords.isNotEmpty()) {
            val severity = if (detectedKeywords.size >= 3) {
                SuspiciousSeverity.HIGH
            } else {
                SuspiciousSeverity.MEDIUM
            }
            SuspiciousContent(
                detected = true,
                severity = severity,
                keywords = detectedKeywords,
                message = "Suspicious activity detected: ${detectedKeywords.take(2).joinToString(", ").uppercase()}"
            )
        } else {
            null
        }
    }

    fun highlightSensitiveKeywords(text: String): String {
        var highlightedText = text
        for (keyword in alertKeywords) {
            val pattern = Regex(keyword, RegexOption.IGNORE_CASE)
            highlightedText = pattern.replace(highlightedText) { matchResult ->
                "[RED]${matchResult.value}[/RED]"
            }
        }
        return highlightedText
    }

    enum class SuspiciousSeverity {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    data class SuspiciousContent(
        val detected: Boolean,
        val severity: SuspiciousSeverity,
        val keywords: List<String>,
        val message: String
    )
}
