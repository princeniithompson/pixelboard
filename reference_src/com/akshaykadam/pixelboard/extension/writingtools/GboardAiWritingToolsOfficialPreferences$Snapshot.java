package com.akshaykadam.pixelboard.extension.writingtools;

public final class GboardAiWritingToolsOfficialPreferences$Snapshot {
    public final Boolean proofreadEnabled;
    public final Boolean writingToolsEnabled;

    public GboardAiWritingToolsOfficialPreferences$Snapshot(Boolean p0, Boolean p1) {
        new Object();
        proofreadEnabled = p0;
        writingToolsEnabled = p1;
        return;
    }

    public boolean shouldEnableAnyFeature() {
        GboardAiWritingToolsOfficialPreferences$Snapshot.shouldEnableProofread();
        if (if-nez(GboardAiWritingToolsOfficialPreferences$Snapshot.shouldEnableProofread(..))) goto L_f;
        GboardAiWritingToolsOfficialPreferences$Snapshot.shouldEnableWritingTools();
        if (if-eqz(GboardAiWritingToolsOfficialPreferences$Snapshot.shouldEnableWritingTools(..))) goto L_d;
      L_d:
      L_f:
      L_10:
        return 1;
    }

    public boolean shouldEnableProofread() {
        Boolean.FALSE.equals(proofreadEnabled);
        return Boolean.equals(..);
    }

    public boolean shouldEnableWritingTools() {
        Boolean.FALSE.equals(writingToolsEnabled);
        return Boolean.equals(..);
    }

}
