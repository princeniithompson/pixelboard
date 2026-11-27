package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardLanguageDownloadGuard {
    private static final ConcurrentHashMap REQUESTED;

    static <clinit>() {
        new ConcurrentHashMap();
        REQUESTED = new ConcurrentHashMap(..);
        return;
    }

    private GboardLanguageDownloadGuard() {
        new Object();
        return;
    }

    static void resetForTest() {
        ConcurrentHashMap.clear();
        return;
    }

    public static boolean shouldSkip(String p0, Object p1) {
        if (if-eqz(p0)) goto L_2c;
        String.valueOf(p1);
        new StringBuilder();
        new StringBuilder(..).append(p0);
        StringBuilder.append(..).append("|");
        StringBuilder.append(..).append(String.valueOf(..));
        StringBuilder.append(..).toString();
        ConcurrentHashMap.putIfAbsent(StringBuilder.toString(..), Boolean.TRUE);
        if (if-eqz(ConcurrentHashMap.putIfAbsent(..))) goto L_2c;
        return 1;
      L_2c:
      L_2d:
        return 1;
    }

}
