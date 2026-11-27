package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardSpeechServicesDetector$Status extends Enum {
    private static final GboardSpeechServicesDetector$Status[] $VALUES;
    public static final GboardSpeechServicesDetector$Status ABSENT;
    public static final GboardSpeechServicesDetector$Status PRESENT;
    public static final GboardSpeechServicesDetector$Status UNKNOWN;

    private static GboardSpeechServicesDetector$Status[] $values() {
        return v0;
    }

    static <clinit>() {
        new GboardSpeechServicesDetector$Status("PRESENT", 0);
        PRESENT = new GboardSpeechServicesDetector$Status(..);
        new GboardSpeechServicesDetector$Status("ABSENT", 1);
        ABSENT = new GboardSpeechServicesDetector$Status(..);
        new GboardSpeechServicesDetector$Status("UNKNOWN", 2);
        UNKNOWN = new GboardSpeechServicesDetector$Status(..);
        GboardSpeechServicesDetector$Status.$values();
        $VALUES = GboardSpeechServicesDetector$Status.$values(..);
        return;
    }

    private GboardSpeechServicesDetector$Status(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GboardSpeechServicesDetector$Status valueOf(String p0) {
        Enum.valueOf(GboardSpeechServicesDetector$Status.class, p0);
        return Enum.valueOf(..);
    }

    public static GboardSpeechServicesDetector$Status[] values() {
        GboardSpeechServicesDetector$Status[].clone();
        return GboardSpeechServicesDetector$Status[].clone(..);
    }

}
