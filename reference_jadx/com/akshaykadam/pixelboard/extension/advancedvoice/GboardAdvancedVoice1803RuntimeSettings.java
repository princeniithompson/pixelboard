package com.akshaykadam.pixelboard.extension.advancedvoice;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettings;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class GboardAdvancedVoice1803RuntimeSettings {
    private static final String LOG_PREFIX = "[gboard-advanced-voice-settings] ";
    private static final String TAG = "GboardPatches";
    private static volatile Context applicationContext;
    private static volatile String backendOverrideForTest;
    private static volatile Snapshot cachedSnapshot;
    private static volatile Boolean enabledOverrideForTest;
    private static final Object SNAPSHOT_LOCK = new Object();
    private static final AtomicInteger FAILURE_LOG_COUNT = new AtomicInteger();

    private GboardAdvancedVoice1803RuntimeSettings() {
    }

    public static boolean isEnabled() {
        try {
            Boolean bool = enabledOverrideForTest;
            return bool != null ? bool.booleanValue() : snapshot().enabled;
        } catch (Throwable th) {
            return false;
        }
    }

    public static boolean isRamblerEnabled() {
        return false;
    }

    public static GboardVoiceInputMode effectiveMode() {
        boolean z;
        Boolean bool = enabledOverrideForTest;
        if (bool != null) {
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = true;
            }
            return z ? GboardVoiceInputMode.ADVANCED : GboardVoiceInputMode.STANDARD;
        }
        return snapshot().effectiveMode;
    }

    public static boolean isZhTwPunctuationInterventionEnabled() {
        return false;
    }

    static Snapshot snapshot() {
        Snapshot snapshot = cachedSnapshot;
        if (snapshot != null) {
            return snapshot;
        }
        synchronized (SNAPSHOT_LOCK) {
            Snapshot snapshot2 = cachedSnapshot;
            if (snapshot2 != null) {
                return snapshot2;
            }
            Snapshot loadSnapshot = loadSnapshot();
            if (loadSnapshot == null) {
                return defaultSnapshot("transient-defaults");
            }
            cachedSnapshot = loadSnapshot;
            return loadSnapshot;
        }
    }

    static Snapshot snapshotFromPreferences(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return defaultSnapshot("defaults");
        }
        try {
            return new Snapshot(GboardAdvancedVoiceSettings.readEnabled(sharedPreferences), GboardAdvancedVoiceSettings.readBackend(sharedPreferences), "local");
        } catch (Throwable th) {
            logFailure("failed to parse settings", th);
            return defaultSnapshot("local-error");
        }
    }

    public static void setEnabledOverrideForTest(boolean z) {
        enabledOverrideForTest = Boolean.valueOf(z);
    }

    public static void setBackendOverrideForTest(String str) {
        backendOverrideForTest = str;
    }

    public static void clearEnabledOverrideForTest() {
        enabledOverrideForTest = null;
        backendOverrideForTest = null;
        cachedSnapshot = null;
        applicationContext = null;
        FAILURE_LOG_COUNT.set(0);
    }

    static void invalidateCachedSnapshot() {
        cachedSnapshot = null;
    }

    static void seedApplicationContext(Context context) {
        if (context == null) {
            return;
        }
        try {
            Context applicationContext2 = context.getApplicationContext();
            if (applicationContext2 != null) {
                context = applicationContext2;
            }
        } catch (Throwable th) {
        }
        if (applicationContext == context) {
            return;
        }
        synchronized (SNAPSHOT_LOCK) {
            if (applicationContext != context) {
                applicationContext = context;
                cachedSnapshot = null;
            }
        }
    }

    private static Snapshot loadSnapshot() {
        Context resolveContext = resolveContext();
        if (resolveContext == null) {
            return null;
        }
        try {
            SharedPreferences preferences = GboardPatchesSettings.preferences(resolveContext);
            GboardAdvancedVoiceSettings.ensureDefaults(preferences);
            return snapshotFromPreferences(preferences);
        } catch (Throwable th) {
            logFailure("failed to read local settings", th);
            return null;
        }
    }

    private static Snapshot defaultSnapshot(String str) {
        return new Snapshot(true, "advanced", str);
    }

    private static Context resolveContext() {
        Context context = applicationContext;
        if (context != null) {
            return context;
        }
        Context reflectedApplicationContext = reflectedApplicationContext("android.app.ActivityThread", "currentApplication");
        if (reflectedApplicationContext == null) {
            reflectedApplicationContext = reflectedApplicationContext("android.app.AppGlobals", "getInitialApplication");
        }
        applicationContext = reflectedApplicationContext;
        return reflectedApplicationContext;
    }

    private static Context reflectedApplicationContext(String str, String str2) {
        try {
            Object invoke = Class.forName(str).getMethod(str2, new Class[0]).invoke(null, new Object[0]);
            if (!(invoke instanceof Application)) {
                return null;
            }
            Context context = (Context) invoke;
            Context applicationContext2 = context.getApplicationContext();
            return applicationContext2 != null ? applicationContext2 : context;
        } catch (Throwable th) {
            logFailure("failed to resolve application context via " + str, th);
            return null;
        }
    }

    private static void logFailure(String str, Throwable th) {
        if (FAILURE_LOG_COUNT.getAndIncrement() >= 6) {
            return;
        }
        try {
            Log.w(TAG, LOG_PREFIX + str, th);
        } catch (Throwable th2) {
        }
    }

    static final class Snapshot {
        final String backend;
        final GboardVoiceInputMode effectiveMode;
        final boolean enabled;
        final String source;

        Snapshot(boolean z, String str, String str2) {
            GboardVoiceInputMode gboardVoiceInputMode;
            this.enabled = z;
            this.backend = str == null ? "advanced" : str;
            if (z) {
                gboardVoiceInputMode = GboardVoiceInputMode.ADVANCED;
            } else {
                gboardVoiceInputMode = GboardVoiceInputMode.STANDARD;
            }
            this.effectiveMode = gboardVoiceInputMode;
            this.source = str2 == null ? "unknown" : str2;
        }

        boolean isZhTwPunctuationInterventionEnabled() {
            return false;
        }
    }
}
