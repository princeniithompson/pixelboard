package com.akshaykadam.pixelboard.extension.advancedvoice;

import android.content.Context;
import android.content.SharedPreferences;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettings;

/* loaded from: classes.dex */
public final class GboardAdvancedVoiceSettings {
    public static final String BACKEND_ADVANCED = "advanced";
    public static final String BACKEND_RAMBLER = "rambler";
    public static final String DEFAULT_BACKEND = "advanced";
    public static final boolean DEFAULT_ENABLED = true;
    public static final String PREF_KEY_BACKEND = "pref_advanced_voice_backend";
    public static final String PREF_KEY_ENABLED = "pref_advanced_voice_typing_enabled";

    private GboardAdvancedVoiceSettings() {
    }

    public static SharedPreferences preferences(Context context) {
        return GboardPatchesSettings.preferences(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r6.getBoolean("pref_defaults_migrated_v3", false) == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ensureDefaults(SharedPreferences sharedPreferences) {
        boolean z;
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        boolean z2 = true;
        if (sharedPreferences.contains(PREF_KEY_ENABLED)) {
            z = false;
        }
        edit.putBoolean(PREF_KEY_ENABLED, true);
        edit.putBoolean("pref_defaults_migrated_v3", true);
        z = true;
        if (!sharedPreferences.contains(PREF_KEY_BACKEND)) {
            edit.putString(PREF_KEY_BACKEND, "advanced");
        } else {
            z2 = z;
        }
        if (z2 && edit.commit()) {
            GboardAdvancedVoice1803RuntimeSettings.invalidateCachedSnapshot();
        }
    }

    public static boolean readEnabled(SharedPreferences sharedPreferences) {
        return readBooleanStrict(sharedPreferences, PREF_KEY_ENABLED, true);
    }

    public static String readBackend(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null || !BACKEND_RAMBLER.equals(sharedPreferences.getAll().get(PREF_KEY_BACKEND))) {
            return "advanced";
        }
        return BACKEND_RAMBLER;
    }

    public static boolean writeEnabled(Context context, boolean z) {
        return context != null && writeEnabled(preferences(context), z);
    }

    public static boolean writeEnabled(SharedPreferences sharedPreferences, boolean z) {
        return writeBoolean(sharedPreferences, PREF_KEY_ENABLED, z);
    }

    public static boolean writeBackend(Context context, String str) {
        return context != null && writeBackend(preferences(context), str);
    }

    public static boolean writeBackend(SharedPreferences sharedPreferences, String str) {
        if (sharedPreferences == null) {
            return false;
        }
        String str2 = BACKEND_RAMBLER;
        if (!BACKEND_RAMBLER.equals(str)) {
            str2 = "advanced";
        }
        boolean commit = sharedPreferences.edit().putString(PREF_KEY_BACKEND, str2).commit();
        if (commit) {
            GboardAdvancedVoice1803RuntimeSettings.invalidateCachedSnapshot();
        }
        return commit;
    }

    private static boolean readBooleanStrict(SharedPreferences sharedPreferences, String str, boolean z) {
        if (sharedPreferences == null) {
            return z;
        }
        Object obj = sharedPreferences.getAll().get(str);
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if ("true".equalsIgnoreCase(str2)) {
                return true;
            }
            if ("false".equalsIgnoreCase(str2)) {
                return false;
            }
        }
        return z;
    }

    private static boolean writeBoolean(SharedPreferences sharedPreferences, String str, boolean z) {
        if (sharedPreferences == null) {
            return false;
        }
        boolean commit = sharedPreferences.edit().putBoolean(str, z).commit();
        if (commit) {
            GboardAdvancedVoice1803RuntimeSettings.invalidateCachedSnapshot();
        }
        return commit;
    }
}
