package com.akshaykadam.pixelboard.extension.rambler;

public final class GboardRamblerDictationRuntime {
    private static final String TAG = "PixelBoardDictation";

    private GboardRamblerDictationRuntime() {
        new Object();
        return;
    }

    private static void clearDiffField(Object p0) {
        p0.getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "e");
        if (if-eqz(GboardRamblerDictationRuntime.findField(..))) goto L_14;
        Field.setAccessible(1);
        Field.set(p0, 0);
      L_14:
        p0.getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "b");
        if (if-eqz(GboardRamblerDictationRuntime.findField(..))) goto L_2c;
        Field.setAccessible(1);
        Field.getInt(p0);
        Field.setInt(p0, Field.getInt(..));
      L_2c:
      L_2e:
        return;
    }

    public static void filterVoiceText(Object p0) {
        GboardRamblerDictationRuntime.filterVoiceText(0, p0);
        return;
    }

    public static void filterVoiceText(Object p0, Object p1) {
        if (if-nez(p1)) goto L_b;
        return;
      L_b:
        if (if-eqz(p0)) goto L_114;
        p0.getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "i");
        if (if-eqz(GboardRamblerDictationRuntime.findField(..))) goto L_25;
        Field.get(p0);
      L_25:
      L_26:
        if (if-eqz(0)) goto L_8b;
        0.getClass();
        GboardRamblerDictationRuntime.findMethod(Object.getClass(..), "n", v11);
        if (if-eqz(GboardRamblerDictationRuntime.findMethod(..))) goto L_43;
        Method.invoke(0, "n");
        if (if-eqz(Method.invoke(..))) goto L_43;
        Method.invoke(..).toString();
      L_43:
      L_44:
        0.getClass();
        GboardRamblerDictationRuntime.findMethod(Object.getClass(..), "l", v12);
        if (if-eqz(GboardRamblerDictationRuntime.findMethod(..))) goto L_5f;
        Method.invoke(0, "l");
        if (if-eqz(Method.invoke(..))) goto L_5f;
        Method.invoke(..).toString();
      L_5f:
      L_60:
        0.getClass();
        GboardRamblerDictationRuntime.findMethod(Object.getClass(..), "m", v13);
        if (if-eqz(GboardRamblerDictationRuntime.findMethod(..))) goto L_7e;
        Method.invoke(0, "m");
        if (if-eqz(Method.invoke(..))) goto L_7e;
        Method.invoke(..).toString();
      L_7e:
      L_8b:
      L_8e:
        "".isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_fc;
        p0.getClass();
        GboardRamblerDictationRuntime.findMethod(Object.getClass(..), "v", v13);
        if (if-eqz(GboardRamblerDictationRuntime.findMethod(..))) goto L_a9;
        Method.invoke(p0, "v");
      L_a9:
      L_aa:
        if (if-eqz(0)) goto L_fc;
        0.getClass();
        GboardRamblerDictationRuntime.findMethod(Object.getClass(..), "K", v14);
        if (if-eqz(GboardRamblerDictationRuntime.findMethod(..))) goto L_d2;
        Integer.valueOf(4000);
        Method.invoke(0, v14);
        if (if-eqz(Method.invoke(..))) goto L_d2;
        Method.invoke(..).toString();
      L_d2:
        0.getClass();
        GboardRamblerDictationRuntime.findMethod(Object.getClass(..), "L", Integer.TYPE);
        if (if-eqz(GboardRamblerDictationRuntime.findMethod(..))) goto L_fc;
        "".isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_fc;
        Integer.valueOf(4000);
        Method.invoke(0, v13);
        if (if-eqz(Method.invoke(..))) goto L_fc;
        Method.invoke(..).toString();
      L_fc:
      L_10a:
      L_10b:
        Log.w("PixelBoardDictation", "Failed to retrieve surrounding text from extension", Method.invoke(..));
      L_114:
      L_117:
        p1.getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "b");
        if (if-nez(GboardRamblerDictationRuntime.findField(..))) goto L_124;
        return;
      L_124:
        Field.setAccessible(1);
        Field.get(p1);
        if (if-nez(p1)) goto L_130;
        return;
      L_130:
        Field.get(..).iterator();
      L_136:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_21b;
        List.iterator(..).next();
        if (if-nez(Iterator.next(..))) goto L_143;
      L_143:
        Iterator.next(..).getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "j");
        if (if-nez(GboardRamblerDictationRuntime.findField(..))) goto L_150;
      L_150:
        Field.setAccessible(1);
        Field.get(Iterator.next(..));
        if (if-nez(Field.get(..))) goto L_15a;
      L_15a:
        Field.get(..).getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "d");
        if (if-eqz(GboardRamblerDictationRuntime.findField(..))) goto L_175;
        Field.setAccessible(1);
        Field.get(Field.get(..));
        if (if-eqz("d")) goto L_175;
      L_175:
      L_176:
        Field.get(..).getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "c");
        if (if-nez(GboardRamblerDictationRuntime.findField(..))) goto L_181;
      L_181:
        Field.setAccessible(1);
        Field.getInt(Field.get(..));
        Iterator.next(..).getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "c");
        if (if-nez(GboardRamblerDictationRuntime.findField(..))) goto L_193;
      L_193:
        Field.setAccessible(1);
        Field.get(Iterator.next(..));
        if (if-eqz(0)) goto L_1a2;
      L_1a2:
      L_1a3:
        if (if-ne(Field.getInt(..), 4)) goto L_1b9;
        "".isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_1b9;
        Field.set(Iterator.next(..), "");
        Field.setInt(Field.get(..), 0);
        GboardRamblerDictationRuntime.clearDiffField(Field.get(..));
      L_1b9:
        GboardRamblerDictationRuntime.isWordOrOfficeApp(p0);
        if (if-nez(GboardRamblerDictationRuntime.isWordOrOfficeApp(..))) goto L_1c8;
        GboardRamblerDictationRuntime.isErrantDictationDiff(Field.get(..), "", "", "", "", 0);
        if (if-eqz(GboardRamblerDictationRuntime.isErrantDictationDiff(..))) goto L_1c6;
      L_1c6:
      L_1c8:
      L_1c9:
        if (if-eqz(1)) goto L_1e5;
        GboardRamblerDictationRuntime.clearDiffField(Field.get(..));
        if (if-eqz(0)) goto L_1da;
        if (if-eq(0, 5)) goto L_1da;
        Field.setInt(Field.get(..), 0);
      L_1da:
      L_1db:
        "".isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_215;
        Field.set(Iterator.next(..), "");
      L_1e5:
        Field.get(..).getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "e");
        if (if-eqz(GboardRamblerDictationRuntime.findField(..))) goto L_1f7;
        Field.get(Field.get(..));
      L_1f7:
      L_1f8:
        if (if-nez(0)) goto L_215;
        if (if-eqz(0)) goto L_1fe;
        if (if-ne(0, String.isEmpty(..))) goto L_215;
      L_1fe:
        "".isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_215;
        if (if-eqz("")) goto L_212;
        "".isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_212;
        "".equals("");
        if (if-eqz(String.equals(..))) goto L_215;
      L_212:
        Field.set(Iterator.next(..), "");
      L_215:
      L_21b:
        Log.w("PixelBoardDictation", "Failed to filter voice text transcript", List.iterator(..));
      L_222:
        return;
    }

    private static Field findField(Class p0, String p1) {
      L_1:
        if (if-eqz(p0)) goto L_16;
        if (if-eq(p0, Object.class)) goto L_16;
        p0.getDeclaredField(p1);
        Class.getDeclaredField(..).setAccessible(1);
        return Class.getDeclaredField(..);
        p0.getSuperclass();
      L_16:
        return 0;
    }

    private static Method findMethod(Class p0, String p1, Class[] p2) {
      L_1:
        if (if-eqz(p0)) goto L_16;
        if (if-eq(p0, Object.class)) goto L_16;
        p0.getDeclaredMethod(p1, p2);
        Class.getDeclaredMethod(..).setAccessible(1);
        return Class.getDeclaredMethod(..);
        p0.getSuperclass();
      L_16:
        return 0;
    }

    private static boolean isEditCommand(String p0) {
        p0.startsWith("delete");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("clear");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("erase");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("remove");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("scratch that");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("undo");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("redo");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("revert");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("add ");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("insert ");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("put ");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("добавь");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("вставь");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("поставь");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("удали");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("стереть");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("очисти");
        if (if-nez(String.startsWith(..))) goto L_ad;
        p0.startsWith("отмени");
        if (if-eqz(String.startsWith(..))) goto L_92;
      L_92:
        p0.equals("delete");
        if (if-nez(String.equals(..))) goto L_ac;
        p0.equals("clear");
        if (if-nez(String.equals(..))) goto L_ac;
        p0.equals("undo");
        if (if-nez(String.equals(..))) goto L_ac;
        p0.equals("redo");
        if (if-eqz(String.equals(..))) goto L_ab;
      L_ab:
      L_ac:
        return 0;
      L_ad:
        return 0;
    }

    private static boolean isErrantDictationDiff(Object p0, String p1, String p2, String p3, String p4, int p5) {
        if (if-nez(p0)) goto L_6;
        return 0;
      L_6:
        p0.getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "e");
        if (if-nez(GboardRamblerDictationRuntime.findField(..))) goto L_13;
        return 0;
      L_13:
        Field.get(p0);
        if (if-nez(Field.get(..))) goto L_1b;
        return 0;
      L_1b:
        if (if-eqz(p4)) goto L_28;
        p4.trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_28;
        return 0;
      L_28:
        if (if-eqz(p3)) goto L_35;
        p3.trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_35;
        return 0;
      L_35:
        Field.get(..).getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "c");
        if (if-eqz(GboardRamblerDictationRuntime.findField(..))) goto L_53;
        Field.get(Field.get(..));
        if (if-eqz(Field.get(..))) goto L_53;
        Field.get(Field.get(..));
      L_53:
      L_54:
        Field.get(..).getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "d");
        if (if-eqz(GboardRamblerDictationRuntime.findField(..))) goto L_6f;
        Field.get(Field.get(..));
        if (if-eqz(Field.get(..))) goto L_6f;
        Field.get(Field.get(..));
      L_6f:
      L_70:
        Field.get(..).getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "e");
        if (if-eqz(GboardRamblerDictationRuntime.findField(..))) goto L_89;
        Field.get(Field.get(..));
        if (if-eqz(Field.get(..))) goto L_89;
        Field.get(Field.get(..));
      L_89:
      L_8a:
      L_93:
      L_94:
        if (if-eqz("")) goto L_a1;
        "".trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_a1;
        return 0;
      L_a1:
        if (if-eq(p5, 1)) goto L_125;
        if (if-ne(p5, 2)) goto L_a9;
      L_a9:
        if (if-eqz(p1)) goto L_b5;
        p1.trim();
        String.trim(..).toLowerCase(Locale.ROOT);
      L_b5:
        GboardRamblerDictationRuntime.isEditCommand(String.toLowerCase(..));
        if (if-nez(GboardRamblerDictationRuntime.isEditCommand(..))) goto L_124;
        GboardRamblerDictationRuntime.isRewriteCommand(String.toLowerCase(..));
        if (if-eqz(GboardRamblerDictationRuntime.isRewriteCommand(..))) goto L_c2;
      L_c2:
        "".isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_123;
        "".length();
        if (if-lt(String.length(..), 4)) goto L_123;
        GboardRamblerDictationRuntime.normalizeForComparison(p1);
        GboardRamblerDictationRuntime.normalizeForComparison("");
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_123;
        String.startsWith(GboardRamblerDictationRuntime.normalizeForComparison(..));
        if (if-eqz(String.startsWith(..))) goto L_123;
        if (if-eqz(p2)) goto L_11c;
        p2.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_11c;
        p2.trim();
        "".isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_100;
        "".trim();
        String.trim(..).endsWith(String.trim(..));
        if (if-eqz(String.endsWith(..))) goto L_100;
        return 1;
      L_100:
        new StringBuilder();
        new StringBuilder(..).append("");
        StringBuilder.append(..).append("");
        StringBuilder.append(..).toString();
        StringBuilder.toString(..).trim();
        String.trim(..).equals(String.trim(..));
        if (if-eqz(String.equals(..))) goto L_11c;
        return 1;
      L_11c:
        "".isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_123;
        return 1;
      L_123:
        return 0;
      L_124:
        return 0;
      L_125:
        return 0;
        return 0;
    }

    private static boolean isRewriteCommand(String p0) {
        p0.startsWith("add ");
        if (if-nez(String.startsWith(..))) goto L_124;
        p0.startsWith("insert ");
        if (if-nez(String.startsWith(..))) goto L_124;
        p0.startsWith("put ");
        if (if-nez(String.startsWith(..))) goto L_124;
        p0.startsWith("добавь");
        if (if-nez(String.startsWith(..))) goto L_124;
        p0.startsWith("вставь");
        if (if-nez(String.startsWith(..))) goto L_124;
        p0.startsWith("поставь");
        if (if-eqz(String.startsWith(..))) goto L_33;
      L_33:
        p0.startsWith("translate");
        if (if-nez(String.startsWith(..))) goto L_123;
        p0.startsWith("переведи");
        if (if-nez(String.startsWith(..))) goto L_123;
        p0.startsWith("traduire");
        if (if-nez(String.startsWith(..))) goto L_123;
        p0.startsWith("traducir");
        if (if-nez(String.startsWith(..))) goto L_123;
        p0.startsWith("übersetz");
        if (if-eqz(String.startsWith(..))) goto L_5d;
      L_5d:
        p0.startsWith("make it");
        if (if-nez(String.startsWith(..))) goto L_122;
        p0.startsWith("make this");
        if (if-nez(String.startsWith(..))) goto L_122;
        p0.startsWith("сделай");
        if (if-eqz(String.startsWith(..))) goto L_77;
      L_77:
        p0.startsWith("capitalize");
        if (if-nez(String.startsWith(..))) goto L_121;
        p0.startsWith("uppercase");
        if (if-nez(String.startsWith(..))) goto L_121;
        p0.startsWith("lowercase");
        if (if-nez(String.startsWith(..))) goto L_121;
        p0.startsWith("all caps");
        if (if-eqz(String.startsWith(..))) goto L_99;
      L_99:
        p0.startsWith("fix grammar");
        if (if-nez(String.startsWith(..))) goto L_120;
        p0.startsWith("fix spelling");
        if (if-nez(String.startsWith(..))) goto L_120;
        p0.startsWith("proofread");
        if (if-nez(String.startsWith(..))) goto L_120;
        p0.startsWith("check grammar");
        if (if-nez(String.startsWith(..))) goto L_120;
        p0.startsWith("исправь ошибки");
        if (if-nez(String.startsWith(..))) goto L_120;
        p0.startsWith("исправь грамматику");
        if (if-nez(String.startsWith(..))) goto L_120;
        p0.startsWith("проверь грамматику");
        if (if-eqz(String.startsWith(..))) goto L_d2;
      L_d2:
        p0.startsWith("rewrite");
        if (if-nez(String.startsWith(..))) goto L_11f;
        p0.startsWith("rephrase");
        if (if-nez(String.startsWith(..))) goto L_11f;
        p0.startsWith("paraphrase");
        if (if-nez(String.startsWith(..))) goto L_11f;
        p0.startsWith("перефразируй");
        if (if-nez(String.startsWith(..))) goto L_11f;
        p0.startsWith("перепиши");
        if (if-eqz(String.startsWith(..))) goto L_fb;
      L_fb:
        p0.startsWith("replace ");
        if (if-nez(String.startsWith(..))) goto L_11e;
        p0.startsWith("change ");
        if (if-nez(String.startsWith(..))) goto L_11e;
        p0.startsWith("замени ");
        if (if-nez(String.startsWith(..))) goto L_11e;
        p0.startsWith("поменяй ");
        if (if-eqz(String.startsWith(..))) goto L_11c;
      L_11c:
        return 0;
      L_11e:
        return 1;
      L_11f:
        return 1;
      L_120:
        return 1;
      L_121:
        return 1;
      L_122:
        return 1;
      L_123:
        return 1;
      L_124:
        return 1;
    }

    private static boolean isWordOrOfficeApp(Object p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "g");
        if (if-nez(GboardRamblerDictationRuntime.findField(..))) goto L_1b;
        p0.getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "m");
      L_1b:
        if (if-nez(GboardRamblerDictationRuntime.findField(..))) goto L_27;
        p0.getClass();
        GboardRamblerDictationRuntime.findField(Object.getClass(..), "N");
      L_27:
        if (if-eqz(GboardRamblerDictationRuntime.findField(..))) goto L_37;
        Field.get(p0);
        if (if-eqz(v3)) goto L_37;
      L_37:
      L_38:
        if (if-eqz(0)) goto L_40;
        0.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_72;
      L_40:
        p0.getClass();
        GboardRamblerDictationRuntime.findMethod(Object.getClass(..), "v", v5);
        if (if-eqz(GboardRamblerDictationRuntime.findMethod(..))) goto L_54;
        Method.invoke(p0, 0);
      L_54:
        if (if-eqz(Method.invoke(..))) goto L_72;
        Method.invoke(..).getClass();
        GboardRamblerDictationRuntime.findMethod(Object.getClass(..), "l", "v");
        if (if-eqz(GboardRamblerDictationRuntime.findMethod(..))) goto L_72;
        Method.invoke(Method.invoke(..), "l");
        if (if-eqz(Method.invoke(..))) goto L_72;
      L_72:
        if (if-eqz(packageName)) goto L_94;
        packageName.toLowerCase(Locale.ROOT);
        String.toLowerCase(..).contains("office.word");
        if (if-nez(String.contains(..))) goto L_92;
        String.toLowerCase(..).contains("officehub");
        if (if-nez(String.contains(..))) goto L_92;
        String.toLowerCase(..).startsWith("com.microsoft.office");
        if (if-eqz(String.startsWith(..))) goto L_93;
      L_92:
      L_93:
        return 1;
      L_94:
      L_96:
        return 1;
    }

    private static String normalizeForComparison(String p0) {
        if (if-nez(p0)) goto L_5;
        return "";
      L_5:
        new StringBuilder();
      L_b:
        "".length();
        if (if-ge(0, String.length(..))) goto L_25;
        "".charAt(0);
        Character.toLowerCase(String.charAt(..));
        Character.isLetterOrDigit(Character.toLowerCase(..));
        if (if-eqz(Character.isLetterOrDigit(..))) goto L_22;
        new StringBuilder(..).append(Character.toLowerCase(..));
      L_22:
      L_25:
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

}
