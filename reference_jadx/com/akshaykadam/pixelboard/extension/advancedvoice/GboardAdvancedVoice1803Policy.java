package com.akshaykadam.pixelboard.extension.advancedvoice;

import java.util.Locale;

/* loaded from: classes.dex */
public final class GboardAdvancedVoice1803Policy {
    public static final String ENABLE_ADVANCED_FEATURES_FLAG = "enable_advanced_features_in_consolidated_sd_stack";
    public static final String ENABLE_DICTATION_SPLIT_INSTALL_FLAG = "enable_dictation_feature_split_install";
    public static final String ENABLE_NGA_FLAG = "enable_nga";
    public static final String ENABLE_SODA_LONGFORM_EXPERIMENT_FLAG = "enable_soda_longform_experiment";
    public static final String ENABLE_STICKY_MIC_BACKGROUND_FLAG = "enable_sticky_mic_background";
    public static final String HANDLE_FALLBACK_INSIDE_SD_STACK_FLAG = "handle_fallback_inside_sd_stack";
    public static final String IMMEDIATELY_END_DICTATION_ON_KEYBOARD_HIDDEN_FLAG = "immediately_end_dictation_on_keyboard_hidden";

    private GboardAdvancedVoice1803Policy() {
    }

    public static Object maybeForceFlag(String str, Object obj) {
        if (!isAdvancedVoiceFlag(str) || !(obj instanceof Boolean) || Boolean.TRUE.equals(obj)) {
            return obj;
        }
        return Boolean.TRUE;
    }

    public static boolean shouldPromoteNativeReadiness(Object obj, boolean z) {
        return Boolean.FALSE.equals(obj) && z;
    }

    public static Object maybeEnableExactZhTwFormatter(Locale locale, boolean z, Object obj) {
        return obj;
    }

    private static boolean isAdvancedVoiceFlag(String str) {
        return "enable_nga".equals(str) || "enable_advanced_features_in_consolidated_sd_stack".equals(str) || "enable_dictation_feature_split_install".equals(str) || "handle_fallback_inside_sd_stack".equals(str) || "immediately_end_dictation_on_keyboard_hidden".equals(str) || "enable_soda_longform_experiment".equals(str);
    }
}
