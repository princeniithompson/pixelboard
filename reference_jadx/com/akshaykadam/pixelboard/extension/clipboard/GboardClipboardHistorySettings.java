package com.akshaykadam.pixelboard.extension.clipboard;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettings;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class GboardClipboardHistorySettings {
    public static final String DEFAULT_DURATION = "24";
    public static final String DURATION_1_HOUR = "1";
    public static final String DURATION_24_HOURS = "24";
    public static final long DURATION_MS_1_HOUR = 3600000;
    public static final long DURATION_MS_24_HOURS = 86400000;
    public static final long DURATION_MS_30_DAYS = 2592000000L;
    public static final long DURATION_MS_7_DAYS = 604800000;
    public static final long DURATION_MS_NEVER = 3153600000000L;
    public static final String GBOARD_NATIVE_PREF_KEY = "clipboard_history_retention";
    public static final String PREF_KEY_HISTORY_DURATION = "clipboard_history_duration";
    private static volatile Method currentApplication;
    public static final String DURATION_7_DAYS = "168";
    public static final String DURATION_30_DAYS = "720";
    public static final String DURATION_NEVER = "876000";
    public static final String[] ALL_DURATIONS = {"1", "24", DURATION_7_DAYS, DURATION_30_DAYS, DURATION_NEVER};

    private GboardClipboardHistorySettings() {
    }

    public static SharedPreferences preferences(Context context) {
        return GboardPatchesSettings.preferences(context);
    }

    public static void ensureDefaults(SharedPreferences sharedPreferences) {
        if (sharedPreferences != null && !sharedPreferences.contains(PREF_KEY_HISTORY_DURATION)) {
            sharedPreferences.edit().putString(PREF_KEY_HISTORY_DURATION, "24").apply();
        }
    }

    public static String readDuration(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return "24";
        }
        try {
            return sanitize(sharedPreferences.getString(PREF_KEY_HISTORY_DURATION, "24"));
        } catch (ClassCastException e) {
            return "24";
        }
    }

    public static boolean writeDuration(SharedPreferences sharedPreferences, String str) {
        if (sharedPreferences == null) {
            return false;
        }
        try {
            return sharedPreferences.edit().putString(PREF_KEY_HISTORY_DURATION, sanitize(str)).commit();
        } catch (Throwable th) {
            return false;
        }
    }

    public static void syncToGboardPreferences(Context context, String str) {
        if (context == null) {
            return;
        }
        try {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            if (defaultSharedPreferences != null) {
                defaultSharedPreferences.edit().putString(GBOARD_NATIVE_PREF_KEY, sanitize(str)).apply();
            }
        } catch (Throwable th) {
        }
    }

    public static String readGboardDuration(Context context) {
        try {
            SharedPreferences gboardPreferences = gboardPreferences(context);
            if (gboardPreferences != null) {
                return sanitize(gboardPreferences.getString(GBOARD_NATIVE_PREF_KEY, "24"));
            }
        } catch (Throwable th) {
        }
        return "24";
    }

    public static boolean isOneHourRetention(Context context) {
        return "1".equals(readGboardDuration(context));
    }

    static SharedPreferences gboardPreferences(Context context) {
        Context createDeviceProtectedStorageContext;
        if (context == null) {
            return null;
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        if (!context.isDeviceProtectedStorage() && (createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext()) != null) {
            context = createDeviceProtectedStorageContext;
        }
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    static Context applicationContext() {
        try {
            Method method = currentApplication;
            if (method == null) {
                method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
                currentApplication = method;
            }
            Object invoke = method.invoke(null, new Object[0]);
            if (invoke instanceof Context) {
                return (Context) invoke;
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static long toMillis(String str) {
        char c;
        if (str == null) {
            return DURATION_MS_24_HOURS;
        }
        String sanitize = sanitize(str);
        switch (sanitize.hashCode()) {
            case 49:
                if (sanitize.equals("1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1602:
                if (sanitize.equals("24")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 48819:
                if (sanitize.equals(DURATION_7_DAYS)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 54453:
                if (sanitize.equals(DURATION_30_DAYS)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1655682489:
                if (sanitize.equals(DURATION_NEVER)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
        }
        return DURATION_MS_24_HOURS;
    }

    public static String sanitize(String str) {
        if (str != null) {
            if ("1h".equals(str)) {
                return "1";
            }
            if ("24h".equals(str)) {
                return "24";
            }
            if ("7d".equals(str)) {
                return DURATION_7_DAYS;
            }
            if ("30d".equals(str)) {
                return DURATION_30_DAYS;
            }
            if ("never".equals(str)) {
                return DURATION_NEVER;
            }
            for (String str2 : ALL_DURATIONS) {
                if (str2.equals(str)) {
                    return str;
                }
            }
        }
        return "24";
    }
}
