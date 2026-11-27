package com.akshaykadam.pixelboard.extension.writingtools;

public final class GboardAiWritingToolsSettings {
    public static final String BACKEND_GBOARD_SERVER = "GBOARD_SERVER";
    public static final String BACKEND_PRIVATE_INFERENCE_AICORE = "PRIVATE_INFERENCE_AICORE";
    public static final String BACKEND_PRIVATE_INFERENCE_ASTREA = "PRIVATE_INFERENCE_ASTREA";
    public static final boolean DEFAULT_ALL_KEYBOARDS = true;
    public static final String DEFAULT_BACKEND_TYPE = "GBOARD_SERVER";
    public static final boolean DEFAULT_ENABLED = true;
    public static final boolean DEFAULT_V2_ENABLED = false;
    public static final String PREF_FILE = "gboard_ai_writing_tools";
    public static final String PREF_KEY_ALL_KEYBOARDS = "pref_ai_writing_tools_all_keyboards_enabled";
    public static final String PREF_KEY_BACKEND_RESET_MIGRATED = "pref_backend_force_server_v2";
    public static final String PREF_KEY_BACKEND_TYPE = "pref_ai_writing_tools_backend_type";
    public static final String PREF_KEY_ENABLED = "pref_ai_writing_tools_enabled";
    public static final String PREF_KEY_V2_ENABLED = "pref_ai_writing_tools_v2_enabled";

    private GboardAiWritingToolsSettings() {
        new Object();
        return;
    }

    public static void ensureDefaults(Context p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        GboardAiWritingToolsSettings.preferences(p0);
        GboardAiWritingToolsSettings.ensureDefaults(GboardAiWritingToolsSettings.preferences(..));
        return;
    }

    public static void ensureDefaults(SharedPreferences p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        p0.contains("pref_ai_writing_tools_enabled");
        if (if-nez(SharedPreferences.contains(..))) goto L_16;
        p0.edit();
        SharedPreferences.edit(..).putBoolean("pref_ai_writing_tools_enabled", 1);
      L_16:
      L_17:
        p0.contains("pref_ai_writing_tools_all_keyboards_enabled");
        if (if-eqz(SharedPreferences.contains(..))) goto L_28;
        p0.getBoolean("pref_defaults_migrated_v3", 0);
        if (if-nez(SharedPreferences.getBoolean(..))) goto L_34;
      L_28:
        if (if-nez(0)) goto L_2e;
        p0.edit();
      L_2e:
        SharedPreferences.edit(..).putBoolean("pref_ai_writing_tools_all_keyboards_enabled", 1);
        SharedPreferences.edit(..).putBoolean("pref_defaults_migrated_v3", 1);
      L_34:
        p0.getString("pref_ai_writing_tools_backend_type", 0);
        "GBOARD_SERVER".equals(SharedPreferences.getString(..));
        if (if-eqz(String.equals(..))) goto L_4a;
        p0.getBoolean("pref_backend_force_server_v2", 0);
        if (if-nez(SharedPreferences.getBoolean(..))) goto L_56;
      L_4a:
        if (if-nez(SharedPreferences.edit(..))) goto L_50;
        p0.edit();
      L_50:
        SharedPreferences.edit(..).putString("pref_ai_writing_tools_backend_type", "GBOARD_SERVER");
        SharedPreferences.edit(..).putBoolean("pref_backend_force_server_v2", 1);
      L_56:
        p0.getBoolean("pref_v2_force_disabled_v1", 0);
        if (if-nez(SharedPreferences.getBoolean(..))) goto L_6d;
        if (if-nez(SharedPreferences.edit(..))) goto L_65;
        p0.edit();
      L_65:
        SharedPreferences.edit(..).putBoolean("pref_ai_writing_tools_v2_enabled", 0);
        SharedPreferences.edit(..).putBoolean("pref_v2_force_disabled_v1", 1);
      L_6d:
        if (if-eqz(SharedPreferences.edit(..))) goto L_72;
        SharedPreferences.edit(..).commit();
      L_72:
        return;
    }

    public static SharedPreferences preferences(Context p0) {
        if (if-nez(p0)) goto L_7;
      L_7:
        p0.getApplicationContext();
      L_b:
        if (if-eqz(Context.getApplicationContext(..))) goto L_e;
      L_e:
        if (if-nez(Context.getApplicationContext(..))) goto L_11;
        return 0;
      L_11:
        Context.getApplicationContext(..).getSystemService("user");
        if (if-eqz(Context.getSystemService(..))) goto L_2e;
        Context.getSystemService(..).isUserUnlocked();
        if (if-nez(UserManager.isUserUnlocked(..))) goto L_2e;
        Context.getApplicationContext(..).createDeviceProtectedStorageContext();
        if (if-eqz(Context.createDeviceProtectedStorageContext(..))) goto L_2e;
        Context.getSharedPreferences("gboard_ai_writing_tools", 0);
        return Context.getSharedPreferences(..);
      L_2e:
      L_30:
        Context.getSharedPreferences(..).getSharedPreferences("gboard_ai_writing_tools", 0);
        return Context.getSharedPreferences(..);
    }

