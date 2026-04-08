package com.codeshield.util

import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan

/**
 * TextFormatting - Utility for text formatting and styling
 */
object TextFormatting {

    /**
     * Highlight specific keywords in text with a given color
     */
    fun highlightKeywords(
        text: String,
        keywords: List<String>,
        color: Int
    ): SpannableString {
        val spannableString = SpannableString(text)

        for (keyword in keywords) {
            val regex = Regex(keyword, RegexOption.IGNORE_CASE)
            regex.findAll(text).forEach { matchResult ->
                spannableString.setSpan(
                    ForegroundColorSpan(color),
                    matchResult.range.first,
                    matchResult.range.last + 1,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
        }

        return spannableString
    }

    /**
     * Check if text contains sensitive keywords
     */
    fun containsSensitiveKeywords(text: String): Boolean {
        val sensitiveKeywords = listOf(
            "otp", "pin", "password", "cvv", "bank details",
            "credit card", "account number", "social security"
        )

        return sensitiveKeywords.any { keyword ->
            text.contains(keyword, ignoreCase = true)
        }
    }

    /**
     * Extract first sentence from text
     */
    fun getFirstSentence(text: String): String {
        val sentenceEnd = text.indexOf(". ")
        return if (sentenceEnd != -1) {
            text.substring(0, sentenceEnd + 1)
        } else {
            text
        }
    }
}
