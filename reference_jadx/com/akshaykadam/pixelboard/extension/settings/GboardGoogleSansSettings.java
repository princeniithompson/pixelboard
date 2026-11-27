package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public final class GboardGoogleSansSettings {
    public static final boolean DEFAULT_ENABLED = true;
    public static final String FLAG_GM3_EXPRESSIVE = "gm3_expressive";
    public static final String FLAG_GOOGLE_SANS_FLEX = "google_sans_flex";
    public static final String FLAG_PLATFORM_GOOGLE_SANS_FLEX = "platform_google_sans_flex";
    public static final String PREF_KEY_ENABLED = "google_sans_enabled";
    private static volatile Boolean cachedEnabled;

    private GboardGoogleSansSettings() {
    }

    public static SharedPreferences preferences(Context context) {
        return GboardPatchesSettings.preferences(context);
    }

    public static boolean readEnabled(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return true;
        }
        return sharedPreferences.getBoolean(PREF_KEY_ENABLED, true);
    }

    public static void ensureDefaults(Context context, SharedPreferences sharedPreferences) {
        if (sharedPreferences != null && !sharedPreferences.contains(PREF_KEY_ENABLED)) {
            sharedPreferences.edit().putBoolean(PREF_KEY_ENABLED, true).apply();
        }
    }

    public static boolean isEnabled(Context context) {
        Boolean bool = cachedEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return true;
        }
        try {
            boolean readEnabled = readEnabled(preferences(context));
            cachedEnabled = Boolean.valueOf(readEnabled);
            return readEnabled;
        } catch (Throwable th) {
            return true;
        }
    }

    public static void invalidateCache() {
        cachedEnabled = null;
    }

    public static boolean writeEnabled(SharedPreferences sharedPreferences, boolean z) {
        if (sharedPreferences == null) {
            return false;
        }
        invalidateCache();
        return sharedPreferences.edit().putBoolean(PREF_KEY_ENABLED, z).commit();
    }

    public static boolean isGoogleSansPhenotypeFlag(String str) {
        return FLAG_GOOGLE_SANS_FLEX.equals(str) || FLAG_PLATFORM_GOOGLE_SANS_FLEX.equals(str) || FLAG_GM3_EXPRESSIVE.equals(str);
    }

    public static Object computeOverrideValue(String str, Object obj, boolean z) {
        if (isGoogleSansPhenotypeFlag(str) && (obj instanceof Boolean)) {
            return Boolean.valueOf(z);
        }
        return obj;
    }
}
