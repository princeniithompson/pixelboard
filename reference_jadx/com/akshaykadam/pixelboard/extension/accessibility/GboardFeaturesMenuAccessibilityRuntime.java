package com.akshaykadam.pixelboard.extension.accessibility;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class GboardFeaturesMenuAccessibilityRuntime {
    private static final long DEBOUNCE_MILLIS = 150;
    static volatile boolean forceAccessibilityEnabledForTesting = false;
    static volatile long lastVisibilityEventTime = 0;

    private GboardFeaturesMenuAccessibilityRuntime() {
    }

    public static void onAccessPointsPanelInflated(View view) {
        if (view == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                view.setAccessibilityPaneTitle(resolvePaneTitle(view));
            }
            view.setImportantForAccessibility(1);
        } catch (Throwable th) {
        }
    }

    public static void onAccessPointsPanelVisibilityChanged(final View view) {
        AccessibilityManager accessibilityManager;
        if (view == null || !isVisible(view)) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 28 && view.getAccessibilityPaneTitle() == null) {
                view.setAccessibilityPaneTitle(resolvePaneTitle(view));
            }
            view.setImportantForAccessibility(1);
            Context context = view.getContext();
            if (context == null || (accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility")) == null) {
                return;
            }
            if (!accessibilityManager.isEnabled() && !forceAccessibilityEnabledForTesting) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - lastVisibilityEventTime < DEBOUNCE_MILLIS) {
                return;
            }
            lastVisibilityEventTime = currentTimeMillis;
            view.sendAccessibilityEvent(32);
            view.post(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.accessibility.GboardFeaturesMenuAccessibilityRuntime.1
                int attempts = 0;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (!GboardFeaturesMenuAccessibilityRuntime.isVisible(view)) {
                            return;
                        }
                        View findFirstAccessibleAction = GboardFeaturesMenuAccessibilityRuntime.findFirstAccessibleAction(view);
                        if (findFirstAccessibleAction != null) {
                            findFirstAccessibleAction.performAccessibilityAction(64, null);
                        } else if (this.attempts >= 3) {
                            view.performAccessibilityAction(64, null);
                        } else {
                            this.attempts++;
                            view.postDelayed(this, 50L);
                        }
                    } catch (Throwable th) {
                    }
                }
            });
        } catch (Throwable th) {
        }
    }

    public static View findFirstAccessibleAction(View view) {
        if (view == null || view.getVisibility() != 0 || view.getImportantForAccessibility() == 2 || view.getImportantForAccessibility() == 4) {
            return null;
        }
        if (isAccessibleAction(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View findFirstAccessibleAction = findFirstAccessibleAction(viewGroup.getChildAt(i));
                if (findFirstAccessibleAction != null) {
                    return findFirstAccessibleAction;
                }
            }
        }
        return null;
    }

    public static boolean isAccessibleAction(View view) {
        if (view == null || view.getVisibility() != 0 || view.getImportantForAccessibility() == 2 || view.getImportantForAccessibility() == 4) {
            return false;
        }
        String name = view.getClass().getName();
        if (name.contains("AccessPointsPanel") || name.contains("ViewPager") || name.equals("android.widget.FrameLayout") || name.equals("android.widget.LinearLayout") || name.equals("androidx.constraintlayout.widget.ConstraintLayout")) {
            return false;
        }
        if (name.contains("SoftKeyView") || name.contains("Button")) {
            return true;
        }
        return (view.isClickable() || view.isFocusable()) && (view.getContentDescription() != null || ((view instanceof TextView) && ((TextView) view).getText().length() > 0));
    }

    public static CharSequence resolvePaneTitle(View view) {
        int identifier;
        CharSequence text;
        if (view != null) {
            try {
                Context context = view.getContext();
                if (context == null || (identifier = context.getResources().getIdentifier("string_0x7f14085b", "string", context.getPackageName())) == 0 || (text = context.getText(identifier)) == null) {
                    return "Features menu";
                }
                if (text.length() > 0) {
                    return text;
                }
                return "Features menu";
            } catch (Throwable th) {
                return "Features menu";
            }
        }
        return "Features menu";
    }

    static void resetForTesting() {
        forceAccessibilityEnabledForTesting = false;
        lastVisibilityEventTime = 0L;
    }

    static boolean isVisible(View view) {
        if (view != null && view.getVisibility() == 0) {
            return view.getParent() == null || view.isShown();
        }
        return false;
    }
}
