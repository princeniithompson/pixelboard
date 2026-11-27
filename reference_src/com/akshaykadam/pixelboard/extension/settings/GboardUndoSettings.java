package com.akshaykadam.pixelboard.extension.settings;

public final class GboardUndoSettings {
    public static final boolean DEFAULT_ENABLED = true;
    public static final String FLAG_NGA_ENABLE_UNDO_DELETE = "nga_enable_undo_delete";
    public static final String FLAG_UNDO_ENABLE_CHUNK_FUSION = "undo_enable_chunk_fusion";
    public static final String FLAG_UNDO_MAX_CHUNK = "undo_max_chunk";
    public static final String FLAG_UNDO_PROACTIVE_AUTO_CORRECTION_COOPERATIVE = "undo_proactive_auto_correction_cooperative";
    public static final String FLAG_UNDO_PROACTIVE_POST_CORRECTION = "undo_proactive_post_correction";
    public static final String FLAG_UNDO_PROMOTION_BANNER_THRESHOLD = "undo_promotion_banner_threshold";
    public static final String FLAG_UNDO_STOP_DEFERRED_RANGE_NOTIFICATION = "undo_stop_deferred_range_notification";
    public static final String FLAG_UNDO_STOP_PK_HANDLING = "undo_stop_pk_handling";
    public static final String FLAG_UNDO_SUPPRESS_APP_PATTERN = "undo_suppress_app_pattern";
    public static final String FLAG_UNDO_TRUNCATE_SUFFIX_LEN = "undo_truncate_suffix_len";
    public static final String PREF_KEY_ENABLED = "undo_button_enabled";
    private static Boolean cachedEnabled;

    private GboardUndoSettings() {
        new Object();
        return;
    }

    public static Object computeOverrideValue(String p0, Object p1, boolean p2) {
        if (if-nez(p0)) goto L_3;
        return p1;
      L_3:
        if (if-eqz(p2)) goto L_8b;
        "undo_proactive_post_correction".equals(p0);
        if (if-nez(String.equals(..))) goto L_25;
        String.equals(p0);
        if (if-nez(String.equals(..))) goto L_25;
        "undo_enable_chunk_fusion".equals(p0);
        if (if-nez(String.equals(..))) goto L_25;
        "nga_enable_undo_delete".equals(p0);
        if (if-eqz(String.equals(..))) goto L_2c;
      L_25:
        if (if-eqz(String.equals(..))) goto L_2c;
        return Boolean.TRUE;
      L_2c:
        String.equals(Boolean.TRUE);
        if (if-nez(String.equals(..))) goto L_3c;
        "undo_stop_pk_handling".equals(Boolean.TRUE);
        if (if-eqz(String.equals(..))) goto L_43;
      L_3c:
        if (if-eqz(String.equals(..))) goto L_43;
        return Boolean.FALSE;
      L_43:
        "undo_promotion_banner_threshold".equals(Boolean.FALSE);
        if (if-eqz(String.equals(..))) goto L_56;
        if (if-eqz(String.equals(..))) goto L_56;
        Long.valueOf(1L, p1);
        return Long.valueOf(..);
      L_56:
        "undo_max_chunk".equals(Long.valueOf(..));
        if (if-eqz(String.equals(..))) goto L_69;
        if (if-eqz(String.equals(..))) goto L_69;
        Long.valueOf(100L, p1);
        return Long.valueOf(..);
      L_69:
        "undo_truncate_suffix_len".equals(Long.valueOf(..));
        if (if-eqz(String.equals(..))) goto L_7c;
        if (if-eqz(String.equals(..))) goto L_7c;
        Long.valueOf(64L, p1);
        return Long.valueOf(..);
      L_7c:
        "undo_suppress_app_pattern".equals(Long.valueOf(..));
        if (if-eqz(String.equals(..))) goto L_a4;
        if (if-eqz(String.equals(..))) goto L_a4;
        return "";
      L_8b:
        "undo_proactive_post_correction".equals("");
        if (if-nez(String.equals(..))) goto L_9d;
        String.equals("");
        if (if-nez(String.equals(..))) goto L_9d;
        "nga_enable_undo_delete".equals("");
        if (if-eqz(String.equals(..))) goto L_a4;
      L_9d:
        if (if-eqz(String.equals(..))) goto L_a4;
        return Boolean.FALSE;
      L_a4:
        return p1;
    }

    public static void ensureDefaults(Context p0, SharedPreferences p1) {
        if (if-nez(p1)) goto L_3;
        return;
      L_3:
        p1.contains("undo_button_enabled");
        if (if-nez(SharedPreferences.contains(..))) goto L_17;
        p1.edit();
        SharedPreferences.edit(..).putBoolean("undo_button_enabled", 1);
        SharedPreferences$Editor.apply();
      L_17:
        return;
    }

    public static void invalidateCache() {
        cachedEnabled = 0;
        return;
    }

    public static boolean isEnabled(Context p0) {
        if (if-eqz(GboardUndoSettings.cachedEnabled)) goto L_9;
        GboardUndoSettings.cachedEnabled.booleanValue();
        return Boolean.booleanValue(..);
      L_9:
        if (if-nez(Boolean.booleanValue(..))) goto L_d;
        return 1;
      L_d:
        GboardUndoSettings.preferences(Boolean.booleanValue(..));
        GboardUndoSettings.readEnabled(GboardUndoSettings.preferences(..));
        Boolean.valueOf(GboardUndoSettings.readEnabled(..));
        cachedEnabled = Boolean.valueOf(..);
        return GboardUndoSettings.readEnabled(..);
        return 1;
    }

    public static boolean isUndoPhenotypeFlag(String p0) {
        "undo_proactive_post_correction".equals(p0);
        if (if-nez(String.equals(..))) goto L_53;
        String.equals(p0);
        if (if-nez(String.equals(..))) goto L_53;
        "undo_enable_chunk_fusion".equals(p0);
        if (if-nez(String.equals(..))) goto L_53;
        String.equals(p0);
        if (if-nez(String.equals(..))) goto L_53;
        "undo_stop_pk_handling".equals(p0);
        if (if-nez(String.equals(..))) goto L_53;
        "nga_enable_undo_delete".equals(p0);
        if (if-nez(String.equals(..))) goto L_53;
        "undo_promotion_banner_threshold".equals(p0);
        if (if-nez(String.equals(..))) goto L_53;
        "undo_max_chunk".equals(p0);
        if (if-nez(String.equals(..))) goto L_53;
        "undo_truncate_suffix_len".equals(p0);
        if (if-nez(String.equals(..))) goto L_53;
        "undo_suppress_app_pattern".equals(p0);
        if (if-eqz(String.equals(..))) goto L_51;
      L_51:
      L_53:
      L_54:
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
        p0.getBoolean("undo_button_enabled", 1);
        return SharedPreferences.getBoolean(..);
    }

    public static boolean writeEnabled(SharedPreferences p0, boolean p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        GboardUndoSettings.invalidateCache();
        0.edit();
        SharedPreferences.edit(..).putBoolean("undo_button_enabled", p1);
        SharedPreferences$Editor.commit();
        return SharedPreferences$Editor.commit(..);
    }

}
