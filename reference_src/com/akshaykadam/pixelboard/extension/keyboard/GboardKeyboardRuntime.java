package com.akshaykadam.pixelboard.extension.keyboard;

public final class GboardKeyboardRuntime {
    private GboardKeyboardRuntime() {
        new Object();
        return;
    }

    public static boolean performHapticFeedback(View p0, int p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        0.performHapticFeedback(p1, 1);
        return View.performHapticFeedback(..);
        View.performHapticFeedback(..).performHapticFeedback(p1);
        return View.performHapticFeedback(..);
    }

    public static CharSequence sanitizeKeyLabel(CharSequence p0) {
        if (if-eqz(p0)) goto L_48;
        p0.length();
        if (if-nez(CharSequence.length(..))) goto L_9;
      L_9:
        p0.toString();
        CharSequence.toString(..).contains("?attr/");
        if (if-eqz(String.contains(..))) goto L_1d;
        CharSequence.toString(..).replace("?attr/", "?");
      L_1d:
      L_1e:
        CharSequence.toString(..).indexOf(92);
        if (if-eq(String.indexOf(..), -1)) goto L_3f;
        CharSequence.toString(..).contains("\\?");
        if (if-nez(String.contains(..))) goto L_37;
        CharSequence.toString(..).contains("\\؟");
        if (if-eqz(String.contains(..))) goto L_3f;
      L_37:
        CharSequence.toString(..).replaceAll("\\\\+(\\?|\\u061f)", "$1");
      L_3f:
        String.replaceAll(..).equals(CharSequence.toString(..));
        if (if-eqz(String.equals(..))) goto L_46;
      L_46:
      L_47:
        return String.replaceAll(..);
      L_48:
        return String.replaceAll(..);
    }

}
