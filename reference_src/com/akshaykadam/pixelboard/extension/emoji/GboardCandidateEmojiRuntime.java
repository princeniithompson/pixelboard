package com.akshaykadam.pixelboard.extension.emoji;

public final class GboardCandidateEmojiRuntime {
    private static Field candidateCapacityField;
    private static Field candidateSlotField;
    private static Field candidateTextField;

    static <clinit>() {
        candidateTextField = 0;
        candidateSlotField = 0;
        candidateCapacityField = 0;
        return;
    }

    private GboardCandidateEmojiRuntime() {
        new Object();
        return;
    }

    public static void adjustCandidatePaint(TextView p0, TextPaint p1) {
        if (if-eqz(p0)) goto L_1f;
        if (if-nez(p1)) goto L_5;
      L_5:
        p0.getText();
        GboardCandidateEmojiRuntime.containsEmoji(TextView.getText(..));
        if (if-eqz(GboardCandidateEmojiRuntime.containsEmoji(..))) goto L_1e;
        p1.getColor();
        p1.setColor(TextPaint.getColor(..));
        p1.setAlpha(255);
      L_1e:
        return;
      L_1f:
        return;
    }

    public static boolean containsEmoji(CharSequence p0) {
        if (if-eqz(p0)) goto L_30;
        p0.length();
        if (if-nez(CharSequence.length(..))) goto L_a;
      L_a:
        p0.length();
      L_f:
        if (if-ge(0, CharSequence.length(..))) goto L_2f;
        p0.charAt(0);
        Character.isSurrogate(CharSequence.charAt(..));
        if (if-eqz(Character.isSurrogate(..))) goto L_1d;
        return 1;
      L_1d:
        if (if-lt(CharSequence.charAt(..), 8252)) goto L_26;
        if (if-gt(CharSequence.charAt(..), 12953)) goto L_26;
        return 1;
      L_26:
        if (if-ne(CharSequence.charAt(..), 65039)) goto L_2c;
        return 1;
      L_2c:
      L_2f:
        return 0;
      L_30:
        return 0;
    }

    static int getCandidateSlot(Object p0) {
        if (if-nez(p0)) goto L_6;
        return -1;
      L_6:
        if (if-nez(GboardCandidateEmojiRuntime.candidateSlotField)) goto L_43;
        p0.getClass();
        Object.getClass(..).getDeclaredField("l");
        Class.getDeclaredField(..).setAccessible(1);
        candidateSlotField = Class.getDeclaredField(..);
        p0.getClass();
        Object.getClass(..).getDeclaredFields();
      L_24:
        if (if-ge(0, v4)) goto L_43;
        Field.getType();
        if (if-ne(Field.getType(..), Integer.TYPE)) goto L_40;
        Field.getName();
        Field.getName(..).equals("l");
        if (if-eqz(String.equals(..))) goto L_40;
        Field.setAccessible(1);
        candidateSlotField = v6;
      L_40:
      L_43:
        if (if-eqz(GboardCandidateEmojiRuntime.candidateSlotField)) goto L_4e;
        Field.getInt(p0);
        return Field.getInt(..);
      L_4e:
      L_50:
        return -1;
    }

    static CharSequence getCandidateText(Object p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        if (if-nez(GboardCandidateEmojiRuntime.candidateTextField)) goto L_3d;
        p0.getClass();
        Object.getClass(..).getDeclaredField("a");
        Class.getDeclaredField(..).setAccessible(1);
        candidateTextField = Class.getDeclaredField(..);
        p0.getClass();
        Object.getClass(..).getDeclaredFields();
      L_24:
        if (if-ge(0, "a")) goto L_3d;
        Field.getType();
        CharSequence.class.isAssignableFrom(Field.getType(..));
        if (if-eqz(Class.isAssignableFrom(..))) goto L_3a;
        Field.setAccessible(1);
        candidateTextField = v5;
      L_3a:
      L_3d:
        if (if-eqz(GboardCandidateEmojiRuntime.candidateTextField)) goto L_4e;
        Field.get(p0);
        if (if-eqz(GboardCandidateEmojiRuntime.candidateTextField)) goto L_4e;
        return Field.get(..);
      L_4e:
      L_50:
        return 0;
    }

