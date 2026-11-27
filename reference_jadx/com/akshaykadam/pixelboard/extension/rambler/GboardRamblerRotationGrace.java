package com.akshaykadam.pixelboard.extension.rambler;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.LongSupplier;

/* loaded from: classes.dex */
public final class GboardRamblerRotationGrace {
    static final long BASELINE_DEACTIVATION_DELAY_MS = 1000;
    static final long DEACTIVATION_GRACE_MS = 2500;
    static final long DISPLAY_CHANGE_WINDOW_MS = 2000;
    private static final String LOG_PREFIX = "[rambler-rotation-grace] ";
    private static final int MAX_INFO_LOGS = 30;
    private static final String TAG = "GboardPatches";
    private static final int UNKNOWN = Integer.MIN_VALUE;
    private static volatile LongSupplier clock;
    private static volatile long graceUntil;
    private static volatile boolean listening;
    private static final AtomicInteger INFO_LOG_COUNT = new AtomicInteger();
    private static final Object LOCK = new Object();
    private static int orientation = Integer.MIN_VALUE;
    private static int widthDp = Integer.MIN_VALUE;
    private static int heightDp = Integer.MIN_VALUE;
    private static int displayRotation = Integer.MIN_VALUE;

    private GboardRamblerRotationGrace() {
    }

    static long deactivationDelayMs() {
        long deactivationDelayMs = deactivationDelayMs(nowUptimeMs());
        if (deactivationDelayMs > BASELINE_DEACTIVATION_DELAY_MS) {
            logInfo("display changed, keeping Rambler alive for " + deactivationDelayMs + " ms");
        }
        return deactivationDelayMs;
    }

    static long deactivationDelayMs(long j) {
        return j <= graceUntil ? DEACTIVATION_GRACE_MS : BASELINE_DEACTIVATION_DELAY_MS;
    }

    static void ensureListening() {
        if (listening) {
            return;
        }
        ensureListening(GboardRambler1803OfficialSelectionRuntime.applicationContext());
    }

    static void ensureListening(final Context context) {
        if (listening || context == null) {
            return;
        }
        synchronized (LOCK) {
            if (listening) {
                return;
            }
            try {
                context.registerComponentCallbacks(new ComponentCallbacks() { // from class: com.akshaykadam.pixelboard.extension.rambler.GboardRamblerRotationGrace.1
                    @Override // android.content.ComponentCallbacks
                    public void onConfigurationChanged(Configuration configuration) {
                        GboardRamblerRotationGrace.record(context, configuration);
                    }

                    @Override // android.content.ComponentCallbacks
                    public void onLowMemory() {
                    }
                });
                record(context, context.getResources().getConfiguration());
            } catch (Throwable th) {
                logInfo("could not track display changes: " + String.valueOf(th));
            }
            listening = true;
        }
    }

    private static void record(Configuration configuration) {
        record(null, configuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void record(Context context, Configuration configuration) {
        int i;
        int i2;
        int rotation;
        Display display;
        int i3 = Integer.MIN_VALUE;
        if (context == null) {
            i = Integer.MIN_VALUE;
        } else {
            try {
                if (Build.VERSION.SDK_INT >= MAX_INFO_LOGS && (display = context.getDisplay()) != null) {
                    i2 = display.getRotation();
                } else {
                    i2 = Integer.MIN_VALUE;
                }
                if (i2 == Integer.MIN_VALUE) {
                    try {
                        WindowManager windowManager = (WindowManager) context.getSystemService("window");
                        if (windowManager != null && windowManager.getDefaultDisplay() != null) {
                            rotation = windowManager.getDefaultDisplay().getRotation();
                            i = rotation;
                        }
                    } catch (Throwable th) {
                        i3 = i2;
                        i = i3;
                        onDisplayConfigurationWithRotation(configuration.orientation, configuration.screenWidthDp, configuration.screenHeightDp, i, nowUptimeMs());
                    }
                }
                rotation = i2;
                i = rotation;
            } catch (Throwable th2) {
            }
        }
        onDisplayConfigurationWithRotation(configuration.orientation, configuration.screenWidthDp, configuration.screenHeightDp, i, nowUptimeMs());
    }

    private static long nowUptimeMs() {
        LongSupplier longSupplier = clock;
        return longSupplier != null ? longSupplier.getAsLong() : SystemClock.uptimeMillis();
    }

    static void onDisplayConfiguration(int i, int i2, int i3, long j) {
        onDisplayConfigurationWithRotation(i, i2, i3, Integer.MIN_VALUE, j);
    }

    static void onDisplayConfigurationWithRotation(int i, int i2, int i3, int i4, long j) {
        synchronized (LOCK) {
            boolean z = true;
            boolean z2 = orientation != Integer.MIN_VALUE;
            boolean z3 = displayRotation != Integer.MIN_VALUE;
            boolean z4 = (i4 == Integer.MIN_VALUE || (z3 && i4 == displayRotation)) ? false : true;
            if (i == orientation && i2 == widthDp && i3 == heightDp) {
                z = false;
            }
            orientation = i;
            widthDp = i2;
            heightDp = i3;
            if (i4 != Integer.MIN_VALUE) {
                displayRotation = i4;
            }
            if ((z2 && z) || (z3 && z4)) {
                graceUntil = j + DISPLAY_CHANGE_WINDOW_MS;
            }
        }
    }

    private static void logInfo(String str) {
        try {
            if (INFO_LOG_COUNT.getAndIncrement() >= MAX_INFO_LOGS) {
                return;
            }
            Log.i(TAG, LOG_PREFIX + str);
        } catch (Throwable th) {
        }
    }

    static void setClockForTests(LongSupplier longSupplier) {
        clock = longSupplier;
    }

    static void resetForTests() {
        synchronized (LOCK) {
            clock = null;
            INFO_LOG_COUNT.set(0);
            listening = false;
            orientation = Integer.MIN_VALUE;
            widthDp = Integer.MIN_VALUE;
            heightDp = Integer.MIN_VALUE;
            displayRotation = Integer.MIN_VALUE;
            graceUntil = 0L;
        }
    }
}
