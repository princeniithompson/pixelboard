package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.akshaykadam.pixelboard.extension.BuildConfig;

/* loaded from: classes.dex */
public final class GboardUndoSettings {
    public static final boolean DEFAULT_ENABLED = true;
    public static final String FLAG_NGA_ENABLE_UNDO_DELETE = "nga_enable_undo_delete";
    public static final String FLAG_UNDO_ENABLE_CHUNK_FUSION = "undo_enable_chunk_fusion";
    public static final String FLAG_UNDO_MAX_CHUNK = "undo_max_chunk";
    public static final String FLAG_UNDO_PROACTIVE_AUTO_CORRECTION_COOPERATIVE = "undo_proactive_auto_correction_cooperative";
    public static final String FLAG_UNDO_PROACTIVE_POST_CORRECTION = "undo_proactive_post_correction";
    public static final String FLAG_UNDO_PROMOTION_BANNER_THRESHOLD = "undo_promotion_banner_threshold";
    public static final String FLAG_UNDO_STOP_DEFERRED_RANGE_NOTIFICATION = "undo_stop_deferred_range_notification";
    public static final String FLAG_UNDO_STOP_PK_HANDLING = "undo_stop_pk_handling";
    public static final String FLAG_UNDO_SUPPRESS_APP_PATTERN = "undo_suppress_app_pattern";
    public static final String FLAG_UNDO_TRUNCATE_SUFFIX_LEN = "undo_truncate_suffix_len";
    public static final String PREF_KEY_ENABLED = "undo_button_enabled";
    private static volatile Boolean cachedEnabled;

    private GboardUndoSettings() {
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

    public static boolean isUndoPhenotypeFlag(String str) {
        return FLAG_UNDO_PROACTIVE_POST_CORRECTION.equals(str) || FLAG_UNDO_PROACTIVE_AUTO_CORRECTION_COOPERATIVE.equals(str) || FLAG_UNDO_ENABLE_CHUNK_FUSION.equals(str) || FLAG_UNDO_STOP_DEFERRED_RANGE_NOTIFICATION.equals(str) || FLAG_UNDO_STOP_PK_HANDLING.equals(str) || FLAG_NGA_ENABLE_UNDO_DELETE.equals(str) || FLAG_UNDO_PROMOTION_BANNER_THRESHOLD.equals(str) || FLAG_UNDO_MAX_CHUNK.equals(str) || FLAG_UNDO_TRUNCATE_SUFFIX_LEN.equals(str) || FLAG_UNDO_SUPPRESS_APP_PATTERN.equals(str);
    }

    public static Object computeOverrideValue(String str, Object obj, boolean z) {
        if (str == null) {
            return obj;
        }
        if (z) {
            if ((FLAG_UNDO_PROACTIVE_POST_CORRECTION.equals(str) || FLAG_UNDO_PROACTIVE_AUTO_CORRECTION_COOPERATIVE.equals(str) || FLAG_UNDO_ENABLE_CHUNK_FUSION.equals(str) || FLAG_NGA_ENABLE_UNDO_DELETE.equals(str)) && (obj instanceof Boolean)) {
                return Boolean.TRUE;
            }
            if ((FLAG_UNDO_STOP_DEFERRED_RANGE_NOTIFICATION.equals(str) || FLAG_UNDO_STOP_PK_HANDLING.equals(str)) && (obj instanceof Boolean)) {
                return Boolean.FALSE;
            }
            if (FLAG_UNDO_PROMOTION_BANNER_THRESHOLD.equals(str) && (obj instanceof Long)) {
                return 1L;
            }
            if (FLAG_UNDO_MAX_CHUNK.equals(str) && (obj instanceof Long)) {
                return 100L;
            }
            if (FLAG_UNDO_TRUNCATE_SUFFIX_LEN.equals(str) && (obj instanceof Long)) {
                return 64L;
            }
            if (FLAG_UNDO_SUPPRESS_APP_PATTERN.equals(str) && (obj instanceof String)) {
                return BuildConfig.VERSION_NAME;
            }
        } else if ((FLAG_UNDO_PROACTIVE_POST_CORRECTION.equals(str) || FLAG_UNDO_PROACTIVE_AUTO_CORRECTION_COOPERATIVE.equals(str) || FLAG_NGA_ENABLE_UNDO_DELETE.equals(str)) && (obj instanceof Boolean)) {
            return Boolean.FALSE;
        }
        return obj;
    }
}
