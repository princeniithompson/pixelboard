package com.akshaykadam.pixelboard.extension.rambler;

public final class GboardRambler1803OfficialSelectionRuntime {
    private static final ThreadLocal DEFAULT_SELECTION_SUPPRESSION_DEPTH;
    private static final ThreadLocal VOICE_SETTINGS_SCOPE_DEPTH;
    private static Boolean officialRamblerSelected;

    static <clinit>() {
        new ThreadLocal();
        VOICE_SETTINGS_SCOPE_DEPTH = new ThreadLocal(..);
        new ThreadLocal();
        DEFAULT_SELECTION_SUPPRESSION_DEPTH = new ThreadLocal(..);
        return;
    }

    private GboardRambler1803OfficialSelectionRuntime() {
        new Object();
        return;
    }

    static Context applicationContext() {
        GboardRambler1803OfficialSelectionRuntime.resolveContext();
        return GboardRambler1803OfficialSelectionRuntime.resolveContext(..);
    }

    private static void decrement(ThreadLocal p0) {
        GboardRambler1803OfficialSelectionRuntime.depth(p0);
        if (if-gtz(GboardRambler1803OfficialSelectionRuntime.depth(..))) goto L_c;
        p0.remove();
      L_c:
        Integer.valueOf(GboardRambler1803OfficialSelectionRuntime.depth(..));
        p0.set(Integer.valueOf(..));
      L_13:
        return;
    }

    private static int depth(ThreadLocal p0) {
        p0.get();
        if (if-nez(ThreadLocal.get(..))) goto L_a;
      L_a:
        0.intValue();
      L_e:
        return Integer.intValue(..);
    }

    public static void enterDefaultSelectionSuppression() {
        GboardRambler1803OfficialSelectionRuntime.depth(GboardRambler1803OfficialSelectionRuntime.DEFAULT_SELECTION_SUPPRESSION_DEPTH);
        Integer.valueOf(GboardRambler1803OfficialSelectionRuntime.depth(..));
        ThreadLocal.set(Integer.valueOf(..));
        return;
    }

    public static void enterVoiceSettingsScope() {
        GboardRambler1803OfficialSelectionRuntime.depth(GboardRambler1803OfficialSelectionRuntime.VOICE_SETTINGS_SCOPE_DEPTH);
        Integer.valueOf(GboardRambler1803OfficialSelectionRuntime.depth(..));
        ThreadLocal.set(Integer.valueOf(..));
        return;
    }

    public static void exitDefaultSelectionSuppression() {
        GboardRambler1803OfficialSelectionRuntime.decrement(GboardRambler1803OfficialSelectionRuntime.DEFAULT_SELECTION_SUPPRESSION_DEPTH);
        return;
    }

    public static void exitVoiceSettingsScope() {
        GboardRambler1803OfficialSelectionRuntime.decrement(GboardRambler1803OfficialSelectionRuntime.VOICE_SETTINGS_SCOPE_DEPTH);
        return;
    }

    private static boolean hasExplicitlyDisabledPreference() {
        GboardRambler1803OfficialSelectionRuntime.resolveContext();
        if (if-nez(GboardRambler1803OfficialSelectionRuntime.resolveContext(..))) goto L_a;
        return 1;
      L_a:
        GboardRambler1803OfficialSelectionRuntime.resolveStockPreferences(GboardRambler1803OfficialSelectionRuntime.resolveContext(..));
        if (if-eqz(GboardRambler1803OfficialSelectionRuntime.resolveStockPreferences(..))) goto L_1c;
        SharedPreferences.contains("enable_jetson");
        if (if-eqz(SharedPreferences.contains(..))) goto L_1c;
        SharedPreferences.getBoolean("enable_jetson", 1);
        return SharedPreferences.getBoolean(..);
      L_1c:
      L_1e:
        return 0;
    }

    private static boolean isDefaultSelectionSuppressed() {
        GboardRambler1803OfficialSelectionRuntime.depth(GboardRambler1803OfficialSelectionRuntime.DEFAULT_SELECTION_SUPPRESSION_DEPTH);
        if (if-lez(GboardRambler1803OfficialSelectionRuntime.depth(..))) goto L_a;
      L_a:
      L_b:
        return 0;
    }

    private static boolean isVoiceSettingsScopeActive() {
        GboardRambler1803OfficialSelectionRuntime.depth(GboardRambler1803OfficialSelectionRuntime.VOICE_SETTINGS_SCOPE_DEPTH);
        if (if-lez(GboardRambler1803OfficialSelectionRuntime.depth(..))) goto L_a;
      L_a:
      L_b:
        return 0;
    }

