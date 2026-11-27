package com.akshaykadam.pixelboard.extension.rambler;

public final class GboardRamblerMinimizeKeyRuntime {
    private static final String END_EXTRA_KEY_NAME = "key_pos_header_end_extra_key";
    private static final String START_EXTRA_KEY_NAME = "key_pos_header_start_extra_key";
    private static boolean minimizeKeyPlaced;
    private static int minimizeKeySlotId;

    private GboardRamblerMinimizeKeyRuntime() {
        new Object();
        return;
    }

    public static int clearMinimizeKey() {
        if (if-nez(GboardRamblerMinimizeKeyRuntime.minimizeKeyPlaced)) goto L_6;
        return 0;
      L_6:
        minimizeKeyPlaced = 0;
        GboardRamblerMinimizeKeyRuntime.resolveMinimizeKeySlotId(0);
        return GboardRamblerMinimizeKeyRuntime.resolveMinimizeKeySlotId(..);
    }

    public static int placeMinimizeKey() {
        GboardRamblerMinimizeKeyRuntime.resolveMinimizeKeySlotId(0);
        if (if-eqz(GboardRamblerMinimizeKeyRuntime.resolveMinimizeKeySlotId(..))) goto L_9;
      L_9:
      L_a:
        minimizeKeyPlaced = 0;
        return GboardRamblerMinimizeKeyRuntime.resolveMinimizeKeySlotId(..);
    }

    static void resetForTests() {
        minimizeKeySlotId = 0;
        minimizeKeyPlaced = 0;
        return;
    }

    private static int resolveMinimizeKeySlotId(Context p0) {
        if (if-eqz(GboardRamblerMinimizeKeyRuntime.minimizeKeySlotId)) goto L_9;
        return GboardRamblerMinimizeKeyRuntime.minimizeKeySlotId;
      L_9:
        if (if-eqz(GboardRamblerMinimizeKeyRuntime.minimizeKeySlotId)) goto L_c;
      L_c:
        GboardRambler1803OfficialSelectionRuntime.applicationContext();
      L_10:
        if (if-nez(GboardRambler1803OfficialSelectionRuntime.applicationContext(..))) goto L_14;
        return 0;
      L_14:
        Context.getResources();
        Context.getPackageName();
        Context.getResources(..).getIdentifier("key_pos_header_start_extra_key", "id", Context.getPackageName(..));
        minimizeKeySlotId = Resources.getIdentifier(..);
        if (if-nez(GboardRamblerMinimizeKeyRuntime.minimizeKeySlotId)) goto L_38;
        Context.getResources();
        Context.getPackageName();
        Context.getResources(..).getIdentifier("key_pos_header_end_extra_key", "id", Context.getPackageName(..));
        minimizeKeySlotId = Resources.getIdentifier(..);
      L_38:
        minimizeKeySlotId = 0;
      L_3c:
        return GboardRamblerMinimizeKeyRuntime.minimizeKeySlotId;
    }

    public static void revealMinimizeKey(ViewGroup p0) {
        if (if-eqz(GboardRamblerMinimizeKeyRuntime.minimizeKeyPlaced)) goto L_2a;
        if (if-nez(p0)) goto L_7;
      L_7:
        p0.getContext();
        GboardRamblerMinimizeKeyRuntime.resolveMinimizeKeySlotId(ViewGroup.getContext(..));
        if (if-nez(GboardRamblerMinimizeKeyRuntime.resolveMinimizeKeySlotId(..))) goto L_12;
        return;
      L_12:
        p0.findViewById(GboardRamblerMinimizeKeyRuntime.resolveMinimizeKeySlotId(..));
        if (if-nez(ViewGroup.findViewById(..))) goto L_19;
        return;
      L_19:
        ViewGroup.findViewById(..).animate();
        View.animate(..).cancel();
        ViewGroup.findViewById(..).setAlpha(1.0f);
        ViewGroup.findViewById(..).setVisibility(0);
        return;
      L_2a:
        return;
    }

    static void seedEndExtraKeyIdForTests(int p0) {
        GboardRamblerMinimizeKeyRuntime.seedSlotKeyIdForTests(p0);
        return;
    }

    static void seedSlotKeyIdForTests(int p0) {
        minimizeKeySlotId = p0;
        return;
    }

}
