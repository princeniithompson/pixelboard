package com.akshaykadam.pixelboard.extension.settings;

public final class GboardSettingsText {
    private static final String LANGUAGE_ENGLISH = "en";

    private GboardSettingsText() {
        new Object();
        return;
    }

    private static Locale extractLocale(Context p0) {
        if (if-nez(p0)) goto L_7;
        Locale.getDefault();
        return Locale.getDefault(..);
      L_7:
        Locale.getDefault(..).getResources();
        if (if-nez(Context.getResources(..))) goto L_12;
        Locale.getDefault();
        return Locale.getDefault(..);
      L_12:
        Locale.getDefault(..).getResources();
        Context.getResources(..).getConfiguration();
        if (if-nez(Resources.getConfiguration(..))) goto L_22;
        Locale.getDefault();
        return Locale.getDefault(..);
      L_22:
        Locale.getDefault(..).getLocales();
        if (if-eqz(Configuration.getLocales(..))) goto L_44;
        Locale.getDefault(..).getLocales();
        Configuration.getLocales(..).isEmpty();
        if (if-nez(LocaleList.isEmpty(..))) goto L_44;
        Locale.getDefault(..).getLocales();
        Configuration.getLocales(..).get(0);
        if (if-eqz(LocaleList.get(..))) goto L_3f;
      L_3f:
        Locale.getDefault();
      L_43:
        return Locale.getDefault(..);
      L_44:
        if (if-eqz(locale)) goto L_49;
      L_49:
        Locale.getDefault();
      L_4d:
        return Locale.getDefault(..);
        Locale.getDefault();
        return Locale.getDefault(..);
    }

    public static String format(Context p0, int p1, Object[] p2) {
        GboardSettingsText.resolveStableText(p0, p1, p2);
        if (if-eqz(GboardSettingsText.resolveStableText(..))) goto L_7;
        return GboardSettingsText.resolveStableText(..);
      L_7:
        GboardSettingsText.requireContext(p0);
        Context.getString(p1, p2);
        return Context.getString(..);
    }

    private static String formatTemplate(String p0, String p1, Object[] p2) {
        if (if-nez(p1)) goto L_4;
        return 0;
      L_4:
        if (if-eqz(p2)) goto L_11;
        if (if-nez(0)) goto L_a;
      L_a:
        String.format(Locale.US, p1, p2);
        return String.format(..);
      L_11:
        return p1;
    }

    public static String get(Context p0, int p1) {
        GboardSettingsText.resolveStableText(p0, p1, 0);
        if (if-eqz(GboardSettingsText.resolveStableText(..))) goto L_a;
        return GboardSettingsText.resolveStableText(..);
      L_a:
        GboardSettingsText.requireContext(p0);
        Context.getString(p1);
        return Context.getString(..);
    }

    private static String normalizeLanguageTag(String p0) {
        if (if-eqz(p0)) goto L_38;
        p0.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_9;
      L_9:
        p0.toLowerCase(Locale.US);
        String.toLowerCase(..).trim();
        "id".equals(String.trim(..));
        if (if-eqz(String.equals(..))) goto L_1e;
        return "in";
      L_1e:
        "in".indexOf(45);
        if (if-lez(String.indexOf(..))) goto L_2b;
        "in".substring(0, String.indexOf(..));
      L_2b:
        String.substring(..).indexOf(95);
        if (if-lez(String.indexOf(..))) goto L_37;
        String.substring(..).substring(0, String.indexOf(..));
      L_37:
        return String.substring(..);
      L_38:
        return "en";
    }

    public static String quantity(Context p0, int p1, int p2) {
        GboardSettingsText.resolveStableQuantity(p0, p1, p2);
        if (if-eqz(GboardSettingsText.resolveStableQuantity(..))) goto L_7;
        return GboardSettingsText.resolveStableQuantity(..);
      L_7:
        GboardSettingsText.requireContext(p0);
        Context.getResources();
        Integer.valueOf(p2);
        Context.getResources(..).getQuantityString(p1, p2, v0);
        return Resources.getQuantityString(..);
    }

    private static Context requireContext(Context p0) {
        if (if-eqz(p0)) goto L_3;
        return p0;
      L_3:
        new IllegalStateException("Context required for Gboard settings text lookup.");
        throw new IllegalStateException(..);
    }

    private static String resolveLanguageTag(Context p0) {
        GboardSettingsText.extractLocale(p0);
        if (if-eqz(GboardSettingsText.extractLocale(..))) goto L_b;
        GboardSettingsText.extractLocale(..).getLanguage();
      L_b:
      L_c:
        GboardSettingsText.normalizeLanguageTag(0);
        return GboardSettingsText.normalizeLanguageTag(..);
    }

    private static String resolveStableQuantity(int p0, String p1, int p2) {
        GboardSettingsTextCatalog.quantityTemplate(p0, p1, p2);
        Integer.valueOf(p2);
        GboardSettingsText.formatTemplate(p1, GboardSettingsTextCatalog.quantityTemplate(..), v2);
        return GboardSettingsText.formatTemplate(..);
    }

    private static String resolveStableQuantity(Context p0, int p1, int p2) {
        GboardSettingsText.resolveLanguageTag(p0);
        GboardSettingsText.resolveStableQuantity(p1, GboardSettingsText.resolveLanguageTag(..), p2);
        return GboardSettingsText.resolveStableQuantity(..);
    }

    static String resolveStableQuantityForTesting(int p0, String p1, int p2) {
        GboardSettingsText.normalizeLanguageTag(p1);
        GboardSettingsText.resolveStableQuantity(p0, GboardSettingsText.normalizeLanguageTag(..), p2);
        return GboardSettingsText.resolveStableQuantity(..);
    }

    private static String resolveStableText(int p0, String p1, Object[] p2) {
        GboardSettingsTextCatalog.template(p0, p1);
        GboardSettingsText.formatTemplate(p1, GboardSettingsTextCatalog.template(..), p2);
        return GboardSettingsText.formatTemplate(..);
    }

    private static String resolveStableText(Context p0, int p1, Object[] p2) {
        GboardSettingsText.resolveLanguageTag(p0);
        GboardSettingsText.resolveStableText(p1, GboardSettingsText.resolveLanguageTag(..), p2);
        return GboardSettingsText.resolveStableText(..);
    }

    static String resolveStableTextForTesting(int p0, String p1, Object[] p2) {
        GboardSettingsText.normalizeLanguageTag(p1);
        GboardSettingsText.resolveStableText(p0, GboardSettingsText.normalizeLanguageTag(..), p2);
        return GboardSettingsText.resolveStableText(..);
    }

}
