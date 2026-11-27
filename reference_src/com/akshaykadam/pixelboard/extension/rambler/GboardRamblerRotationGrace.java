package com.akshaykadam.pixelboard.extension.rambler;

public final class GboardRamblerRotationGrace {
    static final long BASELINE_DEACTIVATION_DELAY_MS = 1000L;
    static final long DEACTIVATION_GRACE_MS = 2500L;
    static final long DISPLAY_CHANGE_WINDOW_MS = 2000L;
    private static final AtomicInteger INFO_LOG_COUNT = null;
    private static final Object LOCK = null;
    private static final String LOG_PREFIX = "[rambler-rotation-grace] ";
    private static final int MAX_INFO_LOGS = 30;
    private static final String TAG = "GboardPatches";
    private static final int UNKNOWN = -2147483648;
    private static LongSupplier clock;
    private static int displayRotation;
    private static long graceUntil;
    private static int heightDp;
    private static boolean listening;
    private static int orientation;
    private static int widthDp;

    static void -$$Nest$smrecord(Context p0, Configuration p1) {
        GboardRamblerRotationGrace.record(p0, p1);
        return;
    }

    static <clinit>() {
        new AtomicInteger();
        INFO_LOG_COUNT = new AtomicInteger(..);
        new Object();
        LOCK = new Object(..);
        orientation = 0x80000000;
        widthDp = 0x80000000;
        heightDp = 0x80000000;
        displayRotation = 0x80000000;
        return;
    }

    private GboardRamblerRotationGrace() {
        new Object();
        return;
    }

    static long deactivationDelayMs() {
        GboardRamblerRotationGrace.nowUptimeMs();
        GboardRamblerRotationGrace.deactivationDelayMs(GboardRamblerRotationGrace.nowUptimeMs(..), v1);
        if (if-lez(1000L)) goto L_2a;
        new StringBuilder();
        new StringBuilder(..).append("display changed, keeping Rambler alive for ");
        StringBuilder.append(..).append(GboardRamblerRotationGrace.deactivationDelayMs(..), v1);
        StringBuilder.append(..).append(" ms");
        StringBuilder.append(..).toString();
        GboardRamblerRotationGrace.logInfo(StringBuilder.toString(..));
      L_2a:
        return GboardRamblerRotationGrace.deactivationDelayMs(..);
    }

    static long deactivationDelayMs(long p0) {
        if (if-gtz(p0)) goto L_9;
      L_9:
      L_b:
        return 1000L;
    }

    static void ensureListening() {
        if (if-eqz(GboardRamblerRotationGrace.listening)) goto L_5;
        return;
      L_5:
        GboardRambler1803OfficialSelectionRuntime.applicationContext();
        GboardRamblerRotationGrace.ensureListening(GboardRambler1803OfficialSelectionRuntime.applicationContext(..));
        return;
    }

    static void ensureListening(Context p0) {
        if (if-nez(GboardRamblerRotationGrace.listening)) goto L_47;
        if (if-nez(p0)) goto L_7;
      L_7:
        if (if-eqz(GboardRamblerRotationGrace.listening)) goto L_10;
        return;
      L_10:
        new GboardRamblerRotationGrace$1(p0);
        p0.registerComponentCallbacks(new GboardRamblerRotationGrace$1(..));
        p0.getResources();
        Context.getResources(..).getConfiguration();
        GboardRamblerRotationGrace.record(p0, Resources.getConfiguration(..));
        String.valueOf(p0);
        new StringBuilder();
        new StringBuilder(..).append("could not track display changes: ");
        StringBuilder.append(..).append(String.valueOf(..));
        StringBuilder.append(..).toString();
        GboardRamblerRotationGrace.logInfo(StringBuilder.toString(..));
      L_3f:
        listening = 1;
        return;
        throw 1;
      L_47:
        return;
    }

