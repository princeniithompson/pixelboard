package com.akshaykadam.pixelboard.extension.writingtools;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class GboardAiWritingToolsDeviceSupport {
    private static final Pattern PIXEL_NUMBER_PATTERN = Pattern.compile("(?i).*pixel\\s+(\\d+).*");
    private static final Set<String> KNOWN_SUPPORTED_DEVICES = Collections.unmodifiableSet(new HashSet(Arrays.asList("husky", "tokay", "caiman", "komodo", "comet", "frankel", "blazer", "mustang", "rango")));
    private static volatile Boolean forcedDeviceSupportForTesting = null;

    private GboardAiWritingToolsDeviceSupport() {
    }

    public static boolean isSupportedDevice() {
        if (forcedDeviceSupportForTesting != null) {
            return forcedDeviceSupportForTesting.booleanValue();
        }
        if (isEmulator()) {
            return true;
        }
        return isSupportedDevice(Build.MANUFACTURER, Build.MODEL, Build.DEVICE);
    }

    private static boolean isEmulator() {
        try {
            if ((Build.FINGERPRINT == null || (!Build.FINGERPRINT.startsWith("generic") && !Build.FINGERPRINT.startsWith("unknown"))) && (Build.MODEL == null || (!Build.MODEL.contains("google_sdk") && !Build.MODEL.contains("Emulator") && !Build.MODEL.contains("Android SDK built for") && !Build.MODEL.contains("sdk_gphone")))) {
                if (Build.HARDWARE == null) {
                    return false;
                }
                if (!Build.HARDWARE.contains("goldfish")) {
                    if (!Build.HARDWARE.contains("ranchu")) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    public static boolean isSupportedDevice(String str, String str2, String str3) {
        if (str3 != null) {
            if (KNOWN_SUPPORTED_DEVICES.contains(str3.trim().toLowerCase(Locale.US))) {
                return true;
            }
        }
        if (str2 != null) {
            String trim = str2.trim();
            if (trim.equalsIgnoreCase("Pixel 8 Pro") || trim.toLowerCase(Locale.US).startsWith("pixel 8 pro")) {
                return true;
            }
            Matcher matcher = PIXEL_NUMBER_PATTERN.matcher(trim);
            if (matcher.matches()) {
                try {
                    if (Integer.parseInt(matcher.group(1)) >= 9) {
                        return true;
                    }
                    return false;
                } catch (NumberFormatException e) {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static void setForcedDeviceSupportForTesting(Boolean bool) {
        forcedDeviceSupportForTesting = bool;
    }
}
