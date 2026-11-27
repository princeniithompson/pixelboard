package com.akshaykadam.pixelboard.extension.writingtools;

public final class GboardAiWritingToolsDeviceSupport {
    private static final Set KNOWN_SUPPORTED_DEVICES;
    private static final Pattern PIXEL_NUMBER_PATTERN;
    private static Boolean forcedDeviceSupportForTesting;

    static <clinit>() {
        Pattern.compile("(?i).*pixel\\s+(\\d+).*");
        PIXEL_NUMBER_PATTERN = Pattern.compile(..);
        Arrays.asList(v1);
        new HashSet(Arrays.asList(..));
        Collections.unmodifiableSet(new HashSet(..));
        KNOWN_SUPPORTED_DEVICES = Collections.unmodifiableSet(..);
        forcedDeviceSupportForTesting = 0;
        return;
    }

    private GboardAiWritingToolsDeviceSupport() {
        new Object();
        return;
    }

    private static boolean isEmulator() {
        if (if-eqz(Build.FINGERPRINT)) goto L_19;
        Build.FINGERPRINT.startsWith("generic");
        if (if-nez(String.startsWith(..))) goto L_5d;
        Build.FINGERPRINT.startsWith("unknown");
        if (if-nez(String.startsWith(..))) goto L_5d;
      L_19:
        if (if-eqz(Build.MODEL)) goto L_45;
        Build.MODEL.contains("google_sdk");
        if (if-nez(String.contains(..))) goto L_5d;
        Build.MODEL.contains("Emulator");
        if (if-nez(String.contains(..))) goto L_5d;
        Build.MODEL.contains("Android SDK built for");
        if (if-nez(String.contains(..))) goto L_5d;
        Build.MODEL.contains("sdk_gphone");
        if (if-nez(String.contains(..))) goto L_5d;
      L_45:
        if (if-eqz(Build.HARDWARE)) goto L_5f;
        Build.HARDWARE.contains("goldfish");
        if (if-nez(String.contains(..))) goto L_5d;
        Build.HARDWARE.contains("ranchu");
        if (if-eqz(String.contains(..))) goto L_5f;
      L_5d:
      L_5f:
      L_60:
        return 1;
        return 1;
    }

    public static boolean isSupportedDevice() {
        if (if-eqz(GboardAiWritingToolsDeviceSupport.forcedDeviceSupportForTesting)) goto L_b;
        Boolean.booleanValue();
        return Boolean.booleanValue(..);
      L_b:
        GboardAiWritingToolsDeviceSupport.isEmulator();
        if (if-eqz(GboardAiWritingToolsDeviceSupport.isEmulator(..))) goto L_13;
        return 1;
      L_13:
        GboardAiWritingToolsDeviceSupport.isSupportedDevice(Build.MANUFACTURER, Build.MODEL, Build.DEVICE);
        return GboardAiWritingToolsDeviceSupport.isSupportedDevice(..);
    }

    public static boolean isSupportedDevice(String p0, String p1, String p2) {
        if (if-eqz(p2)) goto L_16;
        p2.trim();
        String.trim(..).toLowerCase(Locale.US);
        Set.contains(String.toLowerCase(..));
        if (if-eqz(Set.contains(..))) goto L_16;
        return 1;
      L_16:
        if (if-eqz(p1)) goto L_50;
        p1.trim();
        String.trim(..).equalsIgnoreCase("Pixel 8 Pro");
        if (if-nez(String.equalsIgnoreCase(..))) goto L_4f;
        String.trim(..).toLowerCase(Locale.US);
        String.toLowerCase(..).startsWith("pixel 8 pro");
        if (if-eqz(String.startsWith(..))) goto L_33;
      L_33:
        Pattern.matcher(String.trim(..));
        Pattern.matcher(..).matches();
        if (if-eqz(Matcher.matches(..))) goto L_50;
        Pattern.matcher(..).group(1);
        Integer.parseInt(Matcher.group(..));
        if (if-lt(Integer.parseInt(..), 9)) goto L_4c;
        return 1;
      L_4c:
      L_4f:
        return 1;
      L_50:
        return 0;
    }

    public static void setForcedDeviceSupportForTesting(Boolean p0) {
        forcedDeviceSupportForTesting = p0;
        return;
    }

}
