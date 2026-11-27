package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardDictationPayloadDetector$Status extends Enum {
    private static final GboardDictationPayloadDetector$Status[] $VALUES;
    public static final GboardDictationPayloadDetector$Status ABSENT;
    public static final GboardDictationPayloadDetector$Status PRESENT;
    public static final GboardDictationPayloadDetector$Status UNKNOWN;

    private static GboardDictationPayloadDetector$Status[] $values() {
        return v0;
    }

    static <clinit>() {
        new GboardDictationPayloadDetector$Status("PRESENT", 0);
        PRESENT = new GboardDictationPayloadDetector$Status(..);
        new GboardDictationPayloadDetector$Status("ABSENT", 1);
        ABSENT = new GboardDictationPayloadDetector$Status(..);
        new GboardDictationPayloadDetector$Status("UNKNOWN", 2);
        UNKNOWN = new GboardDictationPayloadDetector$Status(..);
        GboardDictationPayloadDetector$Status.$values();
        $VALUES = GboardDictationPayloadDetector$Status.$values(..);
        return;
    }

    private GboardDictationPayloadDetector$Status(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GboardDictationPayloadDetector$Status valueOf(String p0) {
        Enum.valueOf(GboardDictationPayloadDetector$Status.class, p0);
        return Enum.valueOf(..);
    }

    public static GboardDictationPayloadDetector$Status[] values() {
        GboardDictationPayloadDetector$Status[].clone();
        return GboardDictationPayloadDetector$Status[].clone(..);
    }

}
