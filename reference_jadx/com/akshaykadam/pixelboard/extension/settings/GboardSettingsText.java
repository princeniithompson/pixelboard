package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;

/* loaded from: classes.dex */
public final class GboardSettingsText {
    private static final String LANGUAGE_ENGLISH = "en";

    private GboardSettingsText() {
    }

    public static String get(Context context, int i) {
        String resolveStableText = resolveStableText(context, i, new Object[0]);
        if (resolveStableText != null) {
            return resolveStableText;
        }
        return requireContext(context).getString(i);
    }

    public static String format(Context context, int i, Object... objArr) {
        String resolveStableText = resolveStableText(context, i, objArr);
        if (resolveStableText != null) {
            return resolveStableText;
        }
        return requireContext(context).getString(i, objArr);
    }

    public static String quantity(Context context, int i, int i2) {
        String resolveStableQuantity = resolveStableQuantity(context, i, i2);
        if (resolveStableQuantity != null) {
            return resolveStableQuantity;
        }
        return requireContext(context).getResources().getQuantityString(i, i2, Integer.valueOf(i2));
    }

    static String resolveStableTextForTesting(int i, String str, Object... objArr) {
        return resolveStableText(i, normalizeLanguageTag(str), objArr);
    }

    static String resolveStableQuantityForTesting(int i, String str, int i2) {
        return resolveStableQuantity(i, normalizeLanguageTag(str), i2);
    }

    private static String resolveStableText(Context context, int i, Object... objArr) {
        return resolveStableText(i, resolveLanguageTag(context), objArr);
    }

    private static String resolveStableText(int i, String str, Object... objArr) {
        return formatTemplate(str, GboardSettingsTextCatalog.template(i, str), objArr);
    }

    private static String resolveStableQuantity(Context context, int i, int i2) {
        return resolveStableQuantity(i, resolveLanguageTag(context), i2);
    }

    private static String resolveStableQuantity(int i, String str, int i2) {
        return formatTemplate(str, GboardSettingsTextCatalog.quantityTemplate(i, str, i2), Integer.valueOf(i2));
    }

    private static String formatTemplate(String str, String str2, Object... objArr) {
        if (str2 == null) {
            return null;
        }
        if (objArr == null || objArr.length == 0) {
            return str2;
        }
        return String.format(Locale.US, str2, objArr);
    }

    private static String resolveLanguageTag(Context context) {
        Locale extractLocale = extractLocale(context);
        return normalizeLanguageTag(extractLocale != null ? extractLocale.getLanguage() : null);
    }

    private static Locale extractLocale(Context context) {
        if (context == null) {
            return Locale.getDefault();
        }
        try {
            if (context.getResources() == null) {
                return Locale.getDefault();
            }
            Configuration configuration = context.getResources().getConfiguration();
            if (configuration == null) {
                return Locale.getDefault();
            }
            if (configuration.getLocales() != null && !configuration.getLocales().isEmpty()) {
                Locale locale = configuration.getLocales().get(0);
                return locale != null ? locale : Locale.getDefault();
            }
            Locale locale2 = configuration.locale;
            return locale2 != null ? locale2 : Locale.getDefault();
        } catch (Throwable th) {
            return Locale.getDefault();
        }
    }

    private static String normalizeLanguageTag(String str) {
        if (str == null || str.isEmpty()) {
            return "en";
        }
        String trim = str.toLowerCase(Locale.US).trim();
        if ("id".equals(trim)) {
            return "in";
        }
        int indexOf = trim.indexOf(45);
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        int indexOf2 = trim.indexOf(95);
        if (indexOf2 > 0) {
            return trim.substring(0, indexOf2);
        }
        return trim;
    }

    private static Context requireContext(Context context) {
        if (context == null) {
            throw new IllegalStateException("Context required for Gboard settings text lookup.");
        }
        return context;
    }
}
