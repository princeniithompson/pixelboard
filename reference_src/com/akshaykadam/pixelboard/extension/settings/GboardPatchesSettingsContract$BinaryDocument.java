package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$BinaryDocument {
    private final byte[] data;
    private final String displayName;
    private final String mimeType;

    public GboardPatchesSettingsContract$BinaryDocument(String p0, String p1, byte[] p2) {
        new Object();
        displayName = p0;
        mimeType = p1;
        if (if-nez(p2)) goto L_d;
      L_d:
        p2.clone();
      L_13:
        data = byte[].clone(..);
        return;
    }

    public byte[] getData() {
        data.clone();
        return byte[].clone(..);
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getMimeType() {
        return mimeType;
    }

}
