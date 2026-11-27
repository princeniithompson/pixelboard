package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettings {
    public static final String DEFAULT_SETTINGS_UI_LANGUAGE = "system";
    public static final String PREF_FILE = "gboard_patches_settings";
    public static final String PREF_KEY_SETTINGS_UI_LANGUAGE = "pref_settings_ui_language";

    private GboardPatchesSettings() {
        new Object();
        return;
    }

    public static void ensureDefaults(Context p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        GboardPatchesSettings.preferences(p0);
        GboardPatchesSettings.ensureDefaults(GboardPatchesSettings.preferences(..));
        return;
    }

    public static void ensureDefaults(SharedPreferences p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        p0.contains("pref_settings_ui_language");
        if (if-nez(SharedPreferences.contains(..))) goto L_18;
        p0.edit();
        SharedPreferences.edit(..).putString("pref_settings_ui_language", "system");
        SharedPreferences$Editor.apply();
      L_18:
        return;
    }

    public static SharedPreferences preferences(Context p0) {
        if (if-nez(p0)) goto L_6;
      L_6:
        p0.getApplicationContext();
      L_a:
        if (if-eqz(Context.getApplicationContext(..))) goto L_d;
      L_d:
        if (if-eqz(Context.getApplicationContext(..))) goto L_2a;
        Context.getApplicationContext(..).isDeviceProtectedStorage();
        if (if-nez(Context.isDeviceProtectedStorage(..))) goto L_22;
        Context.getApplicationContext(..).createDeviceProtectedStorageContext();
        if (if-eqz(Context.createDeviceProtectedStorageContext(..))) goto L_22;
        Context.moveSharedPreferencesFrom(Context.getApplicationContext(..), "gboard_patches_settings");
      L_21:
      L_22:
      L_24:
        Context.getSharedPreferences("gboard_patches_settings", 0);
        return Context.getSharedPreferences(..);
      L_2a:
        new IllegalStateException("Context required for Gboard patch settings.");
        throw new IllegalStateException(..);
    }

}
