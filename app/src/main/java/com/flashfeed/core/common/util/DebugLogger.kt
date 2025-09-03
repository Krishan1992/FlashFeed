package com.flashfeed.core.common.util

import android.util.Log
import com.flashfeed.BuildConfig

/**
 * Debug logging utility that only logs in debug builds.
 * Provides methods to track recompositions and other debug information.
 */
object DebugLogger {
    
    private const val TAG = "FlashFeed_Debug"
    
    /**
     * Logs a debug message only if the app is in debug mode.
     * @param message The message to log
     * @param tag Optional custom tag, defaults to "FlashFeed_Debug"
     */
    fun d(message: String, tag: String = TAG) {
        if (BuildConfig.DEBUG) {
            Log.d(tag, message)
        }
    }
    
    /**
     * Logs recomposition information for a specific component.
     * @param componentType The type of component that recomposed
     */
    fun logRecomposition(componentType: String) {
        if (BuildConfig.DEBUG) {
            Log.d("RECOMPOSE_ITEM", componentType)
        }
    }
    
    /**
     * Logs state changes for debugging.
     * @param componentName The name of the component
     * @param stateName The name of the state that changed
     * @param oldValue The previous value
     * @param newValue The new value
     */
    fun logStateChange(componentName: String, stateName: String, oldValue: Any?, newValue: Any?) {
        if (BuildConfig.DEBUG) {
            Log.d(TAG, "📊 [$componentName] $stateName: $oldValue → $newValue")
        }
    }
    
    /**
     * Logs performance metrics.
     * @param operation The operation being measured
     * @param duration The duration in milliseconds
     */
    fun logPerformance(operation: String, duration: Long) {
        if (BuildConfig.DEBUG) {
            Log.d(TAG, "⏱️ [$operation] took ${duration}ms")
        }
    }
    
    /**
     * Logs general debug information with a custom tag.
     * @param tag Custom tag for this log
     * @param message The message to log
     */
    fun logWithTag(tag: String, message: String) {
        if (BuildConfig.DEBUG) {
            Log.d(tag, message)
        }
    }
}
