package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public final class GboardEmojiSettings {
    public static final boolean DEFAULT_FREQUENT_EMOJIS_ENABLED = false;
    public static final String PREF_KEY_FREQUENT_EMOJIS_ENABLED = "frequent_emojis_enabled";
    private static volatile Boolean cachedFrequentEmojisEnabled;

    private GboardEmojiSettings() {
    }

    public static SharedPreferences preferences(Context context) {
        return GboardPatchesSettings.preferences(context);
    }

    public static boolean readFrequentEmojisEnabled(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.getBoolean(PREF_KEY_FREQUENT_EMOJIS_ENABLED, false);
    }

    public static boolean isFrequentEmojisEnabled(Context context) {
        Boolean bool = cachedFrequentEmojisEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        try {
            boolean readFrequentEmojisEnabled = readFrequentEmojisEnabled(preferences(context));
            cachedFrequentEmojisEnabled = Boolean.valueOf(readFrequentEmojisEnabled);
            return readFrequentEmojisEnabled;
        } catch (Throwable th) {
            return false;
        }
    }

    public static void invalidateCache() {
        cachedFrequentEmojisEnabled = null;
    }

    public static boolean writeFrequentEmojisEnabled(SharedPreferences sharedPreferences, boolean z) {
        if (sharedPreferences == null) {
            return false;
        }
        invalidateCache();
        return sharedPreferences.edit().putBoolean(PREF_KEY_FREQUENT_EMOJIS_ENABLED, z).commit();
    }
}
