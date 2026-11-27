package com.akshaykadam.pixelboard.extension.clipboard;

public final class GboardClipboardSyncRuntime {
    private static final String TAG = "PixelBoardClipboard";
    private static Method checkScreenshotMethod;
    private static Field clipboardManagerField;
    private static Field contentObserverField;
    private static Field contextField;
    private static Method screenshotObserverMethod;
    private static Method syncMethod;

    private GboardClipboardSyncRuntime() {
        new Object();
        return;
    }

    private static void ensureClipboardManager(Object p0) {
        GboardClipboardSyncRuntime.resolveClipboardManagerField(p0);
        if (if-eqz(GboardClipboardSyncRuntime.resolveClipboardManagerField(..))) goto L_27;
        Field.get(p0);
        if (if-nez(Field.get(..))) goto L_27;
        GboardClipboardSyncRuntime.resolveContextField(p0);
        if (if-eqz(GboardClipboardSyncRuntime.resolveContextField(..))) goto L_27;
        Field.get(p0);
        if (if-eqz(Field.get(..))) goto L_27;
        Field.get(..).getSystemService("clipboard");
        if (if-eqz(Context.getSystemService(..))) goto L_27;
        Field.set(p0, Context.getSystemService(..));
      L_27:
      L_29:
        return;
    }

    private static void ensureScreenshotObserver(Object p0) {
        GboardClipboardSyncRuntime.resolveScreenshotObserverMethod(p0);
        if (if-eqz(GboardClipboardSyncRuntime.resolveScreenshotObserverMethod(..))) goto L_f;
        Method.invoke(p0, v1);
      L_f:
      L_11:
        return;
    }

    private static Method resolveCheckScreenshotMethod(Object p0) {
        if (if-nez(GboardClipboardSyncRuntime.checkScreenshotMethod)) goto L_26;
        p0.getClass();
      L_8:
        if (if-eqz(Object.getClass(..))) goto L_26;
        if (if-eq(Object.getClass(..), Object.class)) goto L_26;
        Object.getClass(..).getDeclaredMethod("r", 0);
        Class.getDeclaredMethod(..).setAccessible(1);
        checkScreenshotMethod = Class.getDeclaredMethod(..);
        return GboardClipboardSyncRuntime.checkScreenshotMethod;
        Class.getSuperclass();
      L_26:
        return GboardClipboardSyncRuntime.checkScreenshotMethod;
    }

    private static Field resolveClipboardManagerField(Object p0) {
        if (if-nez(GboardClipboardSyncRuntime.clipboardManagerField)) goto L_28;
        p0.getClass();
        Object.getClass(..).getDeclaredFields();
      L_e:
        if (if-ge(0, GboardClipboardSyncRuntime.clipboardManagerField)) goto L_28;
        Field.getType();
        ClipboardManager.class.isAssignableFrom(Field.getType(..));
        if (if-eqz(Class.isAssignableFrom(..))) goto L_25;
        Field.setAccessible(1);
        clipboardManagerField = v2;
      L_25:
      L_28:
        return GboardClipboardSyncRuntime.clipboardManagerField;
    }

    private static Field resolveContentObserverField(Object p0) {
        if (if-nez(GboardClipboardSyncRuntime.contentObserverField)) goto L_35;
        p0.getClass();
      L_8:
        if (if-eqz(Object.getClass(..))) goto L_35;
        if (if-eq(Object.getClass(..), Object.class)) goto L_35;
        Object.getClass(..).getDeclaredFields();
      L_14:
        if (if-ge(0, v1)) goto L_30;
        Field.getType();
        ContentObserver.class.isAssignableFrom(Field.getType(..));
        if (if-eqz(Class.isAssignableFrom(..))) goto L_2d;
        Field.setAccessible(1);
        contentObserverField = v3;
        return GboardClipboardSyncRuntime.contentObserverField;
      L_2d:
      L_30:
        Class.getSuperclass();
      L_35:
        return GboardClipboardSyncRuntime.contentObserverField;
    }

    private static Field resolveContextField(Object p0) {
        if (if-nez(GboardClipboardSyncRuntime.contextField)) goto L_28;
        p0.getClass();
        Object.getClass(..).getDeclaredFields();
      L_e:
        if (if-ge(0, GboardClipboardSyncRuntime.contextField)) goto L_28;
        Field.getType();
        Context.class.isAssignableFrom(Field.getType(..));
        if (if-eqz(Class.isAssignableFrom(..))) goto L_25;
        Field.setAccessible(1);
        contextField = v2;
      L_25:
      L_28:
        return GboardClipboardSyncRuntime.contextField;
    }

    private static Method resolveScreenshotObserverMethod(Object p0) {
        if (if-nez(GboardClipboardSyncRuntime.screenshotObserverMethod)) goto L_2a;
        p0.getClass();
      L_8:
        if (if-eqz(Object.getClass(..))) goto L_2a;
        if (if-eq(Object.getClass(..), Object.class)) goto L_2a;
        Object.getClass(..).getDeclaredMethod("q", v2);
        Class.getDeclaredMethod(..).setAccessible(1);
        screenshotObserverMethod = Class.getDeclaredMethod(..);
        return GboardClipboardSyncRuntime.screenshotObserverMethod;
        Class.getSuperclass();
      L_2a:
        return GboardClipboardSyncRuntime.screenshotObserverMethod;
    }

    private static Method resolveSyncMethod(Object p0) {
        if (if-nez(GboardClipboardSyncRuntime.syncMethod)) goto L_19;
        p0.getClass();
        Object.getClass(..).getDeclaredMethod("f", 0);
        Class.getDeclaredMethod(..).setAccessible(1);
        syncMethod = Class.getDeclaredMethod(..);
      L_19:
        return GboardClipboardSyncRuntime.syncMethod;
    }

    public static void syncOnStartInputView(Object p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        GboardClipboardSyncRuntime.ensureClipboardManager(p0);
        GboardClipboardSyncRuntime.ensureScreenshotObserver(p0);
        GboardClipboardSyncRuntime.triggerScreenshotCheck(p0);
        if (if-eqz(v0)) goto L_16;
        p0.onPrimaryClipChanged();
        return;
      L_16:
        GboardClipboardSyncRuntime.resolveSyncMethod(p0);
        if (if-eqz(GboardClipboardSyncRuntime.resolveSyncMethod(..))) goto L_22;
        Method.invoke(p0, 0);
      L_22:
        Log.w("PixelBoardClipboard", "Failed to sync clipboard onStartInputView", p0);
      L_2b:
        return;
    }

    private static void triggerScreenshotCheck(Object p0) {
        GboardClipboardSyncRuntime.resolveContentObserverField(p0);
        if (if-eqz(GboardClipboardSyncRuntime.resolveContentObserverField(..))) goto L_1d;
        Field.get(p0);
        if (if-eqz(v2)) goto L_1d;
        Field.get(..).dispatchChange(0, 0);
        Field.get(..).dispatchChange(0);
      L_1d:
      L_1f:
        GboardClipboardSyncRuntime.resolveCheckScreenshotMethod(p0);
        if (if-eqz(GboardClipboardSyncRuntime.resolveCheckScreenshotMethod(..))) goto L_2a;
        Method.invoke(p0, 0);
      L_2a:
      L_2c:
        return;
    }

}
