package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* loaded from: classes.dex */
final class GboardRestartCrashRecoveryGuard {
    static final String RESTORE_MARKER_KEY = "pref_restart_restore_crash_recovery_clean_flag";
    static final String STOCK_CLEAN_FLAG_KEY = "crash_recovery_enable_clean_flag";

    private GboardRestartCrashRecoveryGuard() {
    }

    static boolean prepare(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = null;
        } else {
            try {
                applicationContext = context.getApplicationContext();
            } catch (Throwable th) {
                return false;
            }
        }
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (context == null) {
            return false;
        }
        return prepare(stockPreferences(context), GboardPatchesSettings.preferences(context));
    }

    static boolean prepare(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        if (sharedPreferences == null || sharedPreferences2 == null) {
            return false;
        }
        try {
            if (!sharedPreferences.getBoolean(STOCK_CLEAN_FLAG_KEY, true)) {
                return true;
            }
            try {
                if (!sharedPreferences2.edit().putBoolean(RESTORE_MARKER_KEY, true).commit()) {
                    clearMarkerBestEffort(sharedPreferences2);
                    return false;
                }
                try {
                    if (sharedPreferences.edit().putBoolean(STOCK_CLEAN_FLAG_KEY, false).commit()) {
                        return true;
                    }
                } catch (Throwable th) {
                }
                rollbackAfterFailedPreparation(sharedPreferences, sharedPreferences2);
                return false;
            } catch (Throwable th2) {
                clearMarkerBestEffort(sharedPreferences2);
                return false;
            }
        } catch (Throwable th3) {
            return false;
        }
    }

    static boolean restoreIfPending(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = null;
        } else {
            try {
                applicationContext = context.getApplicationContext();
            } catch (Throwable th) {
                return false;
            }
        }
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (context == null) {
            return false;
        }
        return restoreIfPending(stockPreferences(context), GboardPatchesSettings.preferences(context));
    }

    static boolean restoreIfPending(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        if (sharedPreferences == null || sharedPreferences2 == null) {
            return false;
        }
        try {
            if (!sharedPreferences2.getBoolean(RESTORE_MARKER_KEY, false)) {
                return true;
            }
            if (sharedPreferences.edit().putBoolean(STOCK_CLEAN_FLAG_KEY, true).commit()) {
                return sharedPreferences2.edit().remove(RESTORE_MARKER_KEY).commit();
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    private static void rollbackAfterFailedPreparation(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        try {
            if (sharedPreferences.edit().putBoolean(STOCK_CLEAN_FLAG_KEY, true).commit()) {
                clearMarkerBestEffort(sharedPreferences2);
            }
        } catch (Throwable th) {
        }
    }

    private static void clearMarkerBestEffort(SharedPreferences sharedPreferences) {
        try {
            sharedPreferences.edit().remove(RESTORE_MARKER_KEY).commit();
        } catch (Throwable th) {
        }
    }

    private static SharedPreferences stockPreferences(Context context) {
        if (!context.isDeviceProtectedStorage() && (context = context.createDeviceProtectedStorageContext()) == null) {
            throw new IllegalStateException("Device-protected context required for Gboard crash recovery settings.");
        }
        return PreferenceManager.getDefaultSharedPreferences(context);
    }
}
