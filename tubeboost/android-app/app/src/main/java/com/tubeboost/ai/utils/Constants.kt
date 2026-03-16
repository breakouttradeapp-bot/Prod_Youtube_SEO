package com.tubeboost.ai.utils

object Constants {
    // Content Types
    const val TYPE_VIRAL = "viral"
    const val TYPE_TAGS = "tags"
    const val TYPE_HASHTAGS = "hashtags"
    const val TYPE_DESCRIPTION = "description"

    // Network
    const val CONNECT_TIMEOUT_SECONDS = 30L
    const val READ_TIMEOUT_SECONDS = 60L
    const val WRITE_TIMEOUT_SECONDS = 30L

    // AdMob - using test IDs, replace before production
    const val ADMOB_TEST_APP_ID = "ca-app-pub-3940256099942544~3347511713"
    const val ADMOB_TEST_BANNER_ID = "ca-app-pub-3940256099942544/6300978111"
    const val ADMOB_TEST_REWARDED_ID = "ca-app-pub-3940256099942544/5224354917"

    // Room
    const val DATABASE_NAME = "tubeboost_db"
    const val DATABASE_VERSION = 1

    // Result preview percentage before rewarded ad
    const val PREVIEW_PERCENTAGE = 0.30f

    // History max entries
    const val MAX_HISTORY_ENTRIES = 100

    // Shared preferences
    const val PREFS_NAME = "tubeboost_prefs"
    const val PREF_DARK_MODE = "dark_mode"
    const val PREF_ADS_WATCHED = "ads_watched_today"
}
