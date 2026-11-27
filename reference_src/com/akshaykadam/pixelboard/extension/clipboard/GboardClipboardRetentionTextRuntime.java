package com.akshaykadam.pixelboard.extension.clipboard;

public final class GboardClipboardRetentionTextRuntime {
    static final int DESCRIPTION = 0x7F1401A1;
    static final int DESCRIPTION_1863 = 0x7F1401A0;
    static final int EMPTY_SUBTITLE = 0x7F14019E;
    static final int EMPTY_SUBTITLE_1863 = 0x7F14019D;
    static final int INTRO_CARD = 0x7F140192;
    static final int INTRO_CARD_1863 = 0x7F140191;
    static final int INTRO_CARD_BODY_ID = 0x7F0B01AC;
    static final int PIN_TIP = 0x7F1401A6;
    static final int PIN_TIP_1863 = 0x7F1401A5;
    static final String PIN_TIP_24_HOURS_NAME = "pixelboard_clipboard_pin_tip_24h";
    static final String PIN_TIP_30_DAYS_NAME = "pixelboard_clipboard_pin_tip_30d";
    static final String PIN_TIP_7_DAYS_NAME = "pixelboard_clipboard_pin_tip_7d";
    static final String PIN_TIP_SHORT_NAME = "pixelboard_clipboard_pin_tip_short";

    private GboardClipboardRetentionTextRuntime() {
        new Object();
        return;
    }

    public static void applyIntroCardText(View p0) {
        if (if-eqz(p0)) goto L_2a;
        p0.getContext();
        GboardClipboardHistorySettings.isOneHourRetention(View.getContext(..));
        if (if-eqz(GboardClipboardHistorySettings.isOneHourRetention(..))) goto L_d;
      L_d:
        p0.findViewById(0x7F0B01AC);
        if (if-eqz(v1)) goto L_27;
        p0.getContext();
        GboardClipboardRetentionTextRuntime.resolveDescriptionRes(View.getContext(..));
        if (if-eqz(GboardClipboardRetentionTextRuntime.resolveDescriptionRes(..))) goto L_27;
        View.findViewById(..).setText(GboardClipboardRetentionTextRuntime.resolveDescriptionRes(..));
      L_27:
      L_29:
        return;
      L_2a:
        return;
    }

    static String pinTipName(String p0) {
        p0.hashCode();
      L_7:
        p0.equals("720");
        if (if-eqz(String.equals(..))) goto L_7;
        2.equals("168");
        if (if-eqz(String.equals(..))) goto L_7;
        1.equals("24");
        if (if-eqz(String.equals(..))) goto L_7;
      L_26:
      L_27:
        return "pixelboard_clipboard_pin_tip_short";
        return "pixelboard_clipboard_pin_tip_30d";
        return "pixelboard_clipboard_pin_tip_7d";
        return "pixelboard_clipboard_pin_tip_24h";
    }

    static int replacementFor(Context p0, int p1) {
        if (if-eq(p1, 0x7F1401A6)) goto L_2a;
        if (if-ne(p1, 0x7F1401A5)) goto L_b;
      L_b:
        if (if-eq(p1, 0x7F140192)) goto L_26;
        if (if-ne(p1, 0x7F14019E)) goto L_16;
      L_16:
        if (if-eq(p1, 0x7F140191)) goto L_22;
        if (if-ne(p1, 0x7F14019D)) goto L_21;
      L_21:
        return p1;
      L_22:
        return 0x7F1401A0;
      L_26:
        return 0x7F1401A1;
      L_2a:
        GboardClipboardHistorySettings.readGboardDuration(0x7F1401A1);
        GboardClipboardRetentionTextRuntime.pinTipName(GboardClipboardHistorySettings.readGboardDuration(..));
        GboardClipboardRetentionTextRuntime.string(0x7F1401A1, GboardClipboardRetentionTextRuntime.pinTipName(..));
        if (if-nez(GboardClipboardRetentionTextRuntime.string(..))) goto L_3f;
        GboardClipboardRetentionTextRuntime.string(0x7F1401A1, "pixelboard_clipboard_pin_tip_short");
      L_3f:
        if (if-eqz(GboardClipboardRetentionTextRuntime.string(..))) goto L_42;
      L_42:
        return GboardClipboardRetentionTextRuntime.string(..);
    }

    static int resolveDescriptionRes(Context p0) {
        if (if-eqz(p0)) goto L_f;
        p0.getResources();
        Context.getResources(..).getString(0x7F1401A0);
        return 0x7F1401A0;
      L_f:
      L_10:
        return 0x7F1401A1;
    }

    public static int resolveText(int p0) {
        GboardClipboardHistorySettings.applicationContext();
        if (if-eqz(GboardClipboardHistorySettings.applicationContext(..))) goto L_12;
        GboardClipboardHistorySettings.isOneHourRetention(GboardClipboardHistorySettings.applicationContext(..));
        if (if-eqz(GboardClipboardHistorySettings.isOneHourRetention(..))) goto L_d;
      L_d:
        GboardClipboardRetentionTextRuntime.replacementFor(GboardClipboardHistorySettings.applicationContext(..), p0);
        return GboardClipboardRetentionTextRuntime.replacementFor(..);
      L_12:
        return GboardClipboardRetentionTextRuntime.replacementFor(..);
        return GboardClipboardRetentionTextRuntime.replacementFor(..);
    }

    private static int string(Context p0, String p1) {
        p0.getResources();
        p0.getPackageName();
        Context.getResources(..).getIdentifier(p1, "string", Context.getPackageName(..));
        return Resources.getIdentifier(..);
    }

}
