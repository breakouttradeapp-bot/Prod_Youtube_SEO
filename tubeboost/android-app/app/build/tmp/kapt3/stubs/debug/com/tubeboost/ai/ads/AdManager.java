package com.tubeboost.ai.ads;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013J\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ*\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/tubeboost/ai/ads/AdManager;", "", "()V", "MAX_RETRIES", "", "TAG", "", "isRewardedAdLoading", "", "rewardedAd", "Lcom/google/android/gms/ads/rewarded/RewardedAd;", "rewardedAdRetryCount", "createBannerAd", "Lcom/google/android/gms/ads/AdView;", "context", "Landroid/content/Context;", "initialize", "", "onComplete", "Lkotlin/Function0;", "isRewardedAdReady", "loadRewardedAd", "showRewardedAd", "activity", "Landroid/app/Activity;", "onRewarded", "onFailed", "app_debug"})
public final class AdManager {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "TubeBoost_AdManager";
    private static final int MAX_RETRIES = 3;
    @org.jetbrains.annotations.Nullable()
    private static com.google.android.gms.ads.rewarded.RewardedAd rewardedAd;
    private static boolean isRewardedAdLoading = false;
    private static int rewardedAdRetryCount = 0;
    @org.jetbrains.annotations.NotNull()
    public static final com.tubeboost.ai.ads.AdManager INSTANCE = null;
    
    private AdManager() {
        super();
    }
    
    public final void initialize(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function0<kotlin.Unit> onComplete) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.google.android.gms.ads.AdView createBannerAd(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void loadRewardedAd(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    public final boolean isRewardedAdReady() {
        return false;
    }
    
    /**
     * Show the rewarded ad.
     * @param activity The current activity
     * @param onRewarded Called when the user earns the reward
     * @param onFailed Called if the ad couldn't be shown
     */
    public final void showRewardedAd(@org.jetbrains.annotations.NotNull()
    android.app.Activity activity, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onRewarded, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onFailed) {
    }
}