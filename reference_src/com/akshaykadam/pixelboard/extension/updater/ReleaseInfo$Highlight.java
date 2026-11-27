package com.akshaykadam.pixelboard.extension.updater;

public class ReleaseInfo$Highlight {
    private final String description;
    private final String title;

    public ReleaseInfo$Highlight(String p0, String p1) {
        new Object();
        if (if-eqz(p0)) goto L_a;
        p0.trim();
      L_a:
      L_c:
        title = "";
        if (if-eqz(p1)) goto L_15;
        p1.trim();
      L_15:
      L_16:
        description = 0;
        return;
    }

    public String getDescription() {
        return description;
    }

    public String getTitle() {
        return title;
    }

    public boolean hasDescription() {
        if (if-eqz(description)) goto L_e;
        description.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_e;
      L_e:
      L_f:
        return 0;
    }

}
