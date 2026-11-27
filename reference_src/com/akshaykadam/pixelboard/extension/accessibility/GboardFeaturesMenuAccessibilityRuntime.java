package com.akshaykadam.pixelboard.extension.accessibility;

public final class GboardFeaturesMenuAccessibilityRuntime {
    private static final long DEBOUNCE_MILLIS = 150L;
    static boolean forceAccessibilityEnabledForTesting;
    static long lastVisibilityEventTime;

    static <clinit>() {
        forceAccessibilityEnabledForTesting = 0;
        lastVisibilityEventTime = 0L;
        return;
    }

    private GboardFeaturesMenuAccessibilityRuntime() {
        new Object();
        return;
    }

    public static View findFirstAccessibleAction(View p0) {
        if (if-eqz(p0)) goto L_3d;
        p0.getVisibility();
        if (if-eqz(View.getVisibility(..))) goto L_a;
      L_a:
        p0.getImportantForAccessibility();
        if (if-eq(View.getImportantForAccessibility(..), 2)) goto L_3c;
        p0.getImportantForAccessibility();
        if (if-ne(View.getImportantForAccessibility(..), 4)) goto L_19;
      L_19:
        GboardFeaturesMenuAccessibilityRuntime.isAccessibleAction(p0);
        if (if-eqz(GboardFeaturesMenuAccessibilityRuntime.isAccessibleAction(..))) goto L_20;
        return p0;
      L_20:
        if (if-eqz(GboardFeaturesMenuAccessibilityRuntime.isAccessibleAction(..))) goto L_3b;
        p0.getChildCount();
      L_2b:
        if (if-ge(0, ViewGroup.getChildCount(..))) goto L_3b;
        p0.getChildAt(0);
        GboardFeaturesMenuAccessibilityRuntime.findFirstAccessibleAction(ViewGroup.getChildAt(..));
        if (if-eqz(GboardFeaturesMenuAccessibilityRuntime.findFirstAccessibleAction(..))) goto L_38;
        return GboardFeaturesMenuAccessibilityRuntime.findFirstAccessibleAction(..);
      L_38:
      L_3b:
        return 0;
      L_3c:
        return 0;
      L_3d:
        return 0;
    }

    public static boolean isAccessibleAction(View p0) {
        if (if-eqz(p0)) goto L_85;
        p0.getVisibility();
        if (if-eqz(View.getVisibility(..))) goto L_b;
      L_b:
        p0.getImportantForAccessibility();
        if (if-eq(View.getImportantForAccessibility(..), 2)) goto L_84;
        p0.getImportantForAccessibility();
        if (if-ne(View.getImportantForAccessibility(..), 4)) goto L_1a;
      L_1a:
        p0.getClass();
        Object.getClass(..).getName();
        Class.getName(..).contains("AccessPointsPanel");
        if (if-nez(String.contains(..))) goto L_83;
        Class.getName(..).contains("ViewPager");
        if (if-nez(String.contains(..))) goto L_83;
        Class.getName(..).equals("android.widget.FrameLayout");
        if (if-nez(String.equals(..))) goto L_83;
        Class.getName(..).equals("android.widget.LinearLayout");
        if (if-nez(String.equals(..))) goto L_83;
        Class.getName(..).equals("androidx.constraintlayout.widget.ConstraintLayout");
        if (if-eqz(String.equals(..))) goto L_4b;
      L_4b:
        Class.getName(..).contains("SoftKeyView");
        if (if-nez(String.contains(..))) goto L_82;
        Class.getName(..).contains("Button");
        if (if-eqz(String.contains(..))) goto L_5d;
      L_5d:
        p0.isClickable();
        if (if-nez(View.isClickable(..))) goto L_69;
        p0.isFocusable();
        if (if-eqz(View.isFocusable(..))) goto L_80;
      L_69:
        p0.getContentDescription();
        if (if-nez(View.getContentDescription(..))) goto L_81;
        if (if-eqz(View.getContentDescription(..))) goto L_80;
        p0.getText();
        TextView.getText(..).length();
        if (if-lez(CharSequence.length(..))) goto L_80;
      L_80:
        return 0;
      L_81:
        return 1;
      L_82:
        return 1;
      L_83:
        return 0;
      L_84:
        return 0;
      L_85:
        return 0;
    }

