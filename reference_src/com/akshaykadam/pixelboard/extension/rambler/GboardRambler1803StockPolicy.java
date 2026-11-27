package com.akshaykadam.pixelboard.extension.rambler;

public final class GboardRambler1803StockPolicy {
    public static final String AD_ACTIVATION_TYPE_FLAG = "ad_activation_type";
    public static final String AGENTIC_DICTATION_DEACTIVATION_DELAY_MS_FLAG = "agentic_dictation_deactivation_delay_ms";
    public static final String AGENTIC_DICTATION_DISABLE_PRE_SESSION_QUOTA_CHECK_FLAG = "agentic_dictation_disable_pre_session_quota_check";
    public static final String AGENTIC_DICTATION_ENABLE_PROACTIVE_PARALLEL_ASR_FLAG = "agentic_dictation_enable_proactive_parallel_asr";
    public static final String AGENTIC_DICTATION_ENABLE_SEAMLESS_FALLBACK_FLAG = "agentic_dictation_enable_seamless_fallback";
    public static final String AGENTIC_DICTATION_NEW_GI_MOTION_FLAG = "agentic_dictation_new_gi_motion";
    public static final String AGENTIC_DICTATION_SPOT_LIGHT2_FLAG = "agentic_dictation_spot_light2";
    private static final Set AGENTIC_FEATURE_FLAGS = null;
    public static final String CONFIG_AGENTIC_DICTATION_FLAG = "config_agentic_dictation";
    public static final String ENABLE_AGENTIC_DICTATION_FLAG = "enable_agentic_dictation";
    public static final String ENABLE_HIDE_RAMBLER_AL_IDLING_STATE_FLAG = "enable_hide_rambler_al_idling_state";
    public static final String ENABLE_JETSON_IN_TOOLBAR_FLAG = "enable_jetson_in_toolbar";
    public static final String ENABLE_JETSON_S3_QUOTA_EXPERIMENT_OVERRIDE_FLAG = "enable_jetson_s3_quota_experiment_override";
    public static final String ENABLE_PCM_AUDIO_CACHING_FOR_OFFLINE_FALLBACK_FLAG = "enable_pcm_audio_caching_for_offline_fallback";
    public static final String ENABLE_RAMBLER_AL_SHOW_HIDE_NEW_ANIMATION_FLAG = "enable_rambler_al_show_hide_new_animation";
    public static final String ENABLE_RAMBLER_AL_TELEPORTING_ANIMATION_FLAG = "enable_rambler_al_teleporting_animation";
    public static final String ENABLE_RAMBLER_AL_TOOLBAR_FLAG = "enable_rambler_al_toolbar";
    public static final String ENABLE_RAMBLER_AL_TOOLBAR_OVERFLOW_MENU_FLAG = "enable_rambler_al_toolbar_overflow_menu";
    public static final String ENABLE_RAMBLER_TOOLBAR_AT_CURSOR_POSITION_FLAG = "enable_rambler_toolbar_at_cursor_position";
    public static final String FILTER_RAMBLER_CONTRIBUTED_INPUT_VIEW_SESSION_FLAG = "filter_rambler_contributed_input_view_session";
    public static final String JETSON_ENABLE_CURSOR_AWARENESS_FLAG = "jetson_enable_cursor_awareness";
    public static final String RAMBLER_MOTION_WITH_GRADIENT_COLOR_FLAG = "rambler_motion_with_gradient_color";
    public static final String SHOW_RAMBLER_DICT_SETTINGS_FLAG = "show_rambler_dict_settings";

    static <clinit>() {
        Arrays.asList(v1);
        new HashSet(Arrays.asList(..));
        Collections.unmodifiableSet(new HashSet(..));
        AGENTIC_FEATURE_FLAGS = Collections.unmodifiableSet(..);
        return;
    }

    private GboardRambler1803StockPolicy() {
        new Object();
        return;
    }

    public static boolean isTargetFlagName(String p0) {
        "show_rambler_dict_settings".equals(p0);
        if (if-nez(String.equals(..))) goto L_3b;
        Set.contains(p0);
        if (if-nez(Set.contains(..))) goto L_3b;
        "enable_rambler_al_toolbar".equals(p0);
        if (if-nez(String.equals(..))) goto L_3b;
        "ad_activation_type".equals(p0);
        if (if-nez(String.equals(..))) goto L_3b;
        String.equals(p0);
        if (if-nez(String.equals(..))) goto L_3b;
        String.equals(p0);
        if (if-nez(String.equals(..))) goto L_3b;
        String.equals(p0);
        if (if-eqz(String.equals(..))) goto L_39;
      L_39:
      L_3b:
      L_3c:
        return 1;
    }

    public static Object maybeForceStockRouteValue(String p0, Object p1) {
        GboardRamblerRotationGrace.ensureListening();
        "show_rambler_dict_settings".equals(p0);
        if (if-eqz(String.equals(..))) goto L_12;
        if (if-eqz(p0)) goto L_11;
      L_11:
        return Boolean.TRUE;
      L_12:
        "ad_activation_type".equals(p0);
        if (if-eqz(String.equals(..))) goto L_25;
        if (if-eqz(p0)) goto L_24;
        Long.valueOf(2L, Boolean.TRUE);
      L_24:
        return Long.valueOf(..);
      L_25:
        String.equals(2L);
        if (if-nez(String.equals(..))) goto L_82;
        String.equals(2L);
        if (if-eqz(String.equals(..))) goto L_36;
      L_36:
        String.equals(2L);
        if (if-eqz(String.equals(..))) goto L_53;
        if (if-eqz(2L)) goto L_51;
        GboardRambler1803OfficialSelectionRuntime.shouldEnableAgenticDictation();
        if (if-eqz(GboardRambler1803OfficialSelectionRuntime.shouldEnableAgenticDictation(..))) goto L_51;
        GboardRamblerRotationGrace.deactivationDelayMs();
        Long.valueOf(GboardRamblerRotationGrace.deactivationDelayMs(..), Long.valueOf(..));
      L_51:
      L_52:
        return Long.valueOf(..);
      L_53:
        "enable_rambler_al_toolbar".equals(GboardRamblerRotationGrace.deactivationDelayMs(..));
        if (if-eqz(String.equals(..))) goto L_6a;
        if (if-eqz(GboardRamblerRotationGrace.deactivationDelayMs(..))) goto L_68;
        GboardRambler1803OfficialSelectionRuntime.shouldEnableAgenticDictation();
        if (if-eqz(GboardRambler1803OfficialSelectionRuntime.shouldEnableAgenticDictation(..))) goto L_68;
      L_68:
      L_69:
        return Boolean.FALSE;
      L_6a:
        Set.contains(GboardRambler1803OfficialSelectionRuntime.shouldEnableAgenticDictation(..));
        if (if-eqz(Set.contains(..))) goto L_81;
        if (if-eqz(Set.contains(..))) goto L_7f;
        GboardRambler1803OfficialSelectionRuntime.shouldEnableAgenticDictation();
        if (if-eqz(GboardRambler1803OfficialSelectionRuntime.shouldEnableAgenticDictation(..))) goto L_7f;
      L_7f:
      L_80:
        return Boolean.TRUE;
      L_81:
        return Boolean.TRUE;
      L_82:
        if (if-eqz(GboardRambler1803OfficialSelectionRuntime.shouldEnableAgenticDictation(..))) goto L_88;
      L_88:
        return Boolean.FALSE;
    }

}
