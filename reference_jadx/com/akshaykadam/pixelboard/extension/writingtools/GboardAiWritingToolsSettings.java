package com.akshaykadam.pixelboard.extension.writingtools;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.UserManager;

/* loaded from: classes.dex */
public final class GboardAiWritingToolsSettings {
    public static final String BACKEND_GBOARD_SERVER = "GBOARD_SERVER";
    public static final String BACKEND_PRIVATE_INFERENCE_AICORE = "PRIVATE_INFERENCE_AICORE";
    public static final String BACKEND_PRIVATE_INFERENCE_ASTREA = "PRIVATE_INFERENCE_ASTREA";
    public static final boolean DEFAULT_ALL_KEYBOARDS = true;
    public static final String DEFAULT_BACKEND_TYPE = "GBOARD_SERVER";
    public static final boolean DEFAULT_ENABLED = true;
    public static final boolean DEFAULT_V2_ENABLED = false;
    public static final String PREF_FILE = "gboard_ai_writing_tools";
    public static final String PREF_KEY_ALL_KEYBOARDS = "pref_ai_writing_tools_all_keyboards_enabled";
    public static final String PREF_KEY_BACKEND_RESET_MIGRATED = "pref_backend_force_server_v2";
    public static final String PREF_KEY_BACKEND_TYPE = "pref_ai_writing_tools_backend_type";
    public static final String PREF_KEY_ENABLED = "pref_ai_writing_tools_enabled";
    public static final String PREF_KEY_V2_ENABLED = "pref_ai_writing_tools_v2_enabled";

    private GboardAiWritingToolsSettings() {
    }

    public static SharedPreferences preferences(Context context) {
        Context createDeviceProtectedStorageContext;
        Context applicationContext = context == null ? null : context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (context == null) {
            return null;
        }
        try {
            UserManager userManager = (UserManager) context.getSystemService("user");
            if (userManager != null && !userManager.isUserUnlocked() && (createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext()) != null) {
                return createDeviceProtectedStorageContext.getSharedPreferences(PREF_FILE, 0);
            }
        } catch (Throwable th) {
        }
        return context.getSharedPreferences(PREF_FILE, 0);
    }

    public static void ensureDefaults(Context context) {
        if (context == null) {
            return;
        }
        ensureDefaults(preferences(context));
    }

    public static void ensureDefaults(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editor;
        if (sharedPreferences == null) {
            return;
        }
        if (sharedPreferences.contains(PREF_KEY_ENABLED)) {
            editor = null;
        } else {
            editor = sharedPreferences.edit();
            editor.putBoolean(PREF_KEY_ENABLED, true);
        }
        if (!sharedPreferences.contains(PREF_KEY_ALL_KEYBOARDS) || !sharedPreferences.getBoolean("pref_defaults_migrated_v3", false)) {
            if (editor == null) {
                editor = sharedPreferences.edit();
            }
            editor.putBoolean(PREF_KEY_ALL_KEYBOARDS, true);
            editor.putBoolean("pref_defaults_migrated_v3", true);
        }
        if (!"GBOARD_SERVER".equals(sharedPreferences.getString(PREF_KEY_BACKEND_TYPE, null)) || !sharedPreferences.getBoolean(PREF_KEY_BACKEND_RESET_MIGRATED, false)) {
            if (editor == null) {
                editor = sharedPreferences.edit();
            }
            editor.putString(PREF_KEY_BACKEND_TYPE, "GBOARD_SERVER");
            editor.putBoolean(PREF_KEY_BACKEND_RESET_MIGRATED, true);
        }
        if (!sharedPreferences.getBoolean("pref_v2_force_disabled_v1", false)) {
            if (editor == null) {
                editor = sharedPreferences.edit();
            }
            editor.putBoolean(PREF_KEY_V2_ENABLED, false);
            editor.putBoolean("pref_v2_force_disabled_v1", true);
        }
        if (editor != null) {
            editor.commit();
        }
    }

    public static boolean readEnabled(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return true;
        }
        try {
            return sharedPreferences.getBoolean(PREF_KEY_ENABLED, true);
        } catch (ClassCastException e) {
            return true;
        }
    }

    public static boolean readAllKeyboardsEnabled(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return true;
        }
        try {
            return sharedPreferences.getBoolean(PREF_KEY_ALL_KEYBOARDS, true);
        } catch (ClassCastException e) {
            return true;
        }
    }

    public static String readBackendType(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return "GBOARD_SERVER";
        }
        try {
            return sanitizeBackendType(sharedPreferences.getString(PREF_KEY_BACKEND_TYPE, "GBOARD_SERVER"));
        } catch (ClassCastException e) {
            return "GBOARD_SERVER";
        }
    }

    public static boolean readV2Enabled(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return false;
        }
        try {
            return sharedPreferences.getBoolean(PREF_KEY_V2_ENABLED, false);
        } catch (ClassCastException e) {
            return false;
        }
    }

    public static boolean writeEnabled(SharedPreferences sharedPreferences, boolean z) {
        if (sharedPreferences == null) {
            return false;
        }
        try {
            return sharedPreferences.edit().putBoolean(PREF_KEY_ENABLED, z).commit();
        } catch (Throwable th) {
            return false;
        }
    }

    public static boolean writeAllKeyboardsEnabled(SharedPreferences sharedPreferences, boolean z) {
        if (sharedPreferences == null) {
            return false;
        }
        try {
            return sharedPreferences.edit().putBoolean(PREF_KEY_ALL_KEYBOARDS, z).commit();
        } catch (Throwable th) {
            return false;
        }
    }

    public static boolean writeBackendType(SharedPreferences sharedPreferences, String str) {
        if (sharedPreferences == null) {
            return false;
        }
        try {
            return sharedPreferences.edit().putString(PREF_KEY_BACKEND_TYPE, sanitizeBackendType(str)).commit();
        } catch (Throwable th) {
            return false;
        }
    }

    public static boolean writeV2Enabled(SharedPreferences sharedPreferences, boolean z) {
        if (sharedPreferences == null) {
            return false;
        }
        try {
            return sharedPreferences.edit().putBoolean(PREF_KEY_V2_ENABLED, z).commit();
        } catch (Throwable th) {
            return false;
        }
    }

    public static String sanitizeBackendType(String str) {
        if (BACKEND_PRIVATE_INFERENCE_AICORE.equals(str) || BACKEND_PRIVATE_INFERENCE_ASTREA.equals(str)) {
            return str;
        }
        return "GBOARD_SERVER";
    }

    public static Snapshot snapshot(Context context) {
        SharedPreferences preferences = preferences(context);
        ensureDefaults(preferences);
        return new Snapshot(readEnabled(preferences), readAllKeyboardsEnabled(preferences), readBackendType(preferences), readV2Enabled(preferences));
    }

    public static final class Snapshot {
        public final boolean allKeyboardsEnabled;
        public final String backendType;
        public final boolean featureEnabled;
        public final boolean v2Enabled;

        public Snapshot(boolean z, boolean z2) {
            this(z, z2, "GBOARD_SERVER", false);
        }

        public Snapshot(boolean z, boolean z2, String str) {
            this(z, z2, str, false);
        }

        public Snapshot(boolean z, boolean z2, String str, boolean z3) {
            this.featureEnabled = z;
            this.allKeyboardsEnabled = z && z2;
            this.backendType = GboardAiWritingToolsSettings.sanitizeBackendType(str);
            this.v2Enabled = false;
        }
    }
}
