package com.akshaykadam.pixelboard.extension.rambler;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class GboardRamblerMinimizeKeyRuntime {
    private static final String END_EXTRA_KEY_NAME = "key_pos_header_end_extra_key";
    private static final String START_EXTRA_KEY_NAME = "key_pos_header_start_extra_key";
    private static boolean minimizeKeyPlaced;
    private static int minimizeKeySlotId;

    private GboardRamblerMinimizeKeyRuntime() {
    }

    public static int placeMinimizeKey() {
        int resolveMinimizeKeySlotId = resolveMinimizeKeySlotId(null);
        minimizeKeyPlaced = resolveMinimizeKeySlotId != 0;
        return resolveMinimizeKeySlotId;
    }

    public static int clearMinimizeKey() {
        if (!minimizeKeyPlaced) {
            return 0;
        }
        minimizeKeyPlaced = false;
        return resolveMinimizeKeySlotId(null);
    }

    public static void revealMinimizeKey(ViewGroup viewGroup) {
        int resolveMinimizeKeySlotId;
        View findViewById;
        if (!minimizeKeyPlaced || viewGroup == null || (resolveMinimizeKeySlotId = resolveMinimizeKeySlotId(viewGroup.getContext())) == 0 || (findViewById = viewGroup.findViewById(resolveMinimizeKeySlotId)) == null) {
            return;
        }
        findViewById.animate().cancel();
        findViewById.setAlpha(1.0f);
        findViewById.setVisibility(0);
    }

    private static int resolveMinimizeKeySlotId(Context context) {
        if (minimizeKeySlotId != 0) {
            return minimizeKeySlotId;
        }
        if (context == null) {
            context = GboardRambler1803OfficialSelectionRuntime.applicationContext();
        }
        if (context == null) {
            return 0;
        }
        try {
            minimizeKeySlotId = context.getResources().getIdentifier(START_EXTRA_KEY_NAME, "id", context.getPackageName());
            if (minimizeKeySlotId == 0) {
                minimizeKeySlotId = context.getResources().getIdentifier(END_EXTRA_KEY_NAME, "id", context.getPackageName());
            }
        } catch (Throwable th) {
            minimizeKeySlotId = 0;
        }
        return minimizeKeySlotId;
    }

    static void resetForTests() {
        minimizeKeySlotId = 0;
        minimizeKeyPlaced = false;
    }

    static void seedSlotKeyIdForTests(int i) {
        minimizeKeySlotId = i;
    }

    static void seedEndExtraKeyIdForTests(int i) {
        seedSlotKeyIdForTests(i);
    }
}
