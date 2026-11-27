package com.akshaykadam.pixelboard.extension.keyboard;

import android.view.View;

/* loaded from: classes.dex */
public final class GboardKeyboardRuntime {
    private GboardKeyboardRuntime() {
    }

    public static boolean performHapticFeedback(View view, int i) {
        if (view == null) {
            return false;
        }
        try {
            return view.performHapticFeedback(i, 1);
        } catch (Throwable th) {
            return view.performHapticFeedback(i);
        }
    }

    public static CharSequence sanitizeKeyLabel(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return charSequence;
        }
        String charSequence2 = charSequence.toString();
        String replace = charSequence2.contains("?attr/") ? charSequence2.replace("?attr/", "?") : charSequence2;
        if (replace.indexOf(92) != -1 && (replace.contains("\\?") || replace.contains("\\؟"))) {
            replace = replace.replaceAll("\\\\+(\\?|\\u061f)", "$1");
        }
        return replace.equals(charSequence2) ? charSequence : replace;
    }
}
