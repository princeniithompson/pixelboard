package com.akshaykadam.pixelboard.extension.clipboard;

import android.content.ClipboardManager;
import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class GboardClipboardSyncRuntime {
    private static final String TAG = "PixelBoardClipboard";
    private static volatile Method checkScreenshotMethod;
    private static volatile Field clipboardManagerField;
    private static volatile Field contentObserverField;
    private static volatile Field contextField;
    private static volatile Method screenshotObserverMethod;
    private static volatile Method syncMethod;

    private GboardClipboardSyncRuntime() {
    }

    public static void syncOnStartInputView(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            ensureClipboardManager(obj);
            ensureScreenshotObserver(obj);
            triggerScreenshotCheck(obj);
            if (obj instanceof ClipboardManager.OnPrimaryClipChangedListener) {
                ((ClipboardManager.OnPrimaryClipChangedListener) obj).onPrimaryClipChanged();
                return;
            }
            Method resolveSyncMethod = resolveSyncMethod(obj);
            if (resolveSyncMethod != null) {
                resolveSyncMethod.invoke(obj, new Object[0]);
            }
        } catch (Throwable th) {
            Log.w(TAG, "Failed to sync clipboard onStartInputView", th);
        }
    }

    private static void ensureScreenshotObserver(Object obj) {
        try {
            Method resolveScreenshotObserverMethod = resolveScreenshotObserverMethod(obj);
            if (resolveScreenshotObserverMethod != null) {
                resolveScreenshotObserverMethod.invoke(obj, Boolean.TRUE);
            }
        } catch (Throwable th) {
        }
    }

    private static void triggerScreenshotCheck(Object obj) {
        try {
            Field resolveContentObserverField = resolveContentObserverField(obj);
            if (resolveContentObserverField != null) {
                Object obj2 = resolveContentObserverField.get(obj);
                if (obj2 instanceof ContentObserver) {
                    try {
                        ((ContentObserver) obj2).dispatchChange(false, null);
                    } catch (Throwable th) {
                        ((ContentObserver) obj2).dispatchChange(false);
                    }
                }
            }
        } catch (Throwable th2) {
        }
        try {
            Method resolveCheckScreenshotMethod = resolveCheckScreenshotMethod(obj);
            if (resolveCheckScreenshotMethod != null) {
                resolveCheckScreenshotMethod.invoke(obj, new Object[0]);
            }
        } catch (Throwable th3) {
        }
    }

    private static void ensureClipboardManager(Object obj) {
        Field resolveContextField;
        Context context;
        ClipboardManager clipboardManager;
        try {
            Field resolveClipboardManagerField = resolveClipboardManagerField(obj);
            if (resolveClipboardManagerField != null && resolveClipboardManagerField.get(obj) == null && (resolveContextField = resolveContextField(obj)) != null && (context = (Context) resolveContextField.get(obj)) != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                resolveClipboardManagerField.set(obj, clipboardManager);
            }
        } catch (Throwable th) {
        }
    }

    private static Field resolveClipboardManagerField(Object obj) {
        if (clipboardManagerField == null) {
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Field field = declaredFields[i];
                if (!ClipboardManager.class.isAssignableFrom(field.getType())) {
                    i++;
                } else {
                    field.setAccessible(true);
                    clipboardManagerField = field;
                    break;
                }
            }
        }
        return clipboardManagerField;
    }

    private static Field resolveContextField(Object obj) {
        if (contextField == null) {
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Field field = declaredFields[i];
                if (!Context.class.isAssignableFrom(field.getType())) {
                    i++;
                } else {
                    field.setAccessible(true);
                    contextField = field;
                    break;
                }
            }
        }
        return contextField;
    }

    private static Method resolveSyncMethod(Object obj) {
        if (syncMethod == null) {
            try {
                Method declaredMethod = obj.getClass().getDeclaredMethod("f", new Class[0]);
                declaredMethod.setAccessible(true);
                syncMethod = declaredMethod;
            } catch (Throwable th) {
            }
        }
        return syncMethod;
    }

    private static Method resolveScreenshotObserverMethod(Object obj) {
        if (screenshotObserverMethod == null) {
            for (Class<?> cls = obj.getClass(); cls != null && cls != Object.class; cls = cls.getSuperclass()) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("q", Boolean.TYPE);
                    declaredMethod.setAccessible(true);
                    screenshotObserverMethod = declaredMethod;
                    return screenshotObserverMethod;
                } catch (NoSuchMethodException e) {
                }
            }
        }
        return screenshotObserverMethod;
    }

    private static Method resolveCheckScreenshotMethod(Object obj) {
        if (checkScreenshotMethod == null) {
            for (Class<?> cls = obj.getClass(); cls != null && cls != Object.class; cls = cls.getSuperclass()) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("r", new Class[0]);
                    declaredMethod.setAccessible(true);
                    checkScreenshotMethod = declaredMethod;
                    return checkScreenshotMethod;
                } catch (NoSuchMethodException e) {
                }
            }
        }
        return checkScreenshotMethod;
    }

    private static Field resolveContentObserverField(Object obj) {
        if (contentObserverField == null) {
            for (Class<?> cls = obj.getClass(); cls != null && cls != Object.class; cls = cls.getSuperclass()) {
                for (Field field : cls.getDeclaredFields()) {
                    if (ContentObserver.class.isAssignableFrom(field.getType())) {
                        field.setAccessible(true);
                        contentObserverField = field;
                        return contentObserverField;
                    }
                }
            }
        }
        return contentObserverField;
    }
}
