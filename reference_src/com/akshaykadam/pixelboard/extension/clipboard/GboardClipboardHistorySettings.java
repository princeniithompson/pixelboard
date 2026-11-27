package com.akshaykadam.pixelboard.extension.clipboard;

public final class GboardClipboardHistorySettings {
    public static final String[] ALL_DURATIONS = null;
    public static final String DEFAULT_DURATION = "24";
    public static final String DURATION_1_HOUR = "1";
    public static final String DURATION_24_HOURS = "24";
    public static final String DURATION_30_DAYS = "720";
    public static final String DURATION_7_DAYS = "168";
    public static final long DURATION_MS_1_HOUR = 3600000L;
    public static final long DURATION_MS_24_HOURS = 86400000L;
    public static final long DURATION_MS_30_DAYS = 2592000000L;
    public static final long DURATION_MS_7_DAYS = 604800000L;
    public static final long DURATION_MS_NEVER = 3153600000000L;
    public static final String DURATION_NEVER = "876000";
    public static final String GBOARD_NATIVE_PREF_KEY = "clipboard_history_retention";
    public static final String PREF_KEY_HISTORY_DURATION = "clipboard_history_duration";
    private static Method currentApplication;

    static <clinit>() {
        ALL_DURATIONS = v0;
        return;
    }

    private GboardClipboardHistorySettings() {
        new Object();
        return;
    }

    static Context applicationContext() {
        if (if-nez(GboardClipboardHistorySettings.currentApplication)) goto L_16;
        Class.forName("android.app.ActivityThread");
        Class.forName(..).getMethod("currentApplication", v4);
        currentApplication = Class.getMethod(..);
      L_16:
        Class.getMethod(..).invoke(0, 0);
        if (if-eqz(0)) goto L_23;
      L_23:
        return Method.invoke(..);
        return Method.invoke(..);
    }

    public static void ensureDefaults(SharedPreferences p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        p0.contains("clipboard_history_duration");
        if (if-nez(SharedPreferences.contains(..))) goto L_18;
        p0.edit();
        SharedPreferences.edit(..).putString("clipboard_history_duration", "24");
        SharedPreferences$Editor.apply();
      L_18:
        return;
    }

    static SharedPreferences gboardPreferences(Context p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_f;
        0.getApplicationContext();
      L_f:
      L_10:
        Context.getApplicationContext(..).isDeviceProtectedStorage();
        if (if-nez(Context.isDeviceProtectedStorage(..))) goto L_1d;
        Context.getApplicationContext(..).createDeviceProtectedStorageContext();
        if (if-eqz(Context.createDeviceProtectedStorageContext(..))) goto L_1d;
      L_1d:
        PreferenceManager.getDefaultSharedPreferences(Context.createDeviceProtectedStorageContext(..));
        return PreferenceManager.getDefaultSharedPreferences(..);
    }

    public static boolean isOneHourRetention(Context p0) {
        GboardClipboardHistorySettings.readGboardDuration(p0);
        "1".equals(GboardClipboardHistorySettings.readGboardDuration(..));
        return String.equals(..);
    }

    public static SharedPreferences preferences(Context p0) {
        GboardPatchesSettings.preferences(p0);
        return GboardPatchesSettings.preferences(..);
    }

    public static String readDuration(SharedPreferences p0) {
        if (if-nez(p0)) goto L_5;
        return "24";
      L_5:
        p0.getString("clipboard_history_duration", "24");
        GboardClipboardHistorySettings.sanitize(SharedPreferences.getString(..));
        return GboardClipboardHistorySettings.sanitize(..);
        return "24";
    }

    public static String readGboardDuration(Context p0) {
        GboardClipboardHistorySettings.gboardPreferences(p0);
        if (if-eqz(GboardClipboardHistorySettings.gboardPreferences(..))) goto L_13;
        SharedPreferences.getString("clipboard_history_retention", "24");
        GboardClipboardHistorySettings.sanitize(SharedPreferences.getString(..));
        return GboardClipboardHistorySettings.sanitize(..);
      L_13:
      L_15:
        return "24";
    }

    public static String sanitize(String p0) {
        if (if-eqz(p0)) goto L_4b;
        "1h".equals(p0);
        if (if-eqz(String.equals(..))) goto L_f;
        return "1";
      L_f:
        "24h".equals("1");
        if (if-eqz(String.equals(..))) goto L_18;
        return "24";
      L_18:
        "7d".equals("1");
        if (if-eqz(String.equals(..))) goto L_23;
        return "168";
      L_23:
        "30d".equals("168");
        if (if-eqz(String.equals(..))) goto L_2e;
        return "720";
      L_2e:
        "never".equals("720");
        if (if-eqz(String.equals(..))) goto L_39;
        return "876000";
      L_39:
      L_3d:
        if (if-ge(0, v2)) goto L_4b;
        String.equals("876000");
        if (if-eqz(String.equals(..))) goto L_48;
        return "876000";
      L_48:
      L_4b:
        return "24";
    }

    public static void syncToGboardPreferences(Context p0, String p1) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        PreferenceManager.getDefaultSharedPreferences(p0);
        if (if-eqz(PreferenceManager.getDefaultSharedPreferences(..))) goto L_1a;
        SharedPreferences.edit();
        GboardClipboardHistorySettings.sanitize(p1);
        SharedPreferences.edit(..).putString("clipboard_history_retention", GboardClipboardHistorySettings.sanitize(..));
        SharedPreferences$Editor.apply();
      L_1a:
      L_1c:
        return;
    }

    public static long toMillis(String p0) {
        if (if-nez(p0)) goto L_6;
        return 86400000L;
      L_6:
        GboardClipboardHistorySettings.sanitize(p0);
        String.hashCode();
      L_11:
        String.equals("876000");
        if (if-eqz(String.equals(..))) goto L_11;
        3.equals("720");
        if (if-eqz(String.equals(..))) goto L_11;
        2.equals("168");
        if (if-eqz(String.equals(..))) goto L_11;
        1.equals("24");
        if (if-eqz(String.equals(..))) goto L_11;
        4.equals("1");
        if (if-eqz(String.equals(..))) goto L_11;
      L_44:
      L_45:
        return 86400000L;
        return 0x2de41353000L;
        return 2592000000L;
        return 604800000L;
        return 3600000L;
    }

    public static boolean writeDuration(SharedPreferences p0, String p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.edit();
        GboardClipboardHistorySettings.sanitize(p1);
        SharedPreferences.edit(..).putString("clipboard_history_duration", GboardClipboardHistorySettings.sanitize(..));
        SharedPreferences$Editor.commit();
        return SharedPreferences$Editor.commit(..);
        return 0;
    }

}
