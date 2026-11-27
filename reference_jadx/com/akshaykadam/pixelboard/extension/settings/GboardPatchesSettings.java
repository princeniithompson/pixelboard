package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public final class GboardPatchesSettings {
    public static final String DEFAULT_SETTINGS_UI_LANGUAGE = "system";
    public static final String PREF_FILE = "gboard_patches_settings";
    public static final String PREF_KEY_SETTINGS_UI_LANGUAGE = "pref_settings_ui_language";

    private GboardPatchesSettings() {
    }

    public static SharedPreferences preferences(Context context) {
        Context applicationContext = context == null ? null : context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (context == null) {
            throw new IllegalStateException("Context required for Gboard patch settings.");
        }
        try {
            if (!context.isDeviceProtectedStorage()) {
                Context createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                if (createDeviceProtectedStorageContext != null) {
                    try {
                        createDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, PREF_FILE);
                    } catch (Throwable th) {
                    }
                    context = createDeviceProtectedStorageContext;
                }
            }
        } catch (Throwable th2) {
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
        if (sharedPreferences != null && !sharedPreferences.contains(PREF_KEY_SETTINGS_UI_LANGUAGE)) {
            sharedPreferences.edit().putString(PREF_KEY_SETTINGS_UI_LANGUAGE, "system").apply();
        }
    }
}
