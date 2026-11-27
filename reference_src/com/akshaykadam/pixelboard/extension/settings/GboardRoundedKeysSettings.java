package com.akshaykadam.pixelboard.extension.settings;

public final class GboardRoundedKeysSettings {
    public static final boolean DEFAULT_ENABLED = true;
    public static final String FLAG_BELKA_BACKGROUND = "belka_background";
    public static final String FLAG_BELKA_ROUNDED_KEYBOARD = "belka_rounded_keyboard";
    public static final String FLAG_BELKA_UI = "belka_ui";
    public static final String FLAG_ENABLE_ROUNDED_KEYS = "enable_rounded_keys";
    public static final String FLAG_ENABLE_ROUNDED_KEY_BY_DEFAULT = "enable_rounded_key_by_default";
    public static final String FLAG_MORE_PILL_KEYS = "more_pill_keys";
    static final String GBOARD_PREF_KEY_ENABLE_ROUNDED_KEYS = "enable_rounded_keys";
    public static final String PREF_KEY_ENABLED = "rounded_keys_enabled";
    private static final String TAG = "GboardPatches";
    private static Boolean cachedEnabled;

    private GboardRoundedKeysSettings() {
        new Object();
        return;
    }

    public static void applyToGboardPreferences(Context p0, boolean p1) {
        if (if-nez(p0)) goto L_5;
        return;
      L_5:
        p0.getPackageName();
        new StringBuilder();
        new StringBuilder(..).append(Context.getPackageName(..));
        StringBuilder.append(..).append("_preferences");
        StringBuilder.append(..).toString();
        p0.getSharedPreferences(StringBuilder.toString(..), 0);
        if (if-eqz(p1)) goto L_33;
        Context.getSharedPreferences(..).edit();
        SharedPreferences.edit(..).putBoolean("enable_rounded_keys", 1);
        SharedPreferences$Editor.apply();
      L_33:
        SharedPreferences.edit();
        SharedPreferences.edit(..).remove("enable_rounded_keys");
        SharedPreferences$Editor.remove(..).apply();
      L_3e:
        new StringBuilder();
        new StringBuilder(..).append("[rounded-keys] gboard-pref=");
        StringBuilder.append(..).append(p1);
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..));
        Log.w("GboardPatches", "[rounded-keys] failed to apply to Gboard preferences", StringBuilder.toString(..));
      L_5b:
        return;
    }

    public static void ensureDefaults(Context p0, SharedPreferences p1) {
        if (if-nez(p1)) goto L_3;
        return;
      L_3:
        p1.contains("rounded_keys_enabled");
        if (if-eqz(SharedPreferences.contains(..))) goto L_14;
        p1.getBoolean("pref_defaults_migrated_v4", 0);
        if (if-nez(SharedPreferences.getBoolean(..))) goto L_29;
      L_14:
        p1.edit();
        SharedPreferences.edit(..).putBoolean("rounded_keys_enabled", 1);
        SharedPreferences$Editor.putBoolean("pref_defaults_migrated_v4", 1);
        SharedPreferences$Editor.apply();
        if (if-eqz(p0)) goto L_29;
        GboardRoundedKeysSettings.applyToGboardPreferences(p0, 1);
      L_29:
        return;
    }

    public static void invalidateCache() {
        cachedEnabled = 0;
        return;
    }

    public static boolean isEnabled(Context p0) {
        if (if-eqz(GboardRoundedKeysSettings.cachedEnabled)) goto L_9;
        Boolean.booleanValue();
        return Boolean.booleanValue(..);
      L_9:
        if (if-nez(Boolean.booleanValue(..))) goto L_d;
        return 1;
      L_d:
        GboardRoundedKeysSettings.preferences(Boolean.booleanValue(..));
        GboardRoundedKeysSettings.readEnabled(GboardRoundedKeysSettings.preferences(..));
        Boolean.valueOf(GboardRoundedKeysSettings.readEnabled(..));
        cachedEnabled = Boolean.valueOf(..);
        return GboardRoundedKeysSettings.readEnabled(..);
        return 1;
    }

    public static boolean isRoundedKeyPhenotypeFlag(String p0) {
        "belka_rounded_keyboard".equals(p0);
        if (if-nez(String.equals(..))) goto L_33;
        "belka_ui".equals(p0);
        if (if-nez(String.equals(..))) goto L_33;
        "belka_background".equals(p0);
        if (if-nez(String.equals(..))) goto L_33;
        "more_pill_keys".equals(p0);
        if (if-nez(String.equals(..))) goto L_33;
        "enable_rounded_key_by_default".equals(p0);
        if (if-nez(String.equals(..))) goto L_33;
        "enable_rounded_keys".equals(p0);
        if (if-eqz(String.equals(..))) goto L_31;
      L_31:
      L_33:
      L_34:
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
        p0.getBoolean("rounded_keys_enabled", 1);
        return SharedPreferences.getBoolean(..);
    }

    public static boolean writeEnabled(SharedPreferences p0, boolean p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        GboardRoundedKeysSettings.invalidateCache();
        0.edit();
        SharedPreferences.edit(..).putBoolean("rounded_keys_enabled", p1);
        SharedPreferences$Editor.commit();
        return SharedPreferences$Editor.commit(..);
    }

}
