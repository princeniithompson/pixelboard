package com.akshaykadam.pixelboard.extension.clipboard;

import android.content.Context;
import android.util.Log;
import com.akshaykadam.pixelboard.extension.BuildConfig;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class GboardClipboardHistoryRuntime {
    private static final String TAG = "PixelBoardClipboard";
    public static final CharSequence[] RETENTION_LABELS = {"1 hour", "24 hours", "7 days", "30 days", "Never (Unlimited / Manual deletion only)"};
    public static final CharSequence[] RETENTION_VALUES = {"1", "24", GboardClipboardHistorySettings.DURATION_7_DAYS, GboardClipboardHistorySettings.DURATION_30_DAYS, GboardClipboardHistorySettings.DURATION_NEVER};
    static final int DEFAULT_INDEX = indexOf("24");

    private GboardClipboardHistoryRuntime() {
    }

    private static int indexOf(String str) {
        for (int i = 0; i < RETENTION_VALUES.length; i++) {
            if (RETENTION_VALUES[i].equals(str)) {
                return i;
            }
        }
        return 0;
    }

    public static void configureClipboardHistorySlider(Object obj, Context context) {
        if (obj == null) {
            return;
        }
        try {
            Field findField = findField(obj.getClass(), "K");
            if (findField != null) {
                findField.setAccessible(true);
                findField.set(obj, RETENTION_LABELS.clone());
            }
            Field findField2 = findField(obj.getClass(), "L");
            if (findField2 != null) {
                findField2.setAccessible(true);
                findField2.set(obj, RETENTION_VALUES.clone());
            }
            Field findField3 = findField(obj.getClass(), "P");
            if (findField3 != null) {
                findField3.setAccessible(true);
                findField3.setInt(obj, DEFAULT_INDEX);
            }
            int length = RETENTION_VALUES.length - 1;
            int i = DEFAULT_INDEX;
            try {
                Method findMethod = findMethod(obj.getClass(), "w", String.class);
                if (findMethod != null) {
                    findMethod.setAccessible(true);
                    String str = (String) findMethod.invoke(obj, BuildConfig.VERSION_NAME);
                    if (str != null && !str.isEmpty()) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= RETENTION_VALUES.length) {
                                break;
                            }
                            if (!RETENTION_VALUES[i2].equals(str)) {
                                i2++;
                            } else {
                                i = i2;
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
            }
            Field findField4 = findField(obj.getClass(), "b");
            if (findField4 != null) {
                findField4.setAccessible(true);
                int i3 = findField4.getInt(obj);
                if (i3 > length || i3 < 0) {
                    findField4.setInt(obj, i);
                }
            }
            Field findField5 = findField(obj.getClass(), "a");
            if (findField5 != null) {
                findField5.setAccessible(true);
                Object obj2 = findField5.get(obj);
                if (obj2 != null) {
                    try {
                        Method findMethod2 = findMethod(obj2.getClass(), "H", Float.TYPE);
                        if (findMethod2 == null) {
                            findMethod2 = findMethod(obj2.getClass(), "setValue", Float.TYPE);
                        }
                        if (findMethod2 != null) {
                            findMethod2.setAccessible(true);
                            findMethod2.invoke(obj2, Float.valueOf(i));
                        }
                        Method findMethod3 = findMethod(obj2.getClass(), "w", Float.TYPE);
                        if (findMethod3 == null) {
                            findMethod3 = findMethod(obj2.getClass(), "setValueTo", Float.TYPE);
                        }
                        if (findMethod3 != null) {
                            findMethod3.setAccessible(true);
                            findMethod3.invoke(obj2, Float.valueOf(length));
                        }
                    } catch (Throwable th2) {
                        Log.w(TAG, "Failed to update slider view values", th2);
                    }
                }
            }
            Field findField6 = findField(obj.getClass(), "d");
            if (findField6 != null) {
                findField6.setAccessible(true);
                findField6.setInt(obj, length);
            }
            Method findMethod4 = findMethod(obj.getClass(), "al", Integer.TYPE);
            if (findMethod4 != null) {
                findMethod4.setAccessible(true);
                findMethod4.invoke(obj, Integer.valueOf(length));
            }
            Method findMethod5 = findMethod(obj.getClass(), "ap", Integer.TYPE, Boolean.TYPE);
            if (findMethod5 != null) {
                findMethod5.setAccessible(true);
                findMethod5.invoke(obj, Integer.valueOf(i), false);
            }
            Method findMethod6 = findMethod(obj.getClass(), "d", new Class[0]);
            if (findMethod6 != null) {
                findMethod6.setAccessible(true);
                findMethod6.invoke(obj, new Object[0]);
            }
        } catch (Throwable th3) {
            Log.w(TAG, "Failed to configure clipboard history slider", th3);
        }
    }

    public static long getRetentionLimitMs(Context context, long j) {
        if (context == null) {
            return j;
        }
        try {
            return GboardClipboardHistorySettings.toMillis(GboardClipboardHistorySettings.readDuration(GboardClipboardHistorySettings.preferences(context)));
        } catch (Throwable th) {
            return j;
        }
    }

    private static Field findField(Class<?> cls, String str) {
        while (cls != null && cls != Object.class) {
            try {
                return cls.getDeclaredField(str);
            } catch (NoSuchFieldException e) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    private static Method findMethod(Class<?> cls, String str, Class<?>... clsArr) {
        while (cls != null && cls != Object.class) {
            try {
                return cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException e) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }
}
