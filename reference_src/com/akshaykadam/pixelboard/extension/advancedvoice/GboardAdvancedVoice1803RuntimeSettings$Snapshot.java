package com.akshaykadam.pixelboard.extension.advancedvoice;

final class GboardAdvancedVoice1803RuntimeSettings$Snapshot {
    final String backend;
    final GboardVoiceInputMode effectiveMode;
    final boolean enabled;
    final String source;

    GboardAdvancedVoice1803RuntimeSettings$Snapshot(boolean p0, String p1, String p2) {
        new Object();
        enabled = p0;
        if (if-nez(p1)) goto L_a;
      L_a:
      L_b:
        backend = "advanced";
        if (if-eqz(p0)) goto L_12;
      L_12:
      L_14:
        effectiveMode = GboardVoiceInputMode.STANDARD;
        if (if-nez(p2)) goto L_1a;
      L_1a:
        source = "unknown";
        return;
    }

    boolean isZhTwPunctuationInterventionEnabled() {
        return 0;
    }

}
