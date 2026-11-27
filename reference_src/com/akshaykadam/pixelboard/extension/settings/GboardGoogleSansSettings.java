package com.akshaykadam.pixelboard.extension.settings;

public final class GboardGoogleSansSettings {
    public static final boolean DEFAULT_ENABLED = true;
    public static final String FLAG_GM3_EXPRESSIVE = "gm3_expressive";
    public static final String FLAG_GOOGLE_SANS_FLEX = "google_sans_flex";
    public static final String FLAG_PLATFORM_GOOGLE_SANS_FLEX = "platform_google_sans_flex";
    public static final String PREF_KEY_ENABLED = "google_sans_enabled";
    private static Boolean cachedEnabled;

    private GboardGoogleSansSettings() {
        new Object();
        return;
    }

    public static Object computeOverrideValue(String p0, Object p1, boolean p2) {
        GboardGoogleSansSettings.isGoogleSansPhenotypeFlag(p0);
        if (if-eqz(GboardGoogleSansSettings.isGoogleSansPhenotypeFlag(..))) goto L_f;
        if (if-eqz(GboardGoogleSansSettings.isGoogleSansPhenotypeFlag(..))) goto L_f;
        Boolean.valueOf(p2);
        return Boolean.valueOf(..);
      L_f:
        return p1;
    }

    public static void ensureDefaults(Context p0, SharedPreferences p1) {
        if (if-nez(p1)) goto L_3;
        return;
      L_3:
        p1.contains("google_sans_enabled");
        if (if-nez(SharedPreferences.contains(..))) goto L_17;
        p1.edit();
        SharedPreferences.edit(..).putBoolean("google_sans_enabled", 1);
        SharedPreferences$Editor.apply();
      L_17:
        return;
    }

    public static void invalidateCache() {
        cachedEnabled = 0;
        return;
    }

    public static boolean isEnabled(Context p0) {
        if (if-eqz(GboardGoogleSansSettings.cachedEnabled)) goto L_9;
        Boolean.booleanValue();
        return Boolean.booleanValue(..);
      L_9:
        if (if-nez(Boolean.booleanValue(..))) goto L_d;
        return 1;
      L_d:
        GboardGoogleSansSettings.preferences(Boolean.booleanValue(..));
        GboardGoogleSansSettings.readEnabled(GboardGoogleSansSettings.preferences(..));
        Boolean.valueOf(GboardGoogleSansSettings.readEnabled(..));
        cachedEnabled = Boolean.valueOf(..);
        return GboardGoogleSansSettings.readEnabled(..);
        return 1;
    }

    public static boolean isGoogleSansPhenotypeFlag(String p0) {
        "google_sans_flex".equals(p0);
        if (if-nez(String.equals(..))) goto L_1b;
        "platform_google_sans_flex".equals(p0);
        if (if-nez(String.equals(..))) goto L_1b;
        "gm3_expressive".equals(p0);
        if (if-eqz(String.equals(..))) goto L_19;
      L_19:
      L_1b:
      L_1c:
        return 1;
    }

    public static SharedPreferences preferences(Context p0) {
        GboardPatchesSettings.preferences(p0);
        return GboardPatchesSettings.preferences(..);
    }

    public static boolean readEnabled(SharedPreferences p0) {
        if (if-nez(p0)) goto L_4;
        return 1;
      L_4:
        p0.getBoolean("google_sans_enabled", 1);
        return SharedPreferences.getBoolean(..);
    }

    public static boolean writeEnabled(SharedPreferences p0, boolean p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        GboardGoogleSansSettings.invalidateCache();
        0.edit();
        SharedPreferences.edit(..).putBoolean("google_sans_enabled", p1);
        SharedPreferences$Editor.commit();
        return SharedPreferences$Editor.commit(..);
    }

}
