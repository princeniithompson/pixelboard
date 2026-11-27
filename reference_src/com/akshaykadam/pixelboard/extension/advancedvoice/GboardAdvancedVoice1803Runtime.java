package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardAdvancedVoice1803Runtime {
    private static final int ADVANCED_VOICE_PREFERENCE_KEY = 0x7F140971;
    private static final int AUTO_PUNCTUATION_PREFERENCE_KEY = 0x7F140972;
    private static final AtomicInteger ERROR_LOG_COUNT = null;
    private static final ConcurrentHashMap FLAG_NAME_FIELDS = null;
    private static final Map HANDLES_BY_LOADER = null;
    private static final AtomicInteger INFO_LOG_COUNT = null;
    private static final String LOG_PREFIX = "[gboard-advanced-voice-18.0.3] ";
    private static final String TAG = "GboardPatches";

    static <clinit>() {
        new AtomicInteger();
        INFO_LOG_COUNT = new AtomicInteger(..);
        new AtomicInteger();
        ERROR_LOG_COUNT = new AtomicInteger(..);
        new ConcurrentHashMap();
        FLAG_NAME_FIELDS = new ConcurrentHashMap(..);
        new WeakHashMap();
        HANDLES_BY_LOADER = new WeakHashMap(..);
        return;
    }

    private GboardAdvancedVoice1803Runtime() {
        new Object();
        return;
    }

    public static boolean after1803NativeSplitReadiness(boolean p0) {
        if (if-nez(p0)) goto L_56;
        GboardAdvancedVoice1803RuntimeSettings.isEnabled();
        if (if-nez(GboardAdvancedVoice1803RuntimeSettings.isEnabled(..))) goto L_9;
      L_9:
        GboardAdvancedVoice1803Runtime.runtimeClassLoader();
        Class.forName("com.google.android.libraries.inputmethod.nativelib.NativeLibHelper", 0, GboardAdvancedVoice1803Runtime.runtimeClassLoader(..));
        Class.forName(..).getDeclaredMethod("c", 2);
        Class.getDeclaredMethod(..).setAccessible(1);
        Boolean.valueOf(0);
        Class.getDeclaredMethod(..).invoke(0, v2);
        Boolean.TRUE.equals(Method.invoke(..));
        Boolean.valueOf(p0);
        GboardAdvancedVoice1803Policy.shouldPromoteNativeReadiness(Boolean.valueOf(..), Boolean.equals(..));
        if (if-eqz(GboardAdvancedVoice1803Policy.shouldPromoteNativeReadiness(..))) goto L_4e;
        GboardAdvancedVoice1803Runtime.logInfo("promoted fused native split readiness after dictation_jni load succeeded");
      L_4e:
        return GboardAdvancedVoice1803Policy.shouldPromoteNativeReadiness(..);
        GboardAdvancedVoice1803Runtime.logError("fused native split readiness check failed", GboardAdvancedVoice1803Policy.shouldPromoteNativeReadiness(..));
        return p0;
      L_56:
        return p0;
    }

    public static Object afterFlagValue(Object p0, Object p1) {
        GboardAdvancedVoice1803RuntimeSettings.isEnabled();
        if (if-nez(GboardAdvancedVoice1803RuntimeSettings.isEnabled(..))) goto L_7;
        return p1;
      L_7:
        GboardAdvancedVoice1803Runtime.readFlagName(p0);
        GboardAdvancedVoice1803StockPolicy.maybeForceStockFlag(GboardAdvancedVoice1803Runtime.readFlagName(..), p1);
        GboardRambler1803StockPolicy.maybeForceStockRouteValue(GboardAdvancedVoice1803Runtime.readFlagName(..), GboardAdvancedVoice1803StockPolicy.maybeForceStockFlag(..));
        Boolean.FALSE.equals(p1);
        if (if-eqz(Boolean.equals(..))) goto L_3f;
        Boolean.TRUE.equals(GboardRambler1803StockPolicy.maybeForceStockRouteValue(..));
        if (if-eqz(Boolean.equals(..))) goto L_3f;
        new StringBuilder();
        new StringBuilder(..).append("forced ");
        StringBuilder.append(..).append(GboardAdvancedVoice1803Runtime.readFlagName(..));
        StringBuilder.append(..).append(" via nxw#g()");
        StringBuilder.append(..).toString();
        GboardAdvancedVoice1803Runtime.logInfo(StringBuilder.toString(..));
      L_3f:
        return GboardRambler1803StockPolicy.maybeForceStockRouteValue(..);
        GboardAdvancedVoice1803Runtime.logError("flag override failed", StringBuilder.toString(..));
        return p1;
    }

    public static void afterInitialVoiceSettings(Context p0, Object p1) {
        GboardAdvancedVoice1803RuntimeSettings.isEnabled();
        if (if-eqz(GboardAdvancedVoice1803RuntimeSettings.isEnabled(..))) goto L_47;
        if (if-eqz(p0)) goto L_47;
        if (if-nez(p1)) goto L_b;
      L_b:
        p1.getClass();
        Object.getClass(..).getClassLoader();
        GboardAdvancedVoice1803Runtime.handles(Class.getClassLoader(..));
        ngaStateProviderMethod.invoke(0, 0);
        ngaInitialStateField.get(0);
        GboardAdvancedVoice1803Runtime.maybeRestoreInitialVoiceSettings(1, 0, Method.invoke(..), Field.get(..), p0, p1, stockPreferenceFactoryMethod, stockPreferenceReadBooleanMethod, preferenceAvailabilityMethod, preferenceCheckedMethod);
        if (if-eqz(GboardAdvancedVoice1803Runtime.maybeRestoreInitialVoiceSettings(..))) goto L_3e;
        GboardAdvancedVoice1803Runtime.logInfo("restored official rows while NgaState=INITIAL");
      L_3e:
        GboardAdvancedVoice1803Runtime.logError("INITIAL voice settings restore failed", GboardAdvancedVoice1803Runtime.handles(..));
      L_46:
        return;
      L_47:
        return;
    }

    public static void afterMddProviderConstructed(Object p0) {
        return;
    }

    public static boolean afterNativeReadiness(boolean p0) {
        if (if-nez(p0)) goto L_31;
        GboardAdvancedVoice1803RuntimeSettings.isEnabled();
        if (if-nez(GboardAdvancedVoice1803RuntimeSettings.isEnabled(..))) goto L_9;
      L_9:
        GboardAdvancedVoice1803Runtime.runtimeClassLoader();
        GboardAdvancedVoice1803Runtime.handles(GboardAdvancedVoice1803Runtime.runtimeClassLoader(..));
        GboardAdvancedVoice1803Runtime.readMemoizedNativeReadiness(nativeReadinessSupplierField, nativeReadinessSupplierMethod);
        Boolean.valueOf(p0);
        GboardAdvancedVoice1803Policy.shouldPromoteNativeReadiness(Boolean.valueOf(..), GboardAdvancedVoice1803Runtime.readMemoizedNativeReadiness(..));
        if (if-eqz(GboardAdvancedVoice1803Policy.shouldPromoteNativeReadiness(..))) goto L_29;
        GboardAdvancedVoice1803Runtime.logInfo("promoted ric#a() after memoized dictation_jni readiness succeeded");
      L_29:
        return GboardAdvancedVoice1803Policy.shouldPromoteNativeReadiness(..);
        GboardAdvancedVoice1803Runtime.logError("native readiness check failed", GboardAdvancedVoice1803Policy.shouldPromoteNativeReadiness(..));
        return p0;
      L_31:
        return p0;
    }

    public static boolean beforeFormatterConstructed(Locale p0, Object p1, boolean p2) {
        return p2;
    }

    private static GboardAdvancedVoice1803Runtime$Handles handles(ClassLoader p0) {
        if (if-eqz(p0)) goto L_3;
      L_3:
        GboardAdvancedVoice1803Runtime.runtimeClassLoader();
      L_7:
        Map.get(GboardAdvancedVoice1803Runtime.runtimeClassLoader(..));
        if (if-nez(Map.get(..))) goto L_16;
      L_16:
        0.get();
      L_1c:
        if (if-eqz(WeakReference.get(..))) goto L_20;
        return WeakReference.get(..);
      L_20:
        new GboardAdvancedVoice1803Runtime$Handles(GboardAdvancedVoice1803Runtime.runtimeClassLoader(..));
        new WeakReference(new GboardAdvancedVoice1803Runtime$Handles(..));
        Map.put(GboardAdvancedVoice1803Runtime.runtimeClassLoader(..), new WeakReference(..));
        return new GboardAdvancedVoice1803Runtime$Handles(..);
        throw GboardAdvancedVoice1803Runtime.runtimeClassLoader(..);
    }

    public static Object includeExactZhTwSupportedLocale(Object p0) {
        return p0;
    }

    private static void invokePreferenceBooleanSafely(Method p0, Object p1, int p2, boolean p3) {
        Integer.valueOf(p2);
        Boolean.valueOf(p3);
        p0.invoke(p1, v2);
      L_11:
        return;
    }

    private static void logError(String p0, Throwable p1) {
        AtomicInteger.getAndIncrement();
        if (if-lt(AtomicInteger.getAndIncrement(..), 8)) goto L_b;
        return;
      L_b:
        new StringBuilder();
        new StringBuilder(..).append("[gboard-advanced-voice-18.0.3] ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), p1);
      L_25:
        return;
    }

    private static void logInfo(String p0) {
        AtomicInteger.getAndIncrement();
        if (if-lt(AtomicInteger.getAndIncrement(..), 30)) goto L_b;
        return;
      L_b:
        new StringBuilder();
        new StringBuilder(..).append("[gboard-advanced-voice-18.0.3] ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        Log.i("GboardPatches", StringBuilder.toString(..));
      L_25:
        return;
    }

    static boolean maybeEnableExactZhTwFormatter(Object[] p0, Field p1, Field p2, Field p3) {
        return 0;
    }

    static boolean maybeRequestExactZhTwMdd(boolean p0, Throwable p1, AtomicBoolean p2, Object p3, Field p4, Constructor p5, Method p6) {
        return 0;
    }

    static boolean maybeRestoreInitialVoiceSettings(boolean p0, Throwable p1, Object p2, Object p3, Object p4, Object p5, Method p6, Method p7, Method p8, Method p9) {
        if (if-eqz(p0)) goto L_99;
        if (if-nez(p1)) goto L_99;
        if (if-eqz(p2)) goto L_99;
        if (if-ne(p2, p3)) goto L_99;
        if (if-eqz(p4)) goto L_99;
        if (if-eqz(p5)) goto L_99;
        if (if-eqz(p6)) goto L_99;
        if (if-eqz(p7)) goto L_99;
        if (if-eqz(p8)) goto L_99;
        if (if-nez(p9)) goto L_17;
      L_17:
        p6.invoke(0, v3);
        if (if-nez(Method.invoke(..))) goto L_23;
        return 0;
      L_23:
        Integer.valueOf(0x7F140971);
        Boolean.valueOf(1);
        p7.invoke(Method.invoke(..), v4);
        Integer.valueOf(0x7F140972);
        Boolean.valueOf(1);
        p7.invoke(Method.invoke(..), v8);
        if (if-eqz(v8)) goto L_98;
        if (if-nez(v8)) goto L_55;
      L_55:
        Integer.valueOf(0x7F140971);
        p9.invoke(p5, v4);
        Integer.valueOf(0x7F140972);
        p9.invoke(p5, v2);
        Integer.valueOf(0x7F140971);
        Boolean.valueOf(1);
        p8.invoke(p5, v2);
        Integer.valueOf(0x7F140972);
        Boolean.valueOf(1);
        p8.invoke(p5, v2);
        return 1;
        GboardAdvancedVoice1803Runtime.rollbackInitialVoiceSettings(p5, p8, p9);
        GboardAdvancedVoice1803Runtime.logError("INITIAL voice settings apply failed", v2);
        return 0;
      L_98:
        return 0;
      L_99:
        return 0;
    }

    static String readFlagName(Object p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.getClass();
        GboardAdvancedVoice1803Runtime.resolveFlagNameField(Object.getClass(..));
        if (if-nez(GboardAdvancedVoice1803Runtime.resolveFlagNameField(..))) goto L_f;
      L_f:
        Field.get(p0);
      L_16:
        return Field.get(..);
    }

    static boolean readMemoizedNativeReadiness(Field p0, Method p1) {
        if (if-eqz(p0)) goto L_1b;
        if (if-nez(p1)) goto L_6;
      L_6:
        p0.get(0);
        if (if-nez(Field.get(..))) goto L_e;
        return 0;
      L_e:
        p1.invoke(Field.get(..), 0);
        Boolean.TRUE.equals(Method.invoke(..));
        return Boolean.equals(..);
      L_1b:
        return 0;
    }

    private static Field resolveFlagNameField(Class p0) {
        ConcurrentHashMap.get(p0);
        if (if-eqz(ConcurrentHashMap.get(..))) goto L_b;
        return ConcurrentHashMap.get(..);
      L_b:
        p0.getDeclaredField("a");
        Class.getDeclaredField(..).getType();
        if (if-eq(Field.getType(..), String.class)) goto L_1b;
        return 0;
      L_1b:
        Class.getDeclaredField(..).setAccessible(1);
        ConcurrentHashMap.putIfAbsent(0, Class.getDeclaredField(..));
        if (if-eqz(ConcurrentHashMap.putIfAbsent(..))) goto L_2a;
      L_2a:
        return ConcurrentHashMap.putIfAbsent(..);
    }

    private static void rollbackInitialVoiceSettings(Object p0, Method p1, Method p2) {
        GboardAdvancedVoice1803Runtime.invokePreferenceBooleanSafely(p1, p0, 0x7F140971, 0);
        GboardAdvancedVoice1803Runtime.invokePreferenceBooleanSafely(p1, p0, 0x7F140972, 0);
        GboardAdvancedVoice1803Runtime.invokePreferenceBooleanSafely(p2, p0, 0x7F140971, 0);
        GboardAdvancedVoice1803Runtime.invokePreferenceBooleanSafely(p2, p0, 0x7F140972, 0);
        return;
    }

    private static ClassLoader runtimeClassLoader() {
        GboardAdvancedVoice1803Runtime.class.getClassLoader();
        if (if-eqz(Class.getClassLoader(..))) goto L_9;
        return Class.getClassLoader(..);
      L_9:
        new IllegalStateException("Advanced Voice runtime has no ClassLoader");
        throw new IllegalStateException(..);
    }

    public static void seedApplicationContext(Context p0) {
        GboardAdvancedVoice1803RuntimeSettings.seedApplicationContext(p0);
        GboardAdvancedVoice1803Runtime.logError("constructor context seed failed", p0);
      L_a:
        return;
    }

}