    static boolean isVisible(View p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.getVisibility();
        if (if-eqz(View.getVisibility(..))) goto L_b;
        return 0;
      L_b:
        p0.getParent();
        if (if-eqz(View.getParent(..))) goto L_17;
        p0.isShown();
        if (if-eqz(View.isShown(..))) goto L_18;
      L_17:
      L_18:
        return 1;
    }

    public static void onAccessPointsPanelInflated(View p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        if (if-lt(Build$VERSION.SDK_INT, 28)) goto L_10;
        GboardFeaturesMenuAccessibilityRuntime.resolvePaneTitle(p0);
        p0.setAccessibilityPaneTitle(GboardFeaturesMenuAccessibilityRuntime.resolvePaneTitle(..));
      L_10:
        p0.setImportantForAccessibility(1);
      L_16:
        return;
    }

    public static void onAccessPointsPanelVisibilityChanged(View p0) {
        if (if-eqz(p0)) goto L_5e;
        GboardFeaturesMenuAccessibilityRuntime.isVisible(p0);
        if (if-nez(GboardFeaturesMenuAccessibilityRuntime.isVisible(..))) goto L_9;
      L_9:
        if (if-lt(Build$VERSION.SDK_INT, 28)) goto L_1c;
        p0.getAccessibilityPaneTitle();
        if (if-nez(View.getAccessibilityPaneTitle(..))) goto L_1c;
        GboardFeaturesMenuAccessibilityRuntime.resolvePaneTitle(p0);
        p0.setAccessibilityPaneTitle(GboardFeaturesMenuAccessibilityRuntime.resolvePaneTitle(..));
      L_1c:
        p0.setImportantForAccessibility(1);
        p0.getContext();
        if (if-nez(View.getContext(..))) goto L_27;
        return;
      L_27:
        View.getContext(..).getSystemService("accessibility");
        if (if-eqz(Context.getSystemService(..))) goto L_5b;
        Context.getSystemService(..).isEnabled();
        if (if-nez(AccessibilityManager.isEnabled(..))) goto L_3c;
        if (if-nez(GboardFeaturesMenuAccessibilityRuntime.forceAccessibilityEnabledForTesting)) goto L_3c;
      L_3c:
        System.currentTimeMillis();
        if (if-gez(GboardFeaturesMenuAccessibilityRuntime.lastVisibilityEventTime)) goto L_4b;
        return;
      L_4b:
        lastVisibilityEventTime = System.currentTimeMillis(..);
        p0.sendAccessibilityEvent(32);
        new GboardFeaturesMenuAccessibilityRuntime$1(p0);
        p0.post(new GboardFeaturesMenuAccessibilityRuntime$1(..));
      L_5b:
        return;
      L_5d:
        return;
      L_5e:
        return;
    }

    static void resetForTesting() {
        forceAccessibilityEnabledForTesting = 0;
        lastVisibilityEventTime = 0L;
        return;
    }

    public static CharSequence resolvePaneTitle(View p0) {
        if (if-eqz(p0)) goto L_29;
        p0.getContext();
        if (if-eqz(View.getContext(..))) goto L_27;
        View.getContext(..).getResources();
        View.getContext(..).getPackageName();
        Context.getResources(..).getIdentifier("string_0x7f14085b", "string", Context.getPackageName(..));
        if (if-eqz(Resources.getIdentifier(..))) goto L_27;
        View.getContext(..).getText(Resources.getIdentifier(..));
        if (if-eqz(Context.getText(..))) goto L_27;
        Context.getText(..).length();
        if (if-lez(CharSequence.length(..))) goto L_27;
        return Context.getText(..);
      L_27:
      L_29:
        return "Features menu";
    }

}
