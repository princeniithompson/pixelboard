package com.akshaykadam.pixelboard.extension.writingtools;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class GboardAiWritingToolsVoiceCommandPolicy {
    public static final String DEFAULT_REGEX_VERSION = "v3";
    public static final String MODELESS_SMART_EDIT_FLAG = "enable_nga_lab_modeless_smartedit";
    public static final String MODELESS_SMART_EDIT_REGEX_VERSION_FLAG = "nga_lab_modeless_smartedit_regex_version";
    private static final List<String> REQUIRED_LANGUAGES = Collections.unmodifiableList(Arrays.asList("de", "es", "fr", "it", "ja"));
    public static final String SMART_DICTATION_CLIENT_TYPE = "CLIENT_TYPE_SMART_DICTATION";
    public static final String UNKNOWN_CLIENT_TYPE = "CLIENT_TYPE_UNKNOWN";
    public static final String VOICE_COMMAND_LANGUAGES_FLAG = "writing_tools_voice_commands_i18n_languages";

    private GboardAiWritingToolsVoiceCommandPolicy() {
    }

    public static List<String> mergeRequiredLanguages(List<String> list) {
        if (list == null || list.containsAll(REQUIRED_LANGUAGES)) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        for (String str : REQUIRED_LANGUAGES) {
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static boolean shouldPromoteUnknownClientType(boolean z, boolean z2, String str) {
        return z && !z2 && UNKNOWN_CLIENT_TYPE.equals(str);
    }

    public static boolean isSmartDictationClientType(String str) {
        return SMART_DICTATION_CLIENT_TYPE.equals(str);
    }

    public static boolean shouldRetryGenAiManager(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return z && z2 && z3 && z4 && !z5;
    }

    public static boolean shouldPromoteModulePredicate(boolean z, String str, boolean z2) {
        return z && !z2 && MODELESS_SMART_EDIT_FLAG.equals(str);
    }

    public static boolean shouldPromoteCommandAmbiguityCapability(boolean z, boolean z2) {
        return z && !z2;
    }

    public static Object maybeOverrideClassifierModelessFlag(boolean z, Object obj) {
        if (!z || !Boolean.FALSE.equals(obj)) {
            return obj;
        }
        return Boolean.TRUE;
    }

    public static Object maybeOverrideRegexVersion(boolean z, Object obj) {
        if (!z || !(obj instanceof String) || !((String) obj).isEmpty()) {
            return obj;
        }
        return DEFAULT_REGEX_VERSION;
    }
}
