package com.tubeboost.ai

import android.app.Application
import com.tubeboost.ai.ads.AdManager
import com.tubeboost.ai.utils.CrashHandler

class TubeBoostApp : Application() {

    override fun onCreate() {
        super.onCreate()

        // Install global crash handler
        CrashHandler.install(this)

        // Initialize AdMob
        AdManager.initialize(this)
    }
}
