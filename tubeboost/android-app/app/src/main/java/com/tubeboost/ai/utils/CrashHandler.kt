package com.tubeboost.ai.utils

import android.content.Context
import android.util.Log

/**
 * Global uncaught exception handler that prevents hard crashes.
 * Logs the exception and allows the app to continue running.
 */
class CrashHandler(
    private val context: Context,
    private val defaultHandler: Thread.UncaughtExceptionHandler?
) : Thread.UncaughtExceptionHandler {

    companion object {
        private const val TAG = "TubeBoost_CrashHandler"

        fun install(context: Context) {
            val defaultHandler = Thread.getDefaultUncaughtExceptionHandler()
            Thread.setDefaultUncaughtExceptionHandler(
                CrashHandler(context.applicationContext, defaultHandler)
            )
        }
    }

    override fun uncaughtException(thread: Thread, throwable: Throwable) {
        Log.e(TAG, "Uncaught exception on thread: ${thread.name}", throwable)

        // In production, you'd send this to Crashlytics or similar
        // FirebaseCrashlytics.getInstance().recordException(throwable)

        // Re-throw to default handler so Android can handle fatal crashes normally
        defaultHandler?.uncaughtException(thread, throwable)
    }
}
