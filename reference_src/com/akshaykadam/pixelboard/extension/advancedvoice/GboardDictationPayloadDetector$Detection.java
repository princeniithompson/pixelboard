package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardDictationPayloadDetector$Detection {
    private final String packageName;
    private final GboardDictationPayloadDetector$Status status;

    static GboardDictationPayloadDetector$Detection -$$Nest$smabsent(String p0) {
        GboardDictationPayloadDetector$Detection.absent(p0);
        return GboardDictationPayloadDetector$Detection.absent(..);
    }

    static GboardDictationPayloadDetector$Detection -$$Nest$smpresent(String p0) {
        GboardDictationPayloadDetector$Detection.present(p0);
        return GboardDictationPayloadDetector$Detection.present(..);
    }

    static GboardDictationPayloadDetector$Detection -$$Nest$smunknown(String p0) {
        GboardDictationPayloadDetector$Detection.unknown(p0);
        return GboardDictationPayloadDetector$Detection.unknown(..);
    }

    private GboardDictationPayloadDetector$Detection(GboardDictationPayloadDetector$Status p0, String p1) {
        new Object();
        status = p0;
        packageName = p1;
        return;
    }

    private static GboardDictationPayloadDetector$Detection absent(String p0) {
        new GboardDictationPayloadDetector$Detection(GboardDictationPayloadDetector$Status.ABSENT, p0);
        return new GboardDictationPayloadDetector$Detection(..);
    }

    private static GboardDictationPayloadDetector$Detection present(String p0) {
        new GboardDictationPayloadDetector$Detection(GboardDictationPayloadDetector$Status.PRESENT, p0);
        return new GboardDictationPayloadDetector$Detection(..);
    }

    private static GboardDictationPayloadDetector$Detection unknown(String p0) {
        new GboardDictationPayloadDetector$Detection(GboardDictationPayloadDetector$Status.UNKNOWN, p0);
        return new GboardDictationPayloadDetector$Detection(..);
    }

    public String getPackageName() {
        return packageName;
    }

    public GboardDictationPayloadDetector$Status getStatus() {
        return status;
    }

}