    public static List reorderCandidatesForStrip(Object p0, List p1) {
        if (if-eqz(p1)) goto L_b4;
        p1.size();
        if (if-ge(List.size(..), 2)) goto L_b;
      L_b:
        GboardCandidateEmojiRuntime.resolveCandidateStripCapacity(p0);
        Math.max(1, GboardCandidateEmojiRuntime.resolveCandidateStripCapacity(..));
        new ArrayList();
        new ArrayList();
      L_21:
        p1.size();
        if (if-ge(0, List.size(..))) goto L_42;
        p1.get(0);
        if (if-nez(List.get(..))) goto L_2e;
      L_2e:
        GboardCandidateEmojiRuntime.getCandidateText(List.get(..));
        GboardCandidateEmojiRuntime.containsEmoji(GboardCandidateEmojiRuntime.getCandidateText(..));
        if (if-eqz(GboardCandidateEmojiRuntime.containsEmoji(..))) goto L_3c;
        new ArrayList(..).add(List.get(..));
      L_3c:
        new ArrayList(..).add(List.get(..));
      L_3f:
      L_42:
        new ArrayList(..).isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_b1;
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_4f;
      L_4f:
        p1.size();
        new ArrayList(List.size(..));
        new ArrayList(..).size();
        Math.min(List.size(..), Math.max(..));
      L_61:
        if (if-ge(0, Math.min(..))) goto L_6d;
        new ArrayList(..).get(0);
        new ArrayList(..).add(List.get(..));
      L_6d:
        new ArrayList(..).get(0);
        new ArrayList(..).add(List.get(..));
      L_75:
        new ArrayList(..).size();
        if (if-ge(Math.min(..), List.size(..))) goto L_85;
        new ArrayList(..).get(Math.min(..));
        new ArrayList(..).add(List.get(..));
      L_85:
      L_86:
        new ArrayList(..).size();
        if (if-ge(1, List.size(..))) goto L_96;
        new ArrayList(..).get(1);
        new ArrayList(..).add(List.get(..));
      L_96:
      L_97:
        new ArrayList(..).size();
        if (if-ge(0, List.size(..))) goto L_a7;
        new ArrayList(..).get(0);
        GboardCandidateEmojiRuntime.setCandidateSlot(List.get(..), 0);
      L_a7:
        p1.clear();
        p1.addAll(new ArrayList(..));
      L_b0:
        return new ArrayList(..);
      L_b1:
        return p1;
        return p1;
      L_b4:
        return p1;
    }

    public static void reorderCandidatesForStrip(Object p0, List p1) {
        GboardCandidateEmojiRuntime.reorderCandidatesForStrip(p0, p1);
        return;
    }

    private static int resolveCandidateStripCapacity(Object p0) {
        if (if-nez(p0)) goto L_6;
        return 3;
      L_6:
        if (if-nez(GboardCandidateEmojiRuntime.candidateCapacityField)) goto L_43;
        p0.getClass();
        Object.getClass(..).getDeclaredField("d");
        Class.getDeclaredField(..).setAccessible(1);
        candidateCapacityField = Class.getDeclaredField(..);
        p0.getClass();
        Object.getClass(..).getDeclaredFields();
      L_24:
        if (if-ge(0, v4)) goto L_43;
        Field.getType();
        if (if-ne(Field.getType(..), Integer.TYPE)) goto L_40;
        Field.getName();
        Field.getName(..).equals("d");
        if (if-eqz(String.equals(..))) goto L_40;
        Field.setAccessible(1);
        candidateCapacityField = v6;
      L_40:
      L_43:
        if (if-eqz(GboardCandidateEmojiRuntime.candidateCapacityField)) goto L_50;
        Field.getInt(p0);
        if (if-lez(Field.getInt(..))) goto L_50;
        return Field.getInt(..);
      L_50:
      L_52:
        return 3;
    }

    static void setCandidateSlot(Object p0, int p1) {
        if (if-nez(p0)) goto L_5;
        return;
      L_5:
        if (if-nez(GboardCandidateEmojiRuntime.candidateSlotField)) goto L_42;
        p0.getClass();
        Object.getClass(..).getDeclaredField("l");
        Class.getDeclaredField(..).setAccessible(1);
        candidateSlotField = Class.getDeclaredField(..);
        p0.getClass();
        Object.getClass(..).getDeclaredFields();
      L_23:
        if (if-ge(0, v3)) goto L_42;
        Field.getType();
        if (if-ne(Field.getType(..), Integer.TYPE)) goto L_3f;
        Field.getName();
        Field.getName(..).equals("l");
        if (if-eqz(String.equals(..))) goto L_3f;
        Field.setAccessible(1);
        candidateSlotField = v5;
      L_3f:
      L_42:
        if (if-eqz(GboardCandidateEmojiRuntime.candidateSlotField)) goto L_4b;
        Field.setInt(p0, p1);
      L_4b:
      L_4d:
        return;
    }

}
