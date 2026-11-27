package com.akshaykadam.pixelboard.extension.advancedvoice;

/* loaded from: classes.dex */
public enum GboardVoiceInputMode {
    STANDARD,
    ADVANCED,
    RAMBLER;

    public static GboardVoiceInputMode resolve(boolean z, String str) {
        if (!z) {
            return STANDARD;
        }
        if (GboardAdvancedVoiceSettings.BACKEND_RAMBLER.equals(str)) {
            return RAMBLER;
        }
        return ADVANCED;
    }
}
