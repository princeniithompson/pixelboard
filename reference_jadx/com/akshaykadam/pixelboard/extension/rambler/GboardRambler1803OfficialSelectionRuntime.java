package com.akshaykadam.pixelboard.extension.rambler;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class GboardRambler1803OfficialSelectionRuntime {
    private static volatile Boolean officialRamblerSelected;
    private static final ThreadLocal<Integer> VOICE_SETTINGS_SCOPE_DEPTH = new ThreadLocal<>();
    private static final ThreadLocal<Integer> DEFAULT_SELECTION_SUPPRESSION_DEPTH = new ThreadLocal<>();

    private GboardRambler1803OfficialSelectionRuntime() {
    }

    public static boolean shouldEnableAgenticDictation() {
        if (isDefaultSelectionSuppressed()) {
            return false;
        }
        if (isVoiceSettingsScopeActive()) {
            return true;
        }
        Boolean bool = officialRamblerSelected;
        if (bool == null) {
            bool = readOfficialSelection();
        }
        return bool == null || bool.booleanValue();
    }

    public static void enterVoiceSettingsScope() {
        VOICE_SETTINGS_SCOPE_DEPTH.set(Integer.valueOf(depth(VOICE_SETTINGS_SCOPE_DEPTH) + 1));
    }

    public static void exitVoiceSettingsScope() {
        decrement(VOICE_SETTINGS_SCOPE_DEPTH);
    }

    public static void updateOfficialSelection(boolean z) {
        if (!z && !hasExplicitlyDisabledPreference()) {
            return;
        }
        officialRamblerSelected = Boolean.valueOf(z);
    }

    public static void enterDefaultSelectionSuppression() {
        DEFAULT_SELECTION_SUPPRESSION_DEPTH.set(Integer.valueOf(depth(DEFAULT_SELECTION_SUPPRESSION_DEPTH) + 1));
    }

    public static void exitDefaultSelectionSuppression() {
        decrement(DEFAULT_SELECTION_SUPPRESSION_DEPTH);
    }

    private static boolean isVoiceSettingsScopeActive() {
        return depth(VOICE_SETTINGS_SCOPE_DEPTH) > 0;
    }

    private static boolean isDefaultSelectionSuppressed() {
        return depth(DEFAULT_SELECTION_SUPPRESSION_DEPTH) > 0;
    }

    private static int depth(ThreadLocal<Integer> threadLocal) {
        Integer num = threadLocal.get();
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static void decrement(ThreadLocal<Integer> threadLocal) {
        int depth = depth(threadLocal) - 1;
        if (depth <= 0) {
            threadLocal.remove();
        } else {
            threadLocal.set(Integer.valueOf(depth));
        }
    }

    private static Boolean readOfficialSelection() {
        try {
            Context resolveContext = resolveContext();
            if (resolveContext == null) {
                return null;
            }
            SharedPreferences resolveStockPreferences = resolveStockPreferences(resolveContext);
            if (resolveStockPreferences != null) {
                if (!resolveStockPreferences.contains("enable_jetson")) {
                    try {
                        resolveStockPreferences.edit().putBoolean("enable_jetson", true).apply();
                    } catch (Throwable th) {
                    }
                    officialRamblerSelected = Boolean.TRUE;
                    return Boolean.TRUE;
                }
                officialRamblerSelected = Boolean.valueOf(resolveStockPreferences.getBoolean("enable_jetson", true));
                return officialRamblerSelected;
            }
            ClassLoader classLoader = resolveContext.getClassLoader();
            try {
                Method declaredMethod = Class.forName("nca", false, classLoader).getDeclaredMethod("a", Context.class);
                declaredMethod.setAccessible(true);
                if (Boolean.TRUE.equals(declaredMethod.invoke(null, resolveContext))) {
                    officialRamblerSelected = Boolean.TRUE;
                    return Boolean.TRUE;
                }
            } catch (Throwable th2) {
            }
            try {
                Method declaredMethod2 = Class.forName("mvq", false, classLoader).getDeclaredMethod("a", Context.class);
                declaredMethod2.setAccessible(true);
                if (Boolean.TRUE.equals(declaredMethod2.invoke(null, resolveContext))) {
                    officialRamblerSelected = Boolean.TRUE;
                    return Boolean.TRUE;
                }
            } catch (Throwable th3) {
            }
            try {
                Method declaredMethod3 = Class.forName("aaeo", false, classLoader).getDeclaredMethod("a", Context.class);
                declaredMethod3.setAccessible(true);
                if (Boolean.TRUE.equals(declaredMethod3.invoke(null, resolveContext))) {
                    officialRamblerSelected = Boolean.TRUE;
                    return Boolean.TRUE;
                }
            } catch (Throwable th4) {
            }
            try {
                Method declaredMethod4 = Class.forName("mqk", false, classLoader).getDeclaredMethod("a", Context.class);
                declaredMethod4.setAccessible(true);
                if (Boolean.TRUE.equals(declaredMethod4.invoke(null, resolveContext))) {
                    officialRamblerSelected = Boolean.TRUE;
                    return Boolean.TRUE;
                }
            } catch (Throwable th5) {
            }
            officialRamblerSelected = Boolean.TRUE;
            return Boolean.TRUE;
        } catch (Throwable th6) {
            return null;
        }
    }

    private static boolean hasExplicitlyDisabledPreference() {
        Context resolveContext = resolveContext();
        if (resolveContext == null) {
            return true;
        }
        try {
            SharedPreferences resolveStockPreferences = resolveStockPreferences(resolveContext);
            if (resolveStockPreferences != null && resolveStockPreferences.contains("enable_jetson")) {
                return !resolveStockPreferences.getBoolean("enable_jetson", true);
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    private static SharedPreferences resolveStockPreferences(Context context) {
        Context createDeviceProtectedStorageContext;
        if (context == null) {
            return null;
        }
        try {
            if (!context.isDeviceProtectedStorage()) {
                try {
                    createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                    if (createDeviceProtectedStorageContext == null) {
                        createDeviceProtectedStorageContext = context;
                    }
                } catch (Throwable th) {
                }
                return PreferenceManager.getDefaultSharedPreferences(createDeviceProtectedStorageContext);
            }
            return PreferenceManager.getDefaultSharedPreferences(createDeviceProtectedStorageContext);
        } catch (Throwable th2) {
            try {
                return PreferenceManager.getDefaultSharedPreferences(context);
            } catch (Throwable th3) {
                return null;
            }
        }
        createDeviceProtectedStorageContext = context;
    }

    static Context applicationContext() {
        return resolveContext();
    }

    private static Context resolveContext() {
        Context reflectedContext = reflectedContext("android.app.ActivityThread", "currentApplication");
        if (reflectedContext == null) {
            return reflectedContext("android.app.AppGlobals", "getInitialApplication");
        }
        return reflectedContext;
    }

    private static Context reflectedContext(String str, String str2) {
        try {
            Object invoke = Class.forName(str).getMethod(str2, new Class[0]).invoke(null, new Object[0]);
            if (invoke instanceof Context) {
                Context context = (Context) invoke;
                Context applicationContext = context.getApplicationContext();
                return applicationContext != null ? applicationContext : context;
            }
        } catch (Throwable th) {
        }
        return null;
    }

    static void resetForTests() {
        VOICE_SETTINGS_SCOPE_DEPTH.remove();
        DEFAULT_SELECTION_SUPPRESSION_DEPTH.remove();
        officialRamblerSelected = null;
    }
}
