package com.akshaykadam.pixelboard.extension.settings;

public final class GboardSettingsLocaleManager {
    public static final String LANGUAGE_ENGLISH = "en";
    public static final String LANGUAGE_SYSTEM = "system";

    private GboardSettingsLocaleManager() {
        new Object();
        return;
    }

    private static Locale extractDeviceLocale(Context p0) {
        if (if-eqz(p0)) goto L_3d;
        p0.getResources();
        if (if-nez(Context.getResources(..))) goto L_9;
      L_9:
        p0.getResources();
        Context.getResources(..).getConfiguration();
        if (if-nez(Resources.getConfiguration(..))) goto L_18;
        Locale.getDefault();
        return Locale.getDefault(..);
      L_18:
        Locale.getDefault(..).getLocales();
        if (if-eqz(Configuration.getLocales(..))) goto L_33;
        Locale.getDefault(..).getLocales();
        Configuration.getLocales(..).isEmpty();
        if (if-nez(LocaleList.isEmpty(..))) goto L_33;
        Locale.getDefault(..).getLocales();
        Configuration.getLocales(..).get(0);
        return LocaleList.get(..);
      L_33:
        if (if-eqz(locale)) goto L_38;
      L_38:
        Locale.getDefault();
      L_3c:
        return Locale.getDefault(..);
      L_3d:
        Locale.getDefault();
        return Locale.getDefault(..);
    }

    private static String normalizePreferenceValue(String p0) {
        "en".equals(p0);
        if (if-eqz(String.equals(..))) goto L_9;
        return "en";
      L_9:
        return "system";
    }

    public static String readLanguagePreference(SharedPreferences p0) {
        if (if-nez(p0)) goto L_5;
        return "system";
      L_5:
        p0.getString("pref_settings_ui_language", "system");
        GboardSettingsLocaleManager.normalizePreferenceValue(SharedPreferences.getString(..));
        return GboardSettingsLocaleManager.normalizePreferenceValue(..);
    }

    public static String resolveEffectiveLanguageTag(String p0, Locale p1) {
        GboardSettingsLocaleManager.normalizePreferenceValue(p0);
        "en".equals(GboardSettingsLocaleManager.normalizePreferenceValue(..));
        if (if-eqz(String.equals(..))) goto L_d;
        return GboardSettingsLocaleManager.normalizePreferenceValue(..);
      L_d:
        if (if-eqz(p1)) goto L_2d;
        p1.getLanguage();
        if (if-eqz(Locale.getLanguage(..))) goto L_2d;
        Locale.getLanguage(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_2d;
        "id".equalsIgnoreCase(Locale.getLanguage(..));
        if (if-eqz(String.equalsIgnoreCase(..))) goto L_26;
        return "in";
      L_26:
        "in".toLowerCase(Locale.US);
        return String.toLowerCase(..);
      L_2d:
        return "en";
    }

    private static Locale toLocale(String p0) {
        if (if-eqz(p0)) goto L_17;
        p0.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_17;
        "en".equals(p0);
        if (if-eqz(String.equals(..))) goto L_11;
      L_11:
        new Locale(p0);
        return new Locale(..);
      L_17:
        return Locale.ENGLISH;
    }

    public static Context wrapContext(Context p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        GboardPatchesSettings.preferences(0);
        GboardSettingsLocaleManager.readLanguagePreference(GboardPatchesSettings.preferences(..));
        GboardSettingsLocaleManager.extractDeviceLocale(0);
        GboardSettingsLocaleManager.resolveEffectiveLanguageTag(GboardSettingsLocaleManager.readLanguagePreference(..), GboardSettingsLocaleManager.extractDeviceLocale(..));
        GboardSettingsLocaleManager.toLocale(GboardSettingsLocaleManager.resolveEffectiveLanguageTag(..));
        0.getResources();
        Context.getResources(..).getConfiguration();
        new Configuration(Resources.getConfiguration(..));
        new Configuration(..).setLocale(GboardSettingsLocaleManager.toLocale(..));
        new LocaleList(1);
        new Configuration(..).setLocales(new LocaleList(..));
        0.createConfigurationContext(new Configuration(..));
        return Context.createConfigurationContext(..);
        return Context.createConfigurationContext(..);
    }

    public static void writeLanguagePreference(Context p0, String p1) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        GboardPatchesSettings.preferences(p0);
        SharedPreferences.edit();
        GboardSettingsLocaleManager.normalizePreferenceValue(p1);
        SharedPreferences.edit(..).putString("pref_settings_ui_language", GboardSettingsLocaleManager.normalizePreferenceValue(..));
        SharedPreferences$Editor.apply();
        return;
    }

}
