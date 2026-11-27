package com.akshaykadam.pixelboard.extension.writingtools;

public final class GboardAiWritingToolsSettings$Snapshot {
    public final boolean allKeyboardsEnabled;
    public final String backendType;
    public final boolean featureEnabled;
    public final boolean v2Enabled;

    public GboardAiWritingToolsSettings$Snapshot(boolean p0, boolean p1) {
        new GboardAiWritingToolsSettings$Snapshot(p0, p1, "GBOARD_SERVER", 0);
        return;
    }

    public GboardAiWritingToolsSettings$Snapshot(boolean p0, boolean p1, String p2) {
        new GboardAiWritingToolsSettings$Snapshot(p0, p1, p2, 0);
        return;
    }

    public GboardAiWritingToolsSettings$Snapshot(boolean p0, boolean p1, String p2, boolean p3) {
        new Object();
        featureEnabled = p0;
        if (if-eqz(p0)) goto L_c;
        if (if-eqz(p1)) goto L_c;
      L_c:
      L_d:
        allKeyboardsEnabled = 0;
        GboardAiWritingToolsSettings.sanitizeBackendType(p2);
        backendType = GboardAiWritingToolsSettings.sanitizeBackendType(..);
        v2Enabled = 0;
        return;
    }

}
