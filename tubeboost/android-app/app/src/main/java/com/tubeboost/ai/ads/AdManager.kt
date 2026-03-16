package com.tubeboost.ai.ads

import android.app.Activity
import android.content.Context
import android.util.Log
import com.google.android.gms.ads.*
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback
import com.tubeboost.ai.BuildConfig

object AdManager {

    private const val TAG = "TubeBoost_AdManager"
    private const val MAX_RETRIES = 3

    private var rewardedAd: RewardedAd? = null
    private var isRewardedAdLoading = false
    private var rewardedAdRetryCount = 0

    // ─── Initialization ───────────────────────────────────────────────────────

    fun initialize(context: Context, onComplete: (() -> Unit)? = null) {
        MobileAds.initialize(context) { initializationStatus ->
            Log.d(TAG, "AdMob initialized: $initializationStatus")
            loadRewardedAd(context)
            onComplete?.invoke()
        }
    }

    // ─── Banner Ad ────────────────────────────────────────────────────────────

    fun createBannerAd(context: Context): AdView {
        return AdView(context).apply {
            adUnitId = BuildConfig.ADMOB_BANNER_ID
            setAdSize(AdSize.BANNER)
            loadAd(AdRequest.Builder().build())
            adListener = object : AdListener() {
                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.w(TAG, "Banner ad failed to load: ${error.message}")
                }
                override fun onAdLoaded() {
                    Log.d(TAG, "Banner ad loaded successfully")
                }
            }
        }
    }

    // ─── Rewarded Ad ──────────────────────────────────────────────────────────

    fun loadRewardedAd(context: Context) {
        if (isRewardedAdLoading || rewardedAd != null) return

        isRewardedAdLoading = true
        Log.d(TAG, "Loading rewarded ad...")

        val adRequest = AdRequest.Builder().build()
        RewardedAd.load(
            context,
            BuildConfig.ADMOB_REWARDED_ID,
            adRequest,
            object : RewardedAdLoadCallback() {
                override fun onAdLoaded(ad: RewardedAd) {
                    Log.d(TAG, "Rewarded ad loaded")
                    rewardedAd = ad
                    isRewardedAdLoading = false
                    rewardedAdRetryCount = 0

                    ad.fullScreenContentCallback = object : FullScreenContentCallback() {
                        override fun onAdDismissedFullScreenContent() {
                            Log.d(TAG, "Rewarded ad dismissed")
                            rewardedAd = null
                            loadRewardedAd(context) // Pre-load next ad
                        }

                        override fun onAdFailedToShowFullScreenContent(error: AdError) {
                            Log.w(TAG, "Rewarded ad failed to show: ${error.message}")
                            rewardedAd = null
                            loadRewardedAd(context)
                        }

                        override fun onAdShowedFullScreenContent() {
                            Log.d(TAG, "Rewarded ad showing")
                        }
                    }
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    Log.w(TAG, "Rewarded ad failed to load: ${error.message}")
                    rewardedAd = null
                    isRewardedAdLoading = false

                    if (rewardedAdRetryCount < MAX_RETRIES) {
                        rewardedAdRetryCount++
                        val delayMs = (rewardedAdRetryCount * 5000L)
                        android.os.Handler(android.os.Looper.getMainLooper())
                            .postDelayed({ loadRewardedAd(context) }, delayMs)
                    }
                }
            }
        )
    }

    fun isRewardedAdReady(): Boolean = rewardedAd != null

    /**
     * Show the rewarded ad.
     * @param activity The current activity
     * @param onRewarded Called when the user earns the reward
     * @param onFailed Called if the ad couldn't be shown
     */
    fun showRewardedAd(
        activity: Activity,
        onRewarded: () -> Unit,
        onFailed: () -> Unit
    ) {
        val ad = rewardedAd
        if (ad == null) {
            Log.w(TAG, "Rewarded ad not ready")
            loadRewardedAd(activity)
            onFailed()
            return
        }

        ad.show(activity) { rewardItem ->
            Log.d(TAG, "User earned reward: ${rewardItem.amount} ${rewardItem.type}")
            onRewarded()
        }
    }
}
