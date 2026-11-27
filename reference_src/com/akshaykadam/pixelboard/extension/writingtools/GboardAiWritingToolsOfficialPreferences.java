package com.akshaykadam.pixelboard.extension.writingtools;

public final class GboardAiWritingToolsOfficialPreferences {
    private static final Object LOCK = null;
    public static final int PROOFREAD_PREF_KEY = 0x7F1409E7;
    public static final int WRITING_TOOLS_CATEGORY_KEY = 0x7F140D0B;
    public static final int WRITING_TOOLS_PREF_KEY = 0x7F140B0F;
    private static GboardAiWritingToolsOfficialPreferences$Snapshot observedSnapshot;

    static <clinit>() {
        new Object();
        LOCK = new Object(..);
        new GboardAiWritingToolsOfficialPreferences$Snapshot(0, 0);
        observedSnapshot = new GboardAiWritingToolsOfficialPreferences$Snapshot(..);
        return;
    }

    private GboardAiWritingToolsOfficialPreferences() {
        new Object();
        return;
    }

    public static void clearForTest() {
        new GboardAiWritingToolsOfficialPreferences$Snapshot(0, 0);
        observedSnapshot = new GboardAiWritingToolsOfficialPreferences$Snapshot(..);
        return;
        throw new GboardAiWritingToolsOfficialPreferences$Snapshot(..);
    }

    public static void notePreferenceValue(int p0, boolean p1) {
        if (if-ne(p0, 0x7F1409E7)) goto L_13;
        Boolean.valueOf(p1);
      L_13:
        if (if-ne(p0, 0x7F140B0F)) goto L_25;
        Boolean.valueOf(p1);
      L_1c:
        new GboardAiWritingToolsOfficialPreferences$Snapshot(Boolean.valueOf(..), Boolean.valueOf(..));
        observedSnapshot = new GboardAiWritingToolsOfficialPreferences$Snapshot(..);
        return;
      L_25:
        return;
        throw new GboardAiWritingToolsOfficialPreferences$Snapshot(..);
    }

    public static GboardAiWritingToolsOfficialPreferences$Snapshot snapshot() {
        return GboardAiWritingToolsOfficialPreferences.observedSnapshot;
    }

}