    private static void logInfo(String p0) {
        AtomicInteger.getAndIncrement();
        if (if-lt(AtomicInteger.getAndIncrement(..), 30)) goto L_b;
        return;
      L_b:
        new StringBuilder();
        new StringBuilder(..).append("[rambler-rotation-grace] ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        Log.i("GboardPatches", StringBuilder.toString(..));
      L_25:
        return;
    }

    private static long nowUptimeMs() {
        if (if-eqz(GboardRamblerRotationGrace.clock)) goto L_9;
        GboardRamblerRotationGrace.clock.getAsLong();
      L_9:
        SystemClock.uptimeMillis();
      L_d:
        return SystemClock.uptimeMillis(..);
    }

    static void onDisplayConfiguration(int p0, int p1, int p2, long p3) {
        GboardRamblerRotationGrace.onDisplayConfigurationWithRotation(p0, p1, p2, 0x80000000, p3, v5);
        return;
    }

    static void onDisplayConfigurationWithRotation(int p0, int p1, int p2, int p3, long p4) {
        if (if-eq(GboardRamblerRotationGrace.orientation, 0x80000000)) goto L_d;
      L_d:
      L_e:
        if (if-eq(GboardRamblerRotationGrace.displayRotation, 0x80000000)) goto L_14;
      L_14:
      L_15:
        if (if-eq(p3, 0x80000000)) goto L_1f;
        if (if-eqz(0)) goto L_1d;
        if (if-eq(p3, GboardRamblerRotationGrace.displayRotation)) goto L_1f;
      L_1d:
      L_1f:
      L_20:
        if (if-ne(p0, GboardRamblerRotationGrace.orientation)) goto L_2e;
        if (if-ne(p1, GboardRamblerRotationGrace.widthDp)) goto L_2e;
        if (if-eq(p2, GboardRamblerRotationGrace.heightDp)) goto L_2d;
      L_2d:
      L_2e:
        orientation = p0;
        widthDp = p1;
        heightDp = p2;
        if (if-eq(p3, 0x80000000)) goto L_38;
        displayRotation = p3;
      L_38:
        if (if-eqz(0)) goto L_3c;
        if (if-nez(0)) goto L_40;
      L_3c:
        if (if-eqz(0)) goto L_45;
        if (if-eqz(0)) goto L_45;
      L_40:
        graceUntil = p4;
      L_45:
        return;
        throw 2000L;
    }

    private static void record(Context p0, Configuration p1) {
        if (if-eqz(p0)) goto L_3d;
        if (if-lt(Build$VERSION.SDK_INT, 30)) goto L_17;
        p0.getDisplay();
        if (if-eqz(Context.getDisplay(..))) goto L_17;
        Context.getDisplay(..).getRotation();
      L_17:
      L_18:
        if (if-ne(0x80000000, 0x80000000)) goto L_37;
        p0.getSystemService("window");
        if (if-eqz(Context.getSystemService(..))) goto L_37;
        Context.getSystemService(..).getDefaultDisplay();
        if (if-eqz(WindowManager.getDefaultDisplay(..))) goto L_37;
        Context.getSystemService(..).getDefaultDisplay();
        WindowManager.getDefaultDisplay(..).getRotation();
      L_37:
      L_38:
      L_3b:
      L_3d:
      L_3e:
        GboardRamblerRotationGrace.nowUptimeMs();
        GboardRamblerRotationGrace.onDisplayConfigurationWithRotation(orientation, screenWidthDp, screenHeightDp, 0x80000000, GboardRamblerRotationGrace.nowUptimeMs(..), v7);
        return;
    }

    private static void record(Configuration p0) {
        GboardRamblerRotationGrace.record(0, p0);
        return;
    }

    static void resetForTests() {
        clock = 0;
        AtomicInteger.set(0);
        listening = 0;
        orientation = 0x80000000;
        widthDp = 0x80000000;
        heightDp = 0x80000000;
        displayRotation = 0x80000000;
        graceUntil = 0L;
        return;
        throw 0L;
    }

    static void setClockForTests(LongSupplier p0) {
        clock = p0;
        return;
    }

}
