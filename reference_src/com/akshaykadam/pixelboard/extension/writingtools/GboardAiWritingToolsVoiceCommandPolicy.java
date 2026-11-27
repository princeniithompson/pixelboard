package com.akshaykadam.pixelboard.extension.writingtools;

public final class GboardAiWritingToolsVoiceCommandPolicy {
    public static final String DEFAULT_REGEX_VERSION = "v3";
    public static final String MODELESS_SMART_EDIT_FLAG = "enable_nga_lab_modeless_smartedit";
    public static final String MODELESS_SMART_EDIT_REGEX_VERSION_FLAG = "nga_lab_modeless_smartedit_regex_version";
    private static final List REQUIRED_LANGUAGES = null;
    public static final String SMART_DICTATION_CLIENT_TYPE = "CLIENT_TYPE_SMART_DICTATION";
    public static final String UNKNOWN_CLIENT_TYPE = "CLIENT_TYPE_UNKNOWN";
    public static final String VOICE_COMMAND_LANGUAGES_FLAG = "writing_tools_voice_commands_i18n_languages";

    static <clinit>() {
        Arrays.asList(v0);
        Collections.unmodifiableList(Arrays.asList(..));
        REQUIRED_LANGUAGES = Collections.unmodifiableList(..);
        return;
    }

    private GboardAiWritingToolsVoiceCommandPolicy() {
        new Object();
        return;
    }

    public static boolean isSmartDictationClientType(String p0) {
        "CLIENT_TYPE_SMART_DICTATION".equals(p0);
        return String.equals(..);
    }

    public static Object maybeOverrideClassifierModelessFlag(boolean p0, Object p1) {
        if (if-eqz(p0)) goto L_d;
        Boolean.FALSE.equals(p1);
        if (if-eqz(Boolean.equals(..))) goto L_d;
      L_d:
      L_e:
        return Boolean.TRUE;
    }

    public static Object maybeOverrideRegexVersion(boolean p0, Object p1) {
        if (if-eqz(p0)) goto L_12;
        if (if-eqz(p0)) goto L_12;
        p1.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_12;
      L_12:
      L_13:
        return "v3";
    }

    public static List mergeRequiredLanguages(List p0) {
        if (if-eqz(p0)) goto L_2d;
        p0.containsAll(GboardAiWritingToolsVoiceCommandPolicy.REQUIRED_LANGUAGES);
        if (if-eqz(List.containsAll(..))) goto L_b;
      L_b:
        new ArrayList(p0);
        List.iterator();
      L_16:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2c;
        List.iterator(..).next();
        new ArrayList(..).contains(Iterator.next(..));
        if (if-nez(List.contains(..))) goto L_2b;
        new ArrayList(..).add(Iterator.next(..));
      L_2b:
      L_2c:
        return new ArrayList(..);
      L_2d:
        return List.iterator(..);
    }

    public static boolean shouldPromoteCommandAmbiguityCapability(boolean p0, boolean p1) {
        if (if-eqz(p0)) goto L_6;
        if (if-nez(p1)) goto L_6;
      L_6:
      L_7:
        return 0;
    }

    public static boolean shouldPromoteModulePredicate(boolean p0, String p1, boolean p2) {
        if (if-eqz(p0)) goto L_e;
        if (if-nez(p2)) goto L_e;
        "enable_nga_lab_modeless_smartedit".equals(p1);
        if (if-eqz(String.equals(..))) goto L_e;
      L_e:
      L_f:
        return 0;
    }

    public static boolean shouldPromoteUnknownClientType(boolean p0, boolean p1, String p2) {
        if (if-eqz(p0)) goto L_e;
        if (if-nez(p1)) goto L_e;
        "CLIENT_TYPE_UNKNOWN".equals(p2);
        if (if-eqz(String.equals(..))) goto L_e;
      L_e:
      L_f:
        return 0;
    }

    public static boolean shouldRetryGenAiManager(boolean p0, boolean p1, boolean p2, boolean p3, boolean p4) {
        if (if-eqz(p0)) goto L_c;
        if (if-eqz(p1)) goto L_c;
        if (if-eqz(p2)) goto L_c;
        if (if-eqz(p3)) goto L_c;
        if (if-nez(p4)) goto L_c;
      L_c:
      L_d:
        return 0;
    }

}
