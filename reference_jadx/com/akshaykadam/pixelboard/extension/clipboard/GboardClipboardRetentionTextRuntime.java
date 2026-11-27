package com.akshaykadam.pixelboard.extension.clipboard;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.akshaykadam.pixelboard.extension.C0070R;

/* loaded from: classes.dex */
public final class GboardClipboardRetentionTextRuntime {
    static final int DESCRIPTION = 2132017569;
    static final int DESCRIPTION_1863 = 2132017568;
    static final int EMPTY_SUBTITLE = 2132017566;
    static final int EMPTY_SUBTITLE_1863 = 2132017565;
    static final int INTRO_CARD = 2132017554;
    static final int INTRO_CARD_1863 = 2132017553;
    static final int INTRO_CARD_BODY_ID = 2131427756;
    static final int PIN_TIP = 2132017574;
    static final int PIN_TIP_1863 = 2132017573;
    static final String PIN_TIP_24_HOURS_NAME = "pixelboard_clipboard_pin_tip_24h";
    static final String PIN_TIP_30_DAYS_NAME = "pixelboard_clipboard_pin_tip_30d";
    static final String PIN_TIP_7_DAYS_NAME = "pixelboard_clipboard_pin_tip_7d";
    static final String PIN_TIP_SHORT_NAME = "pixelboard_clipboard_pin_tip_short";

    private GboardClipboardRetentionTextRuntime() {
    }

    public static int resolveText(int i) {
        try {
            Context applicationContext = GboardClipboardHistorySettings.applicationContext();
            if (applicationContext != null && !GboardClipboardHistorySettings.isOneHourRetention(applicationContext)) {
                return replacementFor(applicationContext, i);
            }
            return i;
        } catch (Throwable th) {
            return i;
        }
    }

    public static void applyIntroCardText(View view) {
        int resolveDescriptionRes;
        if (view != null) {
            try {
                if (GboardClipboardHistorySettings.isOneHourRetention(view.getContext())) {
                    return;
                }
                View findViewById = view.findViewById(C0070R.id.id_0x7f0b01ac);
                if ((findViewById instanceof TextView) && (resolveDescriptionRes = resolveDescriptionRes(view.getContext())) != 0) {
                    ((TextView) findViewById).setText(resolveDescriptionRes);
                }
            } catch (Throwable th) {
            }
        }
    }

    static int replacementFor(Context context, int i) {
        if (i == C0070R.string.string_0x7f1401a6 || i == C0070R.string.string_0x7f1401a5) {
            int string = string(context, pinTipName(GboardClipboardHistorySettings.readGboardDuration(context)));
            if (string == 0) {
                string = string(context, PIN_TIP_SHORT_NAME);
            }
            return string != 0 ? string : i;
        }
        if (i == C0070R.string.string_0x7f140192 || i == C0070R.string.string_0x7f14019e) {
            return C0070R.string.string_0x7f1401a1;
        }
        if (i == C0070R.string.string_0x7f140191 || i == C0070R.string.string_0x7f14019d) {
            return C0070R.string.string_0x7f1401a0;
        }
        return i;
    }

    static int resolveDescriptionRes(Context context) {
        if (context != null) {
            try {
                context.getResources().getString(C0070R.string.string_0x7f1401a0);
                return C0070R.string.string_0x7f1401a0;
            } catch (Throwable th) {
                return C0070R.string.string_0x7f1401a1;
            }
        }
        return C0070R.string.string_0x7f1401a1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static String pinTipName(String str) {
        char c;
        switch (str.hashCode()) {
            case 1602:
                if (str.equals("24")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 48819:
                if (str.equals(GboardClipboardHistorySettings.DURATION_7_DAYS)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 54453:
                if (str.equals(GboardClipboardHistorySettings.DURATION_30_DAYS)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return PIN_TIP_24_HOURS_NAME;
            case 1:
                return PIN_TIP_7_DAYS_NAME;
            case 2:
                return PIN_TIP_30_DAYS_NAME;
            default:
                return PIN_TIP_SHORT_NAME;
        }
    }

    private static int string(Context context, String str) {
        return context.getResources().getIdentifier(str, "string", context.getPackageName());
    }
}
