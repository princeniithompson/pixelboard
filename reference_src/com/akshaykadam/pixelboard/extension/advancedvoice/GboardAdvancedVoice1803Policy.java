package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardAdvancedVoice1803Policy {
    public static final String ENABLE_ADVANCED_FEATURES_FLAG = "enable_advanced_features_in_consolidated_sd_stack";
    public static final String ENABLE_DICTATION_SPLIT_INSTALL_FLAG = "enable_dictation_feature_split_install";
    public static final String ENABLE_NGA_FLAG = "enable_nga";
    public static final String ENABLE_SODA_LONGFORM_EXPERIMENT_FLAG = "enable_soda_longform_experiment";
    public static final String ENABLE_STICKY_MIC_BACKGROUND_FLAG = "enable_sticky_mic_background";
    public static final String HANDLE_FALLBACK_INSIDE_SD_STACK_FLAG = "handle_fallback_inside_sd_stack";
    public static final String IMMEDIATELY_END_DICTATION_ON_KEYBOARD_HIDDEN_FLAG = "immediately_end_dictation_on_keyboard_hidden";

    private GboardAdvancedVoice1803Policy() {
        new Object();
        return;
    }

    private static boolean isAdvancedVoiceFlag(String p0) {
        "enable_nga".equals(p0);
        if (if-nez(String.equals(..))) goto L_33;
        String.equals(p0);
        if (if-nez(String.equals(..))) goto L_33;
        String.equals(p0);
        if (if-nez(String.equals(..))) goto L_33;
        "handle_fallback_inside_sd_stack".equals(p0);
        if (if-nez(String.equals(..))) goto L_33;
        String.equals(p0);
        if (if-nez(String.equals(..))) goto L_33;
        "enable_soda_longform_experiment".equals(p0);
        if (if-eqz(String.equals(..))) goto L_31;
      L_31:
      L_33:
      L_34:
        return 1;
    }

    public static Object maybeEnableExactZhTwFormatter(Locale p0, boolean p1, Object p2) {
        return p2;
    }

    public static Object maybeForceFlag(String p0, Object p1) {
        GboardAdvancedVoice1803Policy.isAdvancedVoiceFlag(p0);
        if (if-eqz(GboardAdvancedVoice1803Policy.isAdvancedVoiceFlag(..))) goto L_16;
        if (if-eqz(GboardAdvancedVoice1803Policy.isAdvancedVoiceFlag(..))) goto L_16;
        Boolean.TRUE.equals(p1);
        if (if-eqz(Boolean.equals(..))) goto L_13;
      L_13:
        return Boolean.TRUE;
      L_16:
        return p1;
    }

    public static boolean shouldPromoteNativeReadiness(Object p0, boolean p1) {
        Boolean.FALSE.equals(p0);
        if (if-eqz(Boolean.equals(..))) goto L_c;
        if (if-eqz(p1)) goto L_c;
      L_c:
      L_d:
        return 0;
    }

}
