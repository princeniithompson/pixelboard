package com.akshaykadam.pixelboard.extension.clipboard;

public final class GboardClipboardHistoryRuntime {
    static final int DEFAULT_INDEX = 0;
    public static final CharSequence[] RETENTION_LABELS = null;
    public static final CharSequence[] RETENTION_VALUES = null;
    private static final String TAG = "PixelBoardClipboard";

    static <clinit>() {
        RETENTION_LABELS = v1;
        RETENTION_VALUES = 5;
        GboardClipboardHistoryRuntime.indexOf("24");
        DEFAULT_INDEX = GboardClipboardHistoryRuntime.indexOf(..);
        return;
    }

    private GboardClipboardHistoryRuntime() {
        new Object();
        return;
    }

    public static void configureClipboardHistorySlider(Object p0, Context p1) {
        if (if-nez(p0)) goto L_9;
        return;
      L_9:
        p0.getClass();
        GboardClipboardHistoryRuntime.findField(Object.getClass(..), "K");
        if (if-eqz(GboardClipboardHistoryRuntime.findField(..))) goto L_22;
        Field.setAccessible(1);
        CharSequence[].clone();
        Field.set(p0, CharSequence[].clone(..));
      L_22:
        p0.getClass();
        GboardClipboardHistoryRuntime.findField(Object.getClass(..), "L");
        if (if-eqz(GboardClipboardHistoryRuntime.findField(..))) goto L_3a;
        Field.setAccessible(1);
        CharSequence[].clone();
        Field.set(p0, CharSequence[].clone(..));
      L_3a:
        p0.getClass();
        GboardClipboardHistoryRuntime.findField(Object.getClass(..), "P");
        if (if-eqz(GboardClipboardHistoryRuntime.findField(..))) goto L_4e;
        Field.setAccessible(1);
        Field.setInt(p0, GboardClipboardHistoryRuntime.DEFAULT_INDEX);
      L_4e:
        p0.getClass();
        GboardClipboardHistoryRuntime.findMethod(Object.getClass(..), "w", v7);
        if (if-eqz(GboardClipboardHistoryRuntime.findMethod(..))) goto L_92;
        Method.setAccessible(1);
        Method.invoke(p0, Method.setAccessible(..));
        if (if-eqz(Method.invoke(..))) goto L_92;
        Method.invoke(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_92;
      L_7d:
        if (if-ge(0, GboardClipboardHistoryRuntime.RETENTION_VALUES)) goto L_92;
        Object.equals(Method.invoke(..));
        if (if-eqz(Object.equals(..))) goto L_8f;
      L_8f:
      L_92:
      L_94:
        p0.getClass();
        GboardClipboardHistoryRuntime.findField(Object.getClass(..), "b");
        if (if-eqz(GboardClipboardHistoryRuntime.findField(..))) goto L_ae;
        Field.setAccessible(1);
        Field.getInt(p0);
        if (if-gt(Field.getInt(..), GboardClipboardHistoryRuntime.RETENTION_VALUES)) goto L_ab;
        if (if-gez(Field.getInt(..))) goto L_ae;
      L_ab:
        Field.setInt(p0, 0);
      L_ae:
        p0.getClass();
        GboardClipboardHistoryRuntime.findField(Object.getClass(..), "a");
        if (if-eqz(GboardClipboardHistoryRuntime.findField(..))) goto L_12e;
        Field.setAccessible(1);
        Field.get(p0);
        if (if-eqz(Field.get(..))) goto L_12e;
        Field.get(..).getClass();
        GboardClipboardHistoryRuntime.findMethod(Object.getClass(..), "H", v9);
        if (if-nez(GboardClipboardHistoryRuntime.findMethod(..))) goto L_e5;
        Field.get(..).getClass();
        GboardClipboardHistoryRuntime.findMethod(Object.getClass(..), "setValue", v9);
      L_e5:
        if (if-eqz(GboardClipboardHistoryRuntime.findMethod(..))) goto L_f6;
        Method.setAccessible(1);
        Float.valueOf("setValue");
        Method.invoke(Field.get(..), v8);
      L_f6:
        Field.get(..).getClass();
        GboardClipboardHistoryRuntime.findMethod(Object.getClass(..), "w", v8);
        if (if-nez(GboardClipboardHistoryRuntime.findMethod(..))) goto L_116;
        Field.get(..).getClass();
        GboardClipboardHistoryRuntime.findMethod(Object.getClass(..), "setValueTo", v8);
      L_116:
        if (if-eqz(GboardClipboardHistoryRuntime.findMethod(..))) goto L_127;
        Method.setAccessible(1);
        Float.valueOf("setValueTo");
        Method.invoke(Field.get(..), v7);
      L_127:
        Log.w("PixelBoardClipboard", "Failed to update slider view values", GboardClipboardHistoryRuntime.findMethod(..));
      L_12e:
        p0.getClass();
        GboardClipboardHistoryRuntime.findField(Object.getClass(..), "d");
        if (if-eqz(GboardClipboardHistoryRuntime.findField(..))) goto L_13e;
        Field.setAccessible(1);
        Field.setInt(p0, GboardClipboardHistoryRuntime.RETENTION_VALUES);
      L_13e:
        p0.getClass();
        GboardClipboardHistoryRuntime.findMethod(Object.getClass(..), "al", v7);
        if (if-eqz(GboardClipboardHistoryRuntime.findMethod(..))) goto L_15e;
        Method.setAccessible(1);
        Integer.valueOf(GboardClipboardHistoryRuntime.RETENTION_VALUES);
        Method.invoke(p0, v2);
      L_15e:
        p0.getClass();
        GboardClipboardHistoryRuntime.findMethod(Object.getClass(..), "ap", 2);
        if (if-eqz(GboardClipboardHistoryRuntime.findMethod(..))) goto L_187;
        Method.setAccessible(1);
        Integer.valueOf(0);
        Boolean.valueOf(0);
        Method.invoke(p0, v2);
      L_187:
        p0.getClass();
        GboardClipboardHistoryRuntime.findMethod(Object.getClass(..), "d", v2);
        if (if-eqz(GboardClipboardHistoryRuntime.findMethod(..))) goto L_19b;
        Method.setAccessible(1);
        Method.invoke(p0, Object.getClass(..));
      L_19b:
        Log.w("PixelBoardClipboard", "Failed to configure clipboard history slider", p0);
      L_1a2:
        return;
    }

    private static Field findField(Class p0, String p1) {
      L_1:
        if (if-eqz(p0)) goto L_12;
        if (if-eq(p0, Object.class)) goto L_12;
        p0.getDeclaredField(p1);
        return Class.getDeclaredField(..);
        Class.getDeclaredField(..).getSuperclass();
      L_12:
        return 0;
    }

    private static Method findMethod(Class p0, String p1, Class[] p2) {
      L_1:
        if (if-eqz(p0)) goto L_12;
        if (if-eq(p0, Object.class)) goto L_12;
        p0.getDeclaredMethod(p1, p2);
        return Class.getDeclaredMethod(..);
        Class.getDeclaredMethod(..).getSuperclass();
      L_12:
        return 0;
    }

    public static long getRetentionLimitMs(Context p0, long p1) {
        if (if-nez(p0)) goto L_3;
        return p1;
      L_3:
        GboardClipboardHistorySettings.preferences(p0);
        GboardClipboardHistorySettings.readDuration(GboardClipboardHistorySettings.preferences(..));
        GboardClipboardHistorySettings.toMillis(GboardClipboardHistorySettings.readDuration(..));
        return GboardClipboardHistorySettings.toMillis(..);
        return p1;
    }

    private static int indexOf(String p0) {
      L_2:
        if (if-ge(0, GboardClipboardHistoryRuntime.RETENTION_VALUES)) goto L_15;
        Object.equals(p0);
        if (if-eqz(Object.equals(..))) goto L_12;
        return 0;
      L_12:
      L_15:
        return 0;
    }

}
