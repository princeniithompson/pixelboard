package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardAdvancedVoiceSettings {
    public static final String BACKEND_ADVANCED = "advanced";
    public static final String BACKEND_RAMBLER = "rambler";
    public static final String DEFAULT_BACKEND = "advanced";
    public static final boolean DEFAULT_ENABLED = true;
    public static final String PREF_KEY_BACKEND = "pref_advanced_voice_backend";
    public static final String PREF_KEY_ENABLED = "pref_advanced_voice_typing_enabled";

    private GboardAdvancedVoiceSettings() {
        new Object();
        return;
    }

    public static void ensureDefaults(SharedPreferences p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        p0.edit();
        p0.contains("pref_advanced_voice_typing_enabled");
        if (if-eqz(SharedPreferences.contains(..))) goto L_1a;
        p0.getBoolean("pref_defaults_migrated_v3", 0);
        if (if-nez(SharedPreferences.getBoolean(..))) goto L_21;
      L_1a:
        SharedPreferences.edit(..).putBoolean("pref_advanced_voice_typing_enabled", 1);
        SharedPreferences.edit(..).putBoolean("pref_defaults_migrated_v3", 1);
      L_21:
        p0.contains("pref_advanced_voice_backend");
        if (if-nez(SharedPreferences.contains(..))) goto L_2f;
        SharedPreferences.edit(..).putString("pref_advanced_voice_backend", "advanced");
      L_2f:
      L_30:
        if (if-eqz(1)) goto L_3b;
        SharedPreferences.edit(..).commit();
        if (if-eqz(SharedPreferences$Editor.commit(..))) goto L_3b;
        GboardAdvancedVoice1803RuntimeSettings.invalidateCachedSnapshot();
      L_3b:
        return;
    }

    public static SharedPreferences preferences(Context p0) {
        GboardPatchesSettings.preferences(p0);
        return GboardPatchesSettings.preferences(..);
    }

    public static String readBackend(SharedPreferences p0) {
        if (if-nez(p0)) goto L_5;
        return "advanced";
      L_5:
        p0.getAll();
        SharedPreferences.getAll(..).get("pref_advanced_voice_backend");
        "rambler".equals(Map.get(..));
        if (if-eqz(String.equals(..))) goto L_18;
      L_18:
        return "rambler";
    }

    private static boolean readBooleanStrict(SharedPreferences p0, String p1, boolean p2) {
        if (if-nez(p0)) goto L_3;
        return p2;
      L_3:
        p0.getAll();
        SharedPreferences.getAll(..).get(p1);
        if (if-eqz(p1)) goto L_16;
        Map.get(..).booleanValue();
        return Boolean.booleanValue(..);
      L_16:
        if (if-eqz(p1)) goto L_30;
        "true".equalsIgnoreCase(Boolean.booleanValue(..));
        if (if-eqz(String.equalsIgnoreCase(..))) goto L_26;
        return 1;
      L_26:
        "false".equalsIgnoreCase(1);
        if (if-eqz(String.equalsIgnoreCase(..))) goto L_30;
        return 0;
      L_30:
        return p2;
    }

    public static boolean readEnabled(SharedPreferences p0) {
        GboardAdvancedVoiceSettings.readBooleanStrict(p0, "pref_advanced_voice_typing_enabled", 1);
        return GboardAdvancedVoiceSettings.readBooleanStrict(..);
    }

    public static boolean writeBackend(Context p0, String p1) {
        if (if-eqz(p0)) goto L_e;
        GboardAdvancedVoiceSettings.preferences(p0);
        GboardAdvancedVoiceSettings.writeBackend(GboardAdvancedVoiceSettings.preferences(..), p1);
        if (if-eqz(GboardAdvancedVoiceSettings.writeBackend(..))) goto L_e;
      L_e:
      L_f:
        return 0;
    }

    public static boolean writeBackend(SharedPreferences p0, String p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        "rambler".equals(p1);
        if (if-eqz(String.equals(..))) goto L_d;
      L_d:
      L_f:
        0.edit();
        SharedPreferences.edit(..).putString("pref_advanced_voice_backend", "advanced");
        SharedPreferences$Editor.commit();
        if (if-eqz(SharedPreferences$Editor.commit(..))) goto L_22;
        GboardAdvancedVoice1803RuntimeSettings.invalidateCachedSnapshot();
      L_22:
        return SharedPreferences$Editor.commit(..);
    }

    private static boolean writeBoolean(SharedPreferences p0, String p1, boolean p2) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        0.edit();
        SharedPreferences.edit(..).putBoolean(p1, p2);
        SharedPreferences$Editor.commit();
        if (if-eqz(SharedPreferences$Editor.commit(..))) goto L_15;
        GboardAdvancedVoice1803RuntimeSettings.invalidateCachedSnapshot();
      L_15:
        return SharedPreferences$Editor.commit(..);
    }

    public static boolean writeEnabled(Context p0, boolean p1) {
        if (if-eqz(p0)) goto L_e;
        GboardAdvancedVoiceSettings.preferences(p0);
        GboardAdvancedVoiceSettings.writeEnabled(GboardAdvancedVoiceSettings.preferences(..), p1);
        if (if-eqz(GboardAdvancedVoiceSettings.writeEnabled(..))) goto L_e;
      L_e:
      L_f:
        return 0;
    }

    public static boolean writeEnabled(SharedPreferences p0, boolean p1) {
        GboardAdvancedVoiceSettings.writeBoolean(p0, "pref_advanced_voice_typing_enabled", p1);
        return GboardAdvancedVoiceSettings.writeBoolean(..);
    }

}
