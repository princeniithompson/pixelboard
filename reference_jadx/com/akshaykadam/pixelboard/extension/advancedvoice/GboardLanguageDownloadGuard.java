package com.akshaykadam.pixelboard.extension.advancedvoice;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class GboardLanguageDownloadGuard {
    private static final ConcurrentHashMap<String, Boolean> REQUESTED = new ConcurrentHashMap<>();

    private GboardLanguageDownloadGuard() {
    }

    public static boolean shouldSkip(String str, Object obj) {
        if (str != null) {
            try {
                return REQUESTED.putIfAbsent(new StringBuilder().append(str).append("|").append(String.valueOf(obj)).toString(), Boolean.TRUE) != null;
            } catch (Throwable th) {
                return false;
            }
        }
        return false;
    }

    static void resetForTest() {
        REQUESTED.clear();
    }
}
