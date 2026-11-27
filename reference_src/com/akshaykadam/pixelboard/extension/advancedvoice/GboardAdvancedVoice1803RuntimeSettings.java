package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardAdvancedVoice1803RuntimeSettings {
    private static final AtomicInteger FAILURE_LOG_COUNT = null;
    private static final String LOG_PREFIX = "[gboard-advanced-voice-settings] ";
    private static final Object SNAPSHOT_LOCK = null;
    private static final String TAG = "GboardPatches";
    private static Context applicationContext;
    private static String backendOverrideForTest;
    private static GboardAdvancedVoice1803RuntimeSettings$Snapshot cachedSnapshot;
    private static Boolean enabledOverrideForTest;

    static <clinit>() {
        new Object();
        SNAPSHOT_LOCK = new Object(..);
        new AtomicInteger();
        FAILURE_LOG_COUNT = new AtomicInteger(..);
        return;
    }

    private GboardAdvancedVoice1803RuntimeSettings() {
        new Object();
        return;
    }

    public static void clearEnabledOverrideForTest() {
        enabledOverrideForTest = 0;
        backendOverrideForTest = 0;
        cachedSnapshot = 0;
        applicationContext = 0;
        AtomicInteger.set(0);
        return;
    }

    private static GboardAdvancedVoice1803RuntimeSettings$Snapshot defaultSnapshot(String p0) {
        new GboardAdvancedVoice1803RuntimeSettings$Snapshot(1, "advanced", p0);
        return new GboardAdvancedVoice1803RuntimeSettings$Snapshot(..);
    }

    public static GboardVoiceInputMode effectiveMode() {
        if (if-eqz(GboardAdvancedVoice1803RuntimeSettings.enabledOverrideForTest)) goto L_14;
        if (if-eqz(GboardAdvancedVoice1803RuntimeSettings.enabledOverrideForTest)) goto L_b;
        Boolean.booleanValue();
      L_b:
      L_c:
        if (if-eqz(1)) goto L_11;
      L_11:
      L_13:
        return GboardVoiceInputMode.STANDARD;
      L_14:
        GboardAdvancedVoice1803RuntimeSettings.snapshot();
        return effectiveMode;
    }

    static void invalidateCachedSnapshot() {
        cachedSnapshot = 0;
        return;
    }

    public static boolean isEnabled() {
        if (if-eqz(GboardAdvancedVoice1803RuntimeSettings.enabledOverrideForTest)) goto L_9;
        Boolean.booleanValue();
      L_9:
        GboardAdvancedVoice1803RuntimeSettings.snapshot();
      L_f:
        return enabled;
        return 0;
    }

    public static boolean isRamblerEnabled() {
        return 0;
    }

    public static boolean isZhTwPunctuationInterventionEnabled() {
        return 0;
    }

    private static GboardAdvancedVoice1803RuntimeSettings$Snapshot loadSnapshot() {
        GboardAdvancedVoice1803RuntimeSettings.resolveContext();
        if (if-nez(GboardAdvancedVoice1803RuntimeSettings.resolveContext(..))) goto L_8;
        return 0;
      L_8:
        GboardPatchesSettings.preferences(GboardAdvancedVoice1803RuntimeSettings.resolveContext(..));
        GboardAdvancedVoiceSettings.ensureDefaults(GboardPatchesSettings.preferences(..));
        GboardAdvancedVoice1803RuntimeSettings.snapshotFromPreferences(GboardPatchesSettings.preferences(..));
        return GboardAdvancedVoice1803RuntimeSettings.snapshotFromPreferences(..);
        GboardAdvancedVoice1803RuntimeSettings.logFailure("failed to read local settings", GboardAdvancedVoice1803RuntimeSettings.snapshotFromPreferences(..));
        return 0;
    }

    private static void logFailure(String p0, Throwable p1) {
        AtomicInteger.getAndIncrement();
        if (if-lt(AtomicInteger.getAndIncrement(..), 6)) goto L_a;
        return;
      L_a:
        new StringBuilder();
        new StringBuilder(..).append("[gboard-advanced-voice-settings] ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), p1);
      L_24:
        return;
    }

    private static Context reflectedApplicationContext(String p0, String p1) {
        Class.forName(p0);
        Class.forName(..).getMethod(p1, v3);
        Class.getMethod(..).invoke(0, Class.forName(..));
        if (if-nez(Class.forName(..))) goto L_17;
        return 0;
      L_17:
        Method.invoke(..).getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_20;
      L_20:
        return Context.getApplicationContext(..);
        new StringBuilder();
        new StringBuilder(..).append("failed to resolve application context via ");
        StringBuilder.append(..).append(Context.getApplicationContext(..));
        StringBuilder.append(..).toString();
        GboardAdvancedVoice1803RuntimeSettings.logFailure(StringBuilder.toString(..), Context.getApplicationContext(..));
        return 0;
    }

    private static Context resolveContext() {
        if (if-eqz(GboardAdvancedVoice1803RuntimeSettings.applicationContext)) goto L_5;
        return GboardAdvancedVoice1803RuntimeSettings.applicationContext;
      L_5:
        GboardAdvancedVoice1803RuntimeSettings.reflectedApplicationContext("android.app.ActivityThread", "currentApplication");
        if (if-nez(GboardAdvancedVoice1803RuntimeSettings.reflectedApplicationContext(..))) goto L_17;
        GboardAdvancedVoice1803RuntimeSettings.reflectedApplicationContext("android.app.AppGlobals", "getInitialApplication");
      L_17:
        applicationContext = GboardAdvancedVoice1803RuntimeSettings.reflectedApplicationContext(..);
        return GboardAdvancedVoice1803RuntimeSettings.reflectedApplicationContext(..);
    }

    static void seedApplicationContext(Context p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_b;
      L_b:
      L_d:
        if (if-ne(GboardAdvancedVoice1803RuntimeSettings.applicationContext, Context.getApplicationContext(..))) goto L_12;
        return;
      L_12:
        if (if-eq(GboardAdvancedVoice1803RuntimeSettings.applicationContext, Context.getApplicationContext(..))) goto L_1e;
        applicationContext = Context.getApplicationContext(..);
        cachedSnapshot = 0;
      L_1e:
        return;
        throw 0;
    }

    public static void setBackendOverrideForTest(String p0) {
        backendOverrideForTest = p0;
        return;
    }

    public static void setEnabledOverrideForTest(boolean p0) {
        Boolean.valueOf(p0);
        enabledOverrideForTest = Boolean.valueOf(..);
        return;
    }

    static GboardAdvancedVoice1803RuntimeSettings$Snapshot snapshot() {
        if (if-eqz(GboardAdvancedVoice1803RuntimeSettings.cachedSnapshot)) goto L_5;
        return GboardAdvancedVoice1803RuntimeSettings.cachedSnapshot;
      L_5:
        if (if-eqz(GboardAdvancedVoice1803RuntimeSettings.cachedSnapshot)) goto L_e;
        return GboardAdvancedVoice1803RuntimeSettings.cachedSnapshot;
      L_e:
        GboardAdvancedVoice1803RuntimeSettings.loadSnapshot();
        if (if-nez(GboardAdvancedVoice1803RuntimeSettings.loadSnapshot(..))) goto L_1c;
        GboardAdvancedVoice1803RuntimeSettings.defaultSnapshot("transient-defaults");
        return GboardAdvancedVoice1803RuntimeSettings.defaultSnapshot(..);
      L_1c:
        cachedSnapshot = GboardAdvancedVoice1803RuntimeSettings.defaultSnapshot(..);
        return GboardAdvancedVoice1803RuntimeSettings.defaultSnapshot(..);
        throw GboardAdvancedVoice1803RuntimeSettings.defaultSnapshot(..);
    }

    static GboardAdvancedVoice1803RuntimeSettings$Snapshot snapshotFromPreferences(SharedPreferences p0) {
        if (if-nez(p0)) goto L_9;
        GboardAdvancedVoice1803RuntimeSettings.defaultSnapshot("defaults");
        return GboardAdvancedVoice1803RuntimeSettings.defaultSnapshot(..);
      L_9:
        GboardAdvancedVoiceSettings.readEnabled(GboardAdvancedVoice1803RuntimeSettings.defaultSnapshot(..));
        GboardAdvancedVoiceSettings.readBackend(GboardAdvancedVoice1803RuntimeSettings.defaultSnapshot(..));
        new GboardAdvancedVoice1803RuntimeSettings$Snapshot(GboardAdvancedVoiceSettings.readEnabled(..), GboardAdvancedVoiceSettings.readBackend(..), "local");
        return new GboardAdvancedVoice1803RuntimeSettings$Snapshot(..);
        GboardAdvancedVoice1803RuntimeSettings.logFailure("failed to parse settings", GboardAdvancedVoiceSettings.readBackend(..));
        GboardAdvancedVoice1803RuntimeSettings.defaultSnapshot("local-error");
        return GboardAdvancedVoice1803RuntimeSettings.defaultSnapshot(..);
    }

}
