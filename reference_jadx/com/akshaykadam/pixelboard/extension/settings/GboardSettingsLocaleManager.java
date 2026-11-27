package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class GboardSettingsLocaleManager {
    public static final String LANGUAGE_ENGLISH = "en";
    public static final String LANGUAGE_SYSTEM = "system";

    private GboardSettingsLocaleManager() {
    }

    public static String readLanguagePreference(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return "system";
        }
        return normalizePreferenceValue(sharedPreferences.getString(GboardPatchesSettings.PREF_KEY_SETTINGS_UI_LANGUAGE, "system"));
    }

    public static void writeLanguagePreference(Context context, String str) {
        if (context == null) {
            return;
        }
        GboardPatchesSettings.preferences(context).edit().putString(GboardPatchesSettings.PREF_KEY_SETTINGS_UI_LANGUAGE, normalizePreferenceValue(str)).apply();
    }

    public static String resolveEffectiveLanguageTag(String str, Locale locale) {
        String language;
        String normalizePreferenceValue = normalizePreferenceValue(str);
        if (LANGUAGE_ENGLISH.equals(normalizePreferenceValue)) {
            return normalizePreferenceValue;
        }
        if (locale == null || (language = locale.getLanguage()) == null || language.isEmpty()) {
            return LANGUAGE_ENGLISH;
        }
        if ("id".equalsIgnoreCase(language)) {
            return "in";
        }
        return language.toLowerCase(Locale.US);
    }

    public static Context wrapContext(Context context) {
        if (context == null) {
            return null;
        }
        try {
            Locale locale = toLocale(resolveEffectiveLanguageTag(readLanguagePreference(GboardPatchesSettings.preferences(context)), extractDeviceLocale(context)));
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(locale);
            configuration.setLocales(new LocaleList(locale));
            return context.createConfigurationContext(configuration);
        } catch (Throwable th) {
            return context;
        }
    }

    private static Locale extractDeviceLocale(Context context) {
        if (context == null || context.getResources() == null) {
            return Locale.getDefault();
        }
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration == null) {
            return Locale.getDefault();
        }
        if (configuration.getLocales() != null && !configuration.getLocales().isEmpty()) {
            return configuration.getLocales().get(0);
        }
        Locale locale = configuration.locale;
        return locale != null ? locale : Locale.getDefault();
    }

    private static Locale toLocale(String str) {
        if (str == null || str.isEmpty() || LANGUAGE_ENGLISH.equals(str)) {
            return Locale.ENGLISH;
        }
        return new Locale(str);
    }

    private static String normalizePreferenceValue(String str) {
        if (LANGUAGE_ENGLISH.equals(str)) {
            return LANGUAGE_ENGLISH;
        }
        return "system";
    }
}
