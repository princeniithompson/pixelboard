package com.akshaykadam.pixelboard.extension.settings;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class GboardPatchesSettingsActivity$$ExternalSyntheticBackport0 {
    /* renamed from: m */
    public static /* synthetic */ boolean m9155m(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (!Character.isWhitespace(codePointAt)) {
                return false;
            }
            i += Character.charCount(codePointAt);
        }
        return true;
    }
}
