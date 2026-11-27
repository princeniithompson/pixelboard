package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

/* loaded from: classes.dex */
public final class GboardRoundedKeysSettings {
    public static final boolean DEFAULT_ENABLED = true;
    public static final String FLAG_BELKA_BACKGROUND = "belka_background";
    public static final String FLAG_BELKA_ROUNDED_KEYBOARD = "belka_rounded_keyboard";
    public static final String FLAG_BELKA_UI = "belka_ui";
    public static final String FLAG_ENABLE_ROUNDED_KEYS = "enable_rounded_keys";
    public static final String FLAG_ENABLE_ROUNDED_KEY_BY_DEFAULT = "enable_rounded_key_by_default";
    public static final String FLAG_MORE_PILL_KEYS = "more_pill_keys";
    static final String GBOARD_PREF_KEY_ENABLE_ROUNDED_KEYS = "enable_rounded_keys";
    public static final String PREF_KEY_ENABLED = "rounded_keys_enabled";
    private static final String TAG = "GboardPatches";
    private static volatile Boolean cachedEnabled;

    private GboardRoundedKeysSettings() {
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
        if (sharedPreferences == null) {
            return;
        }
        if (!sharedPreferences.contains(PREF_KEY_ENABLED) || !sharedPreferences.getBoolean("pref_defaults_migrated_v4", false)) {
            sharedPreferences.edit().putBoolean(PREF_KEY_ENABLED, true).putBoolean("pref_defaults_migrated_v4", true).apply();
            if (context != null) {
                applyToGboardPreferences(context, true);
            }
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

    public static boolean isRoundedKeyPhenotypeFlag(String str) {
        return FLAG_BELKA_ROUNDED_KEYBOARD.equals(str) || FLAG_BELKA_UI.equals(str) || FLAG_BELKA_BACKGROUND.equals(str) || FLAG_MORE_PILL_KEYS.equals(str) || FLAG_ENABLE_ROUNDED_KEY_BY_DEFAULT.equals(str) || "enable_rounded_keys".equals(str);
    }

    public static void applyToGboardPreferences(Context context, boolean z) {
        if (context == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
            if (z) {
                sharedPreferences.edit().putBoolean("enable_rounded_keys", true).apply();
            } else {
                sharedPreferences.edit().remove("enable_rounded_keys").apply();
            }
            Log.w(TAG, "[rounded-keys] gboard-pref=" + z);
        } catch (Throwable th) {
            Log.w(TAG, "[rounded-keys] failed to apply to Gboard preferences", th);
        }
    }
}