    private static Boolean readOfficialSelection() {
        GboardRambler1803OfficialSelectionRuntime.resolveContext();
        if (if-nez(GboardRambler1803OfficialSelectionRuntime.resolveContext(..))) goto L_c;
        return 0;
      L_c:
        GboardRambler1803OfficialSelectionRuntime.resolveStockPreferences(GboardRambler1803OfficialSelectionRuntime.resolveContext(..));
        if (if-eqz(GboardRambler1803OfficialSelectionRuntime.resolveStockPreferences(..))) goto L_3a;
        SharedPreferences.contains("enable_jetson");
        if (if-eqz(SharedPreferences.contains(..))) goto L_26;
        SharedPreferences.getBoolean("enable_jetson", 1);
        Boolean.valueOf(SharedPreferences.getBoolean(..));
        officialRamblerSelected = Boolean.valueOf(..);
        return GboardRambler1803OfficialSelectionRuntime.officialRamblerSelected;
      L_26:
        SharedPreferences.edit();
        SharedPreferences.edit(..).putBoolean(GboardRambler1803OfficialSelectionRuntime.officialRamblerSelected, 1);
        SharedPreferences$Editor.apply();
      L_33:
        officialRamblerSelected = Boolean.TRUE;
        return Boolean.TRUE;
      L_3a:
        Context.getClassLoader();
        Class.forName("nca", 0, Context.getClassLoader(..));
        Class.forName(..).getDeclaredMethod(SharedPreferences.edit(..), v7);
        Class.getDeclaredMethod(..).setAccessible(1);
        Class.getDeclaredMethod(..).invoke(0, Method.setAccessible(..));
        Boolean.TRUE.equals(Method.invoke(..));
        if (if-eqz(Boolean.equals(..))) goto L_69;
        officialRamblerSelected = Boolean.TRUE;
        return Boolean.TRUE;
      L_69:
      L_6b:
        Class.forName("mvq", 0, Boolean.TRUE);
        Class.forName(..).getDeclaredMethod(SharedPreferences.edit(..), Boolean.TRUE);
        Class.getDeclaredMethod(..).setAccessible(1);
        Class.getDeclaredMethod(..).invoke(0, Method.setAccessible(..));
        Boolean.TRUE.equals(Method.invoke(..));
        if (if-eqz(Boolean.equals(..))) goto L_95;
        officialRamblerSelected = Boolean.TRUE;
        return Boolean.TRUE;
      L_95:
      L_97:
        Class.forName("aaeo", 0, Boolean.TRUE);
        Class.forName(..).getDeclaredMethod(SharedPreferences.edit(..), Boolean.TRUE);
        Class.getDeclaredMethod(..).setAccessible(1);
        Class.getDeclaredMethod(..).invoke(0, Method.setAccessible(..));
        Boolean.TRUE.equals(Method.invoke(..));
        if (if-eqz(Boolean.equals(..))) goto L_c1;
        officialRamblerSelected = Boolean.TRUE;
        return Boolean.TRUE;
      L_c1:
      L_c3:
        Class.forName("mqk", 0, Boolean.TRUE);
        Class.forName(..).getDeclaredMethod(SharedPreferences.edit(..), "mqk");
        Class.getDeclaredMethod(..).setAccessible(1);
        Class.getDeclaredMethod(..).invoke(0, Method.setAccessible(..));
        Boolean.TRUE.equals(Method.invoke(..));
        if (if-eqz(Boolean.equals(..))) goto L_ed;
        officialRamblerSelected = Boolean.TRUE;
        return Boolean.TRUE;
      L_ed:
      L_ef:
        officialRamblerSelected = Boolean.TRUE;
        return Boolean.TRUE;
        return 0;
    }

    private static Context reflectedContext(String p0, String p1) {
        Class.forName(p0);
        Class.forName(..).getMethod(p1, v2);
        Class.getMethod(..).invoke(0, p1);
        if (if-eqz(p1)) goto L_20;
        Method.invoke(..).getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_1f;
      L_1f:
        return Context.getApplicationContext(..);
      L_20:
      L_22:
        return 0;
    }

    static void resetForTests() {
        ThreadLocal.remove();
        ThreadLocal.remove();
        officialRamblerSelected = 0;
        return;
    }

    private static Context resolveContext() {
        GboardRambler1803OfficialSelectionRuntime.reflectedContext("android.app.ActivityThread", "currentApplication");
        if (if-nez(GboardRambler1803OfficialSelectionRuntime.reflectedContext(..))) goto L_12;
        GboardRambler1803OfficialSelectionRuntime.reflectedContext("android.app.AppGlobals", "getInitialApplication");
      L_12:
        return GboardRambler1803OfficialSelectionRuntime.reflectedContext(..);
    }

    private static SharedPreferences resolveStockPreferences(Context p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.isDeviceProtectedStorage();
        if (if-nez(Context.isDeviceProtectedStorage(..))) goto L_16;
        p0.createDeviceProtectedStorageContext();
        if (if-eqz(Context.createDeviceProtectedStorageContext(..))) goto L_13;
      L_13:
      L_14:
      L_16:
      L_17:
        PreferenceManager.getDefaultSharedPreferences(p0);
        return PreferenceManager.getDefaultSharedPreferences(..);
        PreferenceManager.getDefaultSharedPreferences(PreferenceManager.getDefaultSharedPreferences(..));
        return PreferenceManager.getDefaultSharedPreferences(..);
        return 0;
    }

    public static boolean shouldEnableAgenticDictation() {
        GboardRambler1803OfficialSelectionRuntime.isDefaultSelectionSuppressed();
        if (if-eqz(GboardRambler1803OfficialSelectionRuntime.isDefaultSelectionSuppressed(..))) goto L_8;
        return 0;
      L_8:
        GboardRambler1803OfficialSelectionRuntime.isVoiceSettingsScopeActive();
        if (if-eqz(GboardRambler1803OfficialSelectionRuntime.isVoiceSettingsScopeActive(..))) goto L_10;
        return 1;
      L_10:
        if (if-nez(GboardRambler1803OfficialSelectionRuntime.officialRamblerSelected)) goto L_18;
        GboardRambler1803OfficialSelectionRuntime.readOfficialSelection();
      L_18:
        if (if-eqz(GboardRambler1803OfficialSelectionRuntime.readOfficialSelection(..))) goto L_20;
        Boolean.booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_21;
      L_20:
      L_21:
        return 1;
    }

    public static void updateOfficialSelection(boolean p0) {
        if (if-nez(p0)) goto L_9;
        GboardRambler1803OfficialSelectionRuntime.hasExplicitlyDisabledPreference();
        if (if-nez(GboardRambler1803OfficialSelectionRuntime.hasExplicitlyDisabledPreference(..))) goto L_9;
        return;
      L_9:
        Boolean.valueOf(p0);
        officialRamblerSelected = Boolean.valueOf(..);
        return;
    }

}