    public static boolean readAllKeyboardsEnabled(SharedPreferences p0) {
        if (if-nez(p0)) goto L_4;
        return 1;
      L_4:
        p0.getBoolean("pref_ai_writing_tools_all_keyboards_enabled", 1);
        return SharedPreferences.getBoolean(..);
        return 1;
    }

    public static String readBackendType(SharedPreferences p0) {
        if (if-nez(p0)) goto L_5;
        return "GBOARD_SERVER";
      L_5:
        p0.getString("pref_ai_writing_tools_backend_type", "GBOARD_SERVER");
        GboardAiWritingToolsSettings.sanitizeBackendType(SharedPreferences.getString(..));
        return GboardAiWritingToolsSettings.sanitizeBackendType(..);
        return "GBOARD_SERVER";
    }

    public static boolean readEnabled(SharedPreferences p0) {
        if (if-nez(p0)) goto L_4;
        return 1;
      L_4:
        p0.getBoolean("pref_ai_writing_tools_enabled", 1);
        return SharedPreferences.getBoolean(..);
        return 1;
    }

    public static boolean readV2Enabled(SharedPreferences p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.getBoolean("pref_ai_writing_tools_v2_enabled", 0);
        return SharedPreferences.getBoolean(..);
        return 0;
    }

    public static String sanitizeBackendType(String p0) {
        "PRIVATE_INFERENCE_AICORE".equals(p0);
        if (if-nez(String.equals(..))) goto L_14;
        "PRIVATE_INFERENCE_ASTREA".equals(p0);
        if (if-eqz(String.equals(..))) goto L_11;
      L_11:
        return "GBOARD_SERVER";
      L_14:
        return "GBOARD_SERVER";
    }

    public static GboardAiWritingToolsSettings$Snapshot snapshot(Context p0) {
        GboardAiWritingToolsSettings.preferences(p0);
        GboardAiWritingToolsSettings.ensureDefaults(GboardAiWritingToolsSettings.preferences(..));
        GboardAiWritingToolsSettings.readEnabled(GboardAiWritingToolsSettings.preferences(..));
        GboardAiWritingToolsSettings.readAllKeyboardsEnabled(GboardAiWritingToolsSettings.preferences(..));
        GboardAiWritingToolsSettings.readBackendType(GboardAiWritingToolsSettings.preferences(..));
        GboardAiWritingToolsSettings.readV2Enabled(GboardAiWritingToolsSettings.preferences(..));
        new GboardAiWritingToolsSettings$Snapshot(GboardAiWritingToolsSettings.readEnabled(..), GboardAiWritingToolsSettings.readAllKeyboardsEnabled(..), GboardAiWritingToolsSettings.readBackendType(..), GboardAiWritingToolsSettings.readV2Enabled(..));
        return new GboardAiWritingToolsSettings$Snapshot(..);
    }

    public static boolean writeAllKeyboardsEnabled(SharedPreferences p0, boolean p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.edit();
        SharedPreferences.edit(..).putBoolean("pref_ai_writing_tools_all_keyboards_enabled", p1);
        SharedPreferences$Editor.commit();
        return SharedPreferences$Editor.commit(..);
        return 0;
    }

    public static boolean writeBackendType(SharedPreferences p0, String p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.edit();
        GboardAiWritingToolsSettings.sanitizeBackendType(p1);
        SharedPreferences.edit(..).putString("pref_ai_writing_tools_backend_type", GboardAiWritingToolsSettings.sanitizeBackendType(..));
        SharedPreferences$Editor.commit();
        return SharedPreferences$Editor.commit(..);
        return 0;
    }

    public static boolean writeEnabled(SharedPreferences p0, boolean p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.edit();
        SharedPreferences.edit(..).putBoolean("pref_ai_writing_tools_enabled", p1);
        SharedPreferences$Editor.commit();
        return SharedPreferences$Editor.commit(..);
        return 0;
    }

    public static boolean writeV2Enabled(SharedPreferences p0, boolean p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.edit();
        SharedPreferences.edit(..).putBoolean("pref_ai_writing_tools_v2_enabled", p1);
        SharedPreferences$Editor.commit();
        return SharedPreferences$Editor.commit(..);
        return 0;
    }

}
