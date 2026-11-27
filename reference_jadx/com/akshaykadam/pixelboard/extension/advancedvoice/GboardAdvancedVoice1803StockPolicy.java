package com.akshaykadam.pixelboard.extension.advancedvoice;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class GboardAdvancedVoice1803StockPolicy {
    public static final String ENABLE_ADVANCED_FEATURES_FLAG = "enable_advanced_features_in_consolidated_sd_stack";
    public static final String ENABLE_DICTATION_SPLIT_INSTALL_FLAG = "enable_dictation_feature_split_install";
    public static final String ENABLE_NGA_FLAG = "enable_nga";
    public static final String ENABLE_SODA_LONGFORM_EXPERIMENT_FLAG = "enable_soda_longform_experiment";
    public static final String ENABLE_STICKY_MIC_BACKGROUND_FLAG = "enable_sticky_mic_background";
    public static final String HANDLE_FALLBACK_INSIDE_SD_STACK_FLAG = "handle_fallback_inside_sd_stack";
    public static final String IMMEDIATELY_END_DICTATION_ON_KEYBOARD_HIDDEN_FLAG = "immediately_end_dictation_on_keyboard_hidden";
    private static final Set<String> STOCK_FLAGS = Collections.unmodifiableSet(new HashSet(Arrays.asList("enable_nga", "enable_advanced_features_in_consolidated_sd_stack", "enable_dictation_feature_split_install", "handle_fallback_inside_sd_stack", "immediately_end_dictation_on_keyboard_hidden", "enable_soda_longform_experiment")));

    private GboardAdvancedVoice1803StockPolicy() {
    }

    public static Object maybeForceStockFlag(String str, Object obj) {
        if (!STOCK_FLAGS.contains(str) || !(obj instanceof Boolean)) {
            return obj;
        }
        return Boolean.TRUE;
    }

    public static boolean isTargetFlagName(String str) {
        return STOCK_FLAGS.contains(str);
    }
}
