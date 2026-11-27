package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardSpeechServicesDetector {
    public static final String PACKAGE_NAME = "com.google.android.tts";

    private GboardSpeechServicesDetector() {
        new Object();
        return;
    }

    public static GboardSpeechServicesDetector$Status detect(Context p0) {
        if (if-nez(p0)) goto L_5;
        return GboardSpeechServicesDetector$Status.UNKNOWN;
      L_5:
        Context.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_c;
      L_c:
        Context.getApplicationContext(..).getPackageManager();
        if (if-nez(Context.getPackageManager(..))) goto L_15;
        return GboardSpeechServicesDetector$Status.UNKNOWN;
      L_15:
        PackageManager.getApplicationInfo("com.google.android.tts", 0);
        return GboardSpeechServicesDetector$Status.PRESENT;
        return GboardSpeechServicesDetector$Status.UNKNOWN;
        return GboardSpeechServicesDetector$Status.ABSENT;
    }

}
