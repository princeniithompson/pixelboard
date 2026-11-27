package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardVoiceInputMode extends Enum {
    private static final GboardVoiceInputMode[] $VALUES;
    public static final GboardVoiceInputMode ADVANCED;
    public static final GboardVoiceInputMode RAMBLER;
    public static final GboardVoiceInputMode STANDARD;

    private static GboardVoiceInputMode[] $values() {
        return v0;
    }

    static <clinit>() {
        new GboardVoiceInputMode("STANDARD", 0);
        STANDARD = new GboardVoiceInputMode(..);
        new GboardVoiceInputMode("ADVANCED", 1);
        ADVANCED = new GboardVoiceInputMode(..);
        new GboardVoiceInputMode("RAMBLER", 2);
        RAMBLER = new GboardVoiceInputMode(..);
        GboardVoiceInputMode.$values();
        $VALUES = GboardVoiceInputMode.$values(..);
        return;
    }

    private GboardVoiceInputMode(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GboardVoiceInputMode resolve(boolean p0, String p1) {
        if (if-nez(p0)) goto L_5;
        return GboardVoiceInputMode.STANDARD;
      L_5:
        "rambler".equals(p1);
        if (if-eqz(String.equals(..))) goto L_10;
        return GboardVoiceInputMode.RAMBLER;
      L_10:
        return GboardVoiceInputMode.ADVANCED;
    }

    public static GboardVoiceInputMode valueOf(String p0) {
        Enum.valueOf(GboardVoiceInputMode.class, p0);
        return Enum.valueOf(..);
    }

    public static GboardVoiceInputMode[] values() {
        GboardVoiceInputMode.$VALUES.clone();
        return GboardVoiceInputMode[].clone(..);
    }

}
