package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardOfflineSpeechLanguageFormatter {
    private GboardOfflineSpeechLanguageFormatter() {
        new Object();
        return;
    }

    public static List format(List p0, Locale p1) {
        if (if-eqz(p0)) goto L_85;
        p0.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_a;
      L_a:
        if (if-nez(p1)) goto L_10;
        Locale.getDefault();
      L_10:
        new LinkedHashSet();
        p0.iterator();
      L_19:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_69;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_19;
        Iterator.next(..).trim();
        String.trim(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_32;
      L_32:
        Iterator.next(..).trim();
        Locale.forLanguageTag(String.trim(..));
        Locale.forLanguageTag(..).getLanguage();
        Locale.getLanguage(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_19;
        Locale.forLanguageTag(..).getLanguage();
        "und".equals(Locale.getLanguage(..));
        if (if-eqz(String.equals(..))) goto L_51;
      L_51:
        Locale.forLanguageTag(..).getDisplayName(Locale.getDefault(..));
        if (if-eqz(Locale.getDisplayName(..))) goto L_68;
        Locale.getDisplayName(..).trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_68;
        Locale.getDisplayName(..).trim();
        new LinkedHashSet(..).add(String.trim(..));
      L_68:
      L_69:
        new LinkedHashSet(..).isEmpty();
        if (if-eqz(Set.isEmpty(..))) goto L_74;
        Collections.emptyList();
        return Collections.emptyList(..);
      L_74:
        new ArrayList(new LinkedHashSet(..));
        Collator.getInstance(Locale.getDefault(..));
        Collections.sort(new ArrayList(..), Collator.getInstance(..));
        Collections.unmodifiableList(new ArrayList(..));
        return Collections.unmodifiableList(..);
      L_85:
        Collections.emptyList();
        return Collections.emptyList(..);
    }

}
