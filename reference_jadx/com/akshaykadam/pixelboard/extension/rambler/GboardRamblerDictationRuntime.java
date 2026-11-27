package com.akshaykadam.pixelboard.extension.rambler;

import android.util.Log;
import android.view.inputmethod.EditorInfo;
import com.akshaykadam.pixelboard.extension.BuildConfig;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class GboardRamblerDictationRuntime {
    private static final String TAG = "PixelBoardDictation";

    private GboardRamblerDictationRuntime() {
    }

    public static void filterVoiceText(Object obj) {
        filterVoiceText(null, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0123 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0124 A[Catch: all -> 0x021c, TryCatch #4 {all -> 0x021c, blocks: (B:8:0x0117, B:11:0x0124, B:14:0x0130, B:15:0x0136, B:17:0x013c, B:20:0x0143, B:23:0x0150, B:26:0x015a, B:28:0x0167, B:30:0x0172, B:31:0x0176, B:34:0x0181, B:37:0x0193, B:39:0x019f, B:42:0x01a6, B:44:0x01ad, B:45:0x01b9, B:47:0x01bf, B:53:0x01ce, B:56:0x01d5, B:57:0x01db, B:59:0x01e1, B:64:0x01e5, B:66:0x01f2, B:70:0x01fe, B:73:0x0206, B:75:0x020c, B:77:0x0212, B:151:0x010b), top: B:150:0x010b }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ce A[Catch: all -> 0x021c, TryCatch #4 {all -> 0x021c, blocks: (B:8:0x0117, B:11:0x0124, B:14:0x0130, B:15:0x0136, B:17:0x013c, B:20:0x0143, B:23:0x0150, B:26:0x015a, B:28:0x0167, B:30:0x0172, B:31:0x0176, B:34:0x0181, B:37:0x0193, B:39:0x019f, B:42:0x01a6, B:44:0x01ad, B:45:0x01b9, B:47:0x01bf, B:53:0x01ce, B:56:0x01d5, B:57:0x01db, B:59:0x01e1, B:64:0x01e5, B:66:0x01f2, B:70:0x01fe, B:73:0x0206, B:75:0x020c, B:77:0x0212, B:151:0x010b), top: B:150:0x010b }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e5 A[Catch: all -> 0x021c, TryCatch #4 {all -> 0x021c, blocks: (B:8:0x0117, B:11:0x0124, B:14:0x0130, B:15:0x0136, B:17:0x013c, B:20:0x0143, B:23:0x0150, B:26:0x015a, B:28:0x0167, B:30:0x0172, B:31:0x0176, B:34:0x0181, B:37:0x0193, B:39:0x019f, B:42:0x01a6, B:44:0x01ad, B:45:0x01b9, B:47:0x01bf, B:53:0x01ce, B:56:0x01d5, B:57:0x01db, B:59:0x01e1, B:64:0x01e5, B:66:0x01f2, B:70:0x01fe, B:73:0x0206, B:75:0x020c, B:77:0x0212, B:151:0x010b), top: B:150:0x010b }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0180 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void filterVoiceText(Object obj, Object obj2) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Object invoke;
        Object invoke2;
        String str9;
        Object invoke3;
        Object invoke4;
        Object invoke5;
        Field findField;
        Field findField2;
        String str10;
        Field findField3;
        String str11;
        boolean z;
        if (obj2 != null) {
            boolean z2 = true;
            if (obj == null) {
                str6 = BuildConfig.VERSION_NAME;
                str4 = str6;
                str5 = str4;
            } else {
                try {
                    Field findField4 = findField(obj.getClass(), "i");
                    Object obj3 = findField4 != null ? findField4.get(obj) : null;
                    if (obj3 == null) {
                        str7 = BuildConfig.VERSION_NAME;
                        str8 = str7;
                        str3 = str8;
                    } else {
                        Method findMethod = findMethod(obj3.getClass(), "n", new Class[0]);
                        if (findMethod != null && (invoke5 = findMethod.invoke(obj3, new Object[0])) != null) {
                            str = invoke5.toString();
                        } else {
                            str = BuildConfig.VERSION_NAME;
                        }
                        try {
                            Method findMethod2 = findMethod(obj3.getClass(), "l", new Class[0]);
                            if (findMethod2 != null && (invoke4 = findMethod2.invoke(obj3, new Object[0])) != null) {
                                str9 = invoke4.toString();
                            } else {
                                str9 = BuildConfig.VERSION_NAME;
                            }
                            try {
                                Method findMethod3 = findMethod(obj3.getClass(), "m", new Class[0]);
                                if (findMethod3 != null && (invoke3 = findMethod3.invoke(obj3, new Object[0])) != null) {
                                    str3 = str9;
                                    str8 = str;
                                    str7 = invoke3.toString();
                                } else {
                                    str3 = str9;
                                    str8 = str;
                                    str7 = BuildConfig.VERSION_NAME;
                                }
                            } catch (Throwable th) {
                                th = th;
                                str3 = str9;
                                str2 = BuildConfig.VERSION_NAME;
                                try {
                                    Log.w(TAG, "Failed to retrieve surrounding text from extension", th);
                                    str4 = str2;
                                    str5 = str3;
                                    str6 = str;
                                    findField = findField(obj2.getClass(), "b");
                                    if (findField != null) {
                                    }
                                } catch (Throwable th2) {
                                    Log.w(TAG, "Failed to filter voice text transcript", th2);
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            str2 = BuildConfig.VERSION_NAME;
                            str3 = str2;
                            Log.w(TAG, "Failed to retrieve surrounding text from extension", th);
                            str4 = str2;
                            str5 = str3;
                            str6 = str;
                            findField = findField(obj2.getClass(), "b");
                            if (findField != null) {
                            }
                        }
                    }
                    try {
                        if (str8.isEmpty()) {
                            Method findMethod4 = findMethod(obj.getClass(), "v", new Class[0]);
                            Object invoke6 = findMethod4 != null ? findMethod4.invoke(obj, new Object[0]) : null;
                            if (invoke6 != null) {
                                Method findMethod5 = findMethod(invoke6.getClass(), "K", Integer.TYPE);
                                if (findMethod5 != null && (invoke2 = findMethod5.invoke(invoke6, 4000)) != null) {
                                    str8 = invoke2.toString();
                                }
                                Method findMethod6 = findMethod(invoke6.getClass(), "L", Integer.TYPE);
                                if (findMethod6 != null && str7.isEmpty() && (invoke = findMethod6.invoke(invoke6, 4000)) != null) {
                                    str7 = invoke.toString();
                                }
                            }
                        }
                        str4 = str7;
                        str5 = str3;
                        str6 = str8;
                    } catch (Throwable th4) {
                        th = th4;
                        String str12 = str8;
                        str2 = str7;
                        str = str12;
                        Log.w(TAG, "Failed to retrieve surrounding text from extension", th);
                        str4 = str2;
                        str5 = str3;
                        str6 = str;
                        findField = findField(obj2.getClass(), "b");
                        if (findField != null) {
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    str = BuildConfig.VERSION_NAME;
                    str2 = str;
                }
            }
            findField = findField(obj2.getClass(), "b");
            if (findField != null) {
                return;
            }
            findField.setAccessible(true);
            Object obj4 = findField.get(obj2);
            if (!(obj4 instanceof List)) {
                return;
            }
            Iterator it = ((List) obj4).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null && (findField2 = findField(next.getClass(), "j")) != null) {
                    findField2.setAccessible(z2);
                    Object obj5 = findField2.get(next);
                    if (obj5 != null) {
                        Field findField5 = findField(obj5.getClass(), "d");
                        if (findField5 != null) {
                            findField5.setAccessible(z2);
                            Object obj6 = findField5.get(obj5);
                            if (obj6 instanceof String) {
                                str10 = (String) obj6;
                                findField3 = findField(obj5.getClass(), "c");
                                if (findField3 == null) {
                                    findField3.setAccessible(z2);
                                    int i = findField3.getInt(obj5);
                                    Field findField6 = findField(next.getClass(), "c");
                                    if (findField6 != null) {
                                        findField6.setAccessible(z2);
                                        Object obj7 = findField6.get(next);
                                        if (!(obj7 instanceof String)) {
                                            str11 = BuildConfig.VERSION_NAME;
                                        } else {
                                            str11 = (String) obj7;
                                        }
                                        if (i == 4 && !str10.isEmpty()) {
                                            findField6.set(next, str10);
                                            findField3.setInt(obj5, 0);
                                            clearDiffField(obj5);
                                            str11 = str10;
                                            i = 0;
                                        }
                                        if (!isWordOrOfficeApp(obj) && !isErrantDictationDiff(obj5, str10, str6, str4, str5, i)) {
                                            z = false;
                                            Iterator it2 = it;
                                            if (!z) {
                                                clearDiffField(obj5);
                                                if (i != 0 && i != 5) {
                                                    findField3.setInt(obj5, 0);
                                                }
                                                if (!str10.isEmpty()) {
                                                    findField6.set(next, str10);
                                                }
                                            } else {
                                                Field findField7 = findField(obj5.getClass(), "e");
                                                if ((findField7 != null ? findField7.get(obj5) : null) == null && ((i == 0 || i == 5) && !str10.isEmpty() && (str11 == null || str11.isEmpty() || str11.equals(str6)))) {
                                                    findField6.set(next, str10);
                                                }
                                            }
                                            it = it2;
                                            z2 = true;
                                        }
                                        z = true;
                                        Iterator it22 = it;
                                        if (!z) {
                                        }
                                        it = it22;
                                        z2 = true;
                                    }
                                }
                            }
                        }
                        str10 = BuildConfig.VERSION_NAME;
                        findField3 = findField(obj5.getClass(), "c");
                        if (findField3 == null) {
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0122 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean isErrantDictationDiff(Object obj, String str, String str2, String str3, String str4, int i) {
        Field findField;
        String str5;
        String str6;
        String str7;
        String normalizeForComparison;
        String str8 = BuildConfig.VERSION_NAME;
        if (obj == null || (findField = findField(obj.getClass(), "e")) == null) {
            return false;
        }
        try {
            Object obj2 = findField.get(obj);
            if (obj2 == null) {
                return false;
            }
            if (str4 != null && !str4.trim().isEmpty()) {
                return false;
            }
            if (str3 != null && !str3.trim().isEmpty()) {
                return false;
            }
            try {
                Field findField2 = findField(obj2.getClass(), "c");
                if (findField2 != null && (findField2.get(obj2) instanceof String)) {
                    str5 = (String) findField2.get(obj2);
                } else {
                    str5 = BuildConfig.VERSION_NAME;
                }
                try {
                    Field findField3 = findField(obj2.getClass(), "d");
                    if (findField3 != null && (findField3.get(obj2) instanceof String)) {
                        str6 = (String) findField3.get(obj2);
                    } else {
                        str6 = BuildConfig.VERSION_NAME;
                    }
                    try {
                        Field findField4 = findField(obj2.getClass(), "e");
                        if (findField4 != null && (findField4.get(obj2) instanceof String)) {
                            str7 = (String) findField4.get(obj2);
                        } else {
                            str7 = BuildConfig.VERSION_NAME;
                        }
                    } catch (Throwable th) {
                        str7 = BuildConfig.VERSION_NAME;
                        if (str7 == null) {
                        }
                        if (str != null) {
                        }
                        if (!isEditCommand(str8)) {
                            String normalizeForComparison2 = normalizeForComparison(str);
                            normalizeForComparison = normalizeForComparison(str5);
                            if (!normalizeForComparison.isEmpty()) {
                                if (str2 != null) {
                                    String trim = str2.trim();
                                    if (!str6.isEmpty()) {
                                        return true;
                                    }
                                    return true;
                                }
                                if (str6.isEmpty()) {
                                }
                            }
                            return false;
                        }
                        return false;
                    }
                } catch (Throwable th2) {
                    str6 = BuildConfig.VERSION_NAME;
                }
            } catch (Throwable th3) {
                str5 = BuildConfig.VERSION_NAME;
                str6 = str5;
            }
            if ((str7 == null && !str7.trim().isEmpty()) || i == 1 || i == 2) {
                return false;
            }
            if (str != null) {
                str8 = str.trim().toLowerCase(Locale.ROOT);
            }
            if (!isEditCommand(str8) && !isRewriteCommand(str8) && !str5.isEmpty() && str5.length() >= 4) {
                String normalizeForComparison22 = normalizeForComparison(str);
                normalizeForComparison = normalizeForComparison(str5);
                if (!normalizeForComparison.isEmpty() && normalizeForComparison22.startsWith(normalizeForComparison)) {
                    if (str2 != null && !str2.isEmpty()) {
                        String trim2 = str2.trim();
                        if ((!str6.isEmpty() && trim2.endsWith(str6.trim())) || (str5 + str6).trim().equals(trim2)) {
                            return true;
                        }
                    }
                    if (str6.isEmpty()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th4) {
            return false;
        }
    }

    private static boolean isEditCommand(String str) {
        return str.startsWith("delete") || str.startsWith("clear") || str.startsWith("erase") || str.startsWith("remove") || str.startsWith("scratch that") || str.startsWith("undo") || str.startsWith("redo") || str.startsWith("revert") || str.startsWith("add ") || str.startsWith("insert ") || str.startsWith("put ") || str.startsWith("добавь") || str.startsWith("вставь") || str.startsWith("поставь") || str.startsWith("удали") || str.startsWith("стереть") || str.startsWith("очисти") || str.startsWith("отмени") || str.equals("delete") || str.equals("clear") || str.equals("undo") || str.equals("redo");
    }

    private static boolean isRewriteCommand(String str) {
        return str.startsWith("add ") || str.startsWith("insert ") || str.startsWith("put ") || str.startsWith("добавь") || str.startsWith("вставь") || str.startsWith("поставь") || str.startsWith("translate") || str.startsWith("переведи") || str.startsWith("traduire") || str.startsWith("traducir") || str.startsWith("übersetz") || str.startsWith("make it") || str.startsWith("make this") || str.startsWith("сделай") || str.startsWith("capitalize") || str.startsWith("uppercase") || str.startsWith("lowercase") || str.startsWith("all caps") || str.startsWith("fix grammar") || str.startsWith("fix spelling") || str.startsWith("proofread") || str.startsWith("check grammar") || str.startsWith("исправь ошибки") || str.startsWith("исправь грамматику") || str.startsWith("проверь грамматику") || str.startsWith("rewrite") || str.startsWith("rephrase") || str.startsWith("paraphrase") || str.startsWith("перефразируй") || str.startsWith("перепиши") || str.startsWith("replace ") || str.startsWith("change ") || str.startsWith("замени ") || str.startsWith("поменяй ");
    }

    private static void clearDiffField(Object obj) {
        try {
            Field findField = findField(obj.getClass(), "e");
            if (findField != null) {
                findField.setAccessible(true);
                findField.set(obj, null);
            }
            Field findField2 = findField(obj.getClass(), "b");
            if (findField2 != null) {
                findField2.setAccessible(true);
                findField2.setInt(obj, findField2.getInt(obj) & (-17));
            }
        } catch (Throwable th) {
        }
    }

    private static String normalizeForComparison(String str) {
        if (str == null) {
            return BuildConfig.VERSION_NAME;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char lowerCase = Character.toLowerCase(str.charAt(i));
            if (Character.isLetterOrDigit(lowerCase)) {
                sb.append(lowerCase);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074 A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:6:0x0005, B:8:0x0011, B:10:0x001d, B:13:0x002a, B:15:0x0032, B:17:0x003a, B:20:0x0074, B:22:0x0082, B:24:0x008a, B:30:0x0040, B:32:0x004e, B:34:0x0056, B:36:0x0064, B:38:0x006e), top: B:5:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004e A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:6:0x0005, B:8:0x0011, B:10:0x001d, B:13:0x002a, B:15:0x0032, B:17:0x003a, B:20:0x0074, B:22:0x0082, B:24:0x008a, B:30:0x0040, B:32:0x004e, B:34:0x0056, B:36:0x0064, B:38:0x006e), top: B:5:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:6:0x0005, B:8:0x0011, B:10:0x001d, B:13:0x002a, B:15:0x0032, B:17:0x003a, B:20:0x0074, B:22:0x0082, B:24:0x008a, B:30:0x0040, B:32:0x004e, B:34:0x0056, B:36:0x0064, B:38:0x006e), top: B:5:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean isWordOrOfficeApp(Object obj) {
        Field findField;
        Object obj2;
        String str;
        Method findMethod;
        Method findMethod2;
        Object invoke;
        if (obj == null) {
            return false;
        }
        try {
            findField = findField(obj.getClass(), "g");
            if (findField == null) {
                findField = findField(obj.getClass(), "m");
            }
            if (findField == null) {
                findField = findField(obj.getClass(), "N");
            }
            obj2 = null;
        } catch (Throwable th) {
        }
        if (findField != null) {
            Object obj3 = findField.get(obj);
            if (obj3 instanceof EditorInfo) {
                str = ((EditorInfo) obj3).packageName;
                if (str != null || str.isEmpty()) {
                    findMethod = findMethod(obj.getClass(), "v", new Class[0]);
                    if (findMethod != null) {
                        obj2 = findMethod.invoke(obj, new Object[0]);
                    }
                    if (obj2 != null && (findMethod2 = findMethod(obj2.getClass(), "l", new Class[0])) != null) {
                        invoke = findMethod2.invoke(obj2, new Object[0]);
                        if (invoke instanceof EditorInfo) {
                            str = ((EditorInfo) invoke).packageName;
                        }
                    }
                }
                if (str != null) {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    if (!lowerCase.contains("office.word") && !lowerCase.contains("officehub")) {
                        if (!lowerCase.startsWith("com.microsoft.office")) {
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        str = null;
        if (str != null) {
        }
        findMethod = findMethod(obj.getClass(), "v", new Class[0]);
        if (findMethod != null) {
        }
        if (obj2 != null) {
            invoke = findMethod2.invoke(obj2, new Object[0]);
            if (invoke instanceof EditorInfo) {
            }
        }
        if (str != null) {
        }
        return false;
    }

    private static Field findField(Class<?> cls, String str) {
        while (cls != null && cls != Object.class) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException e) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    private static Method findMethod(Class<?> cls, String str, Class<?>... clsArr) {
        while (cls != null && cls != Object.class) {
            try {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException e) {
                cls = cls.getSuperclass();
            }
        }
        return null;
    }
}
