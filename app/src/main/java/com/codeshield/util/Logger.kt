package com.codeshield.util

import android.util.Log

/**
 * Logger - Simple logging utility for debugging
 */
object Logger {
    private const val TAG = "CodeShield"

    fun d(message: String) {
        Log.d(TAG, message)
    }

    fun i(message: String) {
        Log.i(TAG, message)
    }

    fun w(message: String) {
        Log.w(TAG, message)
    }

    fun e(message: String, exception: Exception? = null) {
        Log.e(TAG, message, exception)
    }
}
