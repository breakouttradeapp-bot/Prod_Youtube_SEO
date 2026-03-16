package com.tubeboost.ai.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/tubeboost/ai/utils/Constants;", "", "()V", "ADMOB_TEST_APP_ID", "", "ADMOB_TEST_BANNER_ID", "ADMOB_TEST_REWARDED_ID", "CONNECT_TIMEOUT_SECONDS", "", "DATABASE_NAME", "DATABASE_VERSION", "", "MAX_HISTORY_ENTRIES", "PREFS_NAME", "PREF_ADS_WATCHED", "PREF_DARK_MODE", "PREVIEW_PERCENTAGE", "", "READ_TIMEOUT_SECONDS", "TYPE_DESCRIPTION", "TYPE_HASHTAGS", "TYPE_TAGS", "TYPE_VIRAL", "WRITE_TIMEOUT_SECONDS", "app_debug"})
public final class Constants {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TYPE_VIRAL = "viral";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TYPE_TAGS = "tags";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TYPE_HASHTAGS = "hashtags";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TYPE_DESCRIPTION = "description";
    public static final long CONNECT_TIMEOUT_SECONDS = 30L;
    public static final long READ_TIMEOUT_SECONDS = 60L;
    public static final long WRITE_TIMEOUT_SECONDS = 30L;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ADMOB_TEST_APP_ID = "ca-app-pub-3940256099942544~3347511713";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ADMOB_TEST_BANNER_ID = "ca-app-pub-3940256099942544/6300978111";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ADMOB_TEST_REWARDED_ID = "ca-app-pub-3940256099942544/5224354917";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DATABASE_NAME = "tubeboost_db";
    public static final int DATABASE_VERSION = 1;
    public static final float PREVIEW_PERCENTAGE = 0.3F;
    public static final int MAX_HISTORY_ENTRIES = 100;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREFS_NAME = "tubeboost_prefs";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_DARK_MODE = "dark_mode";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PREF_ADS_WATCHED = "ads_watched_today";
    @org.jetbrains.annotations.NotNull()
    public static final com.tubeboost.ai.utils.Constants INSTANCE = null;
    
    private Constants() {
        super();
    }
}