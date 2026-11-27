package com.akshaykadam.pixelboard.extension.emoji;

import android.text.TextPaint;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinVersion;

/* loaded from: classes.dex */
public final class GboardCandidateEmojiRuntime {
    private static volatile Field candidateTextField = null;
    private static volatile Field candidateSlotField = null;
    private static volatile Field candidateCapacityField = null;

    /* renamed from: reorderCandidatesForStrip, reason: collision with other method in class */
    public static void m35979reorderCandidatesForStrip(Object obj, List list) {
        reorderCandidatesForStrip(obj, (List<?>) list);
    }

    private GboardCandidateEmojiRuntime() {
    }

    public static boolean containsEmoji(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            char charAt = charSequence.charAt(i);
            if (Character.isSurrogate(charAt)) {
                return true;
            }
            if ((charAt >= 8252 && charAt <= 12953) || charAt == 65039) {
                return true;
            }
        }
        return false;
    }

    public static void adjustCandidatePaint(TextView textView, TextPaint textPaint) {
        if (textView != null && textPaint != null && containsEmoji(textView.getText())) {
            textPaint.setColor(textPaint.getColor() | (-16777216));
            textPaint.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        }
    }

    public static List<?> reorderCandidatesForStrip(Object obj, List<?> list) {
        if (list == null || list.size() < 2) {
            return list;
        }
        try {
            int max = Math.max(1, resolveCandidateStripCapacity(obj) - 1);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                Object obj2 = list.get(i);
                if (obj2 != null) {
                    if (containsEmoji(getCandidateText(obj2))) {
                        arrayList2.add(obj2);
                    } else {
                        arrayList.add(obj2);
                    }
                }
            }
            if (!arrayList2.isEmpty() && !arrayList.isEmpty()) {
                ArrayList arrayList3 = new ArrayList(list.size());
                int min = Math.min(arrayList.size(), max);
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList3.add(arrayList.get(i2));
                }
                arrayList3.add(arrayList2.get(0));
                while (min < arrayList.size()) {
                    arrayList3.add(arrayList.get(min));
                    min++;
                }
                for (int i3 = 1; i3 < arrayList2.size(); i3++) {
                    arrayList3.add(arrayList2.get(i3));
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    setCandidateSlot(arrayList3.get(i4), i4);
                }
                try {
                    list.clear();
                    list.addAll(arrayList3);
                } catch (Throwable th) {
                }
                return arrayList3;
            }
            return list;
        } catch (Throwable th2) {
            return list;
        }
    }

    private static int resolveCandidateStripCapacity(Object obj) {
        if (obj == null) {
            return 3;
        }
        try {
            if (candidateCapacityField == null) {
                try {
                    Field declaredField = obj.getClass().getDeclaredField("d");
                    declaredField.setAccessible(true);
                    candidateCapacityField = declaredField;
                } catch (NoSuchFieldException e) {
                    Field[] declaredFields = obj.getClass().getDeclaredFields();
                    int length = declaredFields.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        Field field = declaredFields[i];
                        if (field.getType() != Integer.TYPE || !field.getName().equals("d")) {
                            i++;
                        } else {
                            field.setAccessible(true);
                            candidateCapacityField = field;
                            break;
                        }
                    }
                }
            }
            if (candidateCapacityField != null) {
                int i2 = candidateCapacityField.getInt(obj);
                if (i2 > 0) {
                    return i2;
                }
            }
        } catch (Throwable th) {
        }
        return 3;
    }

    static CharSequence getCandidateText(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            if (candidateTextField == null) {
                try {
                    Field declaredField = obj.getClass().getDeclaredField("a");
                    declaredField.setAccessible(true);
                    candidateTextField = declaredField;
                } catch (NoSuchFieldException e) {
                    Field[] declaredFields = obj.getClass().getDeclaredFields();
                    int length = declaredFields.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        Field field = declaredFields[i];
                        if (!CharSequence.class.isAssignableFrom(field.getType())) {
                            i++;
                        } else {
                            field.setAccessible(true);
                            candidateTextField = field;
                            break;
                        }
                    }
                }
            }
            if (candidateTextField != null) {
                Object obj2 = candidateTextField.get(obj);
                if (obj2 instanceof CharSequence) {
                    return (CharSequence) obj2;
                }
            }
        } catch (Throwable th) {
        }
        return null;
    }

    static void setCandidateSlot(Object obj, int i) {
        if (obj == null) {
            return;
        }
        try {
            if (candidateSlotField == null) {
                try {
                    Field declaredField = obj.getClass().getDeclaredField("l");
                    declaredField.setAccessible(true);
                    candidateSlotField = declaredField;
                } catch (NoSuchFieldException e) {
                    Field[] declaredFields = obj.getClass().getDeclaredFields();
                    int length = declaredFields.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        Field field = declaredFields[i2];
                        if (field.getType() != Integer.TYPE || !field.getName().equals("l")) {
                            i2++;
                        } else {
                            field.setAccessible(true);
                            candidateSlotField = field;
                            break;
                        }
                    }
                }
            }
            if (candidateSlotField != null) {
                candidateSlotField.setInt(obj, i);
            }
        } catch (Throwable th) {
        }
    }

    static int getCandidateSlot(Object obj) {
        if (obj == null) {
            return -1;
        }
        try {
            if (candidateSlotField == null) {
                try {
                    Field declaredField = obj.getClass().getDeclaredField("l");
                    declaredField.setAccessible(true);
                    candidateSlotField = declaredField;
                } catch (NoSuchFieldException e) {
                    Field[] declaredFields = obj.getClass().getDeclaredFields();
                    int length = declaredFields.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        Field field = declaredFields[i];
                        if (field.getType() != Integer.TYPE || !field.getName().equals("l")) {
                            i++;
                        } else {
                            field.setAccessible(true);
                            candidateSlotField = field;
                            break;
                        }
                    }
                }
            }
            if (candidateSlotField != null) {
                return candidateSlotField.getInt(obj);
            }
        } catch (Throwable th) {
        }
        return -1;
    }
}
