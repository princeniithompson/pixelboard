package com.akshaykadam.pixelboard.extension.advancedvoice;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class GboardOfflineSpeechLanguageFormatter {
    private GboardOfflineSpeechLanguageFormatter() {
    }

    public static List<String> format(List<String> list, Locale locale) {
        String displayName;
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        if (locale == null) {
            locale = Locale.getDefault();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : list) {
            if (str != null && !str.trim().isEmpty()) {
                Locale forLanguageTag = Locale.forLanguageTag(str.trim());
                if (!forLanguageTag.getLanguage().isEmpty() && !"und".equals(forLanguageTag.getLanguage()) && (displayName = forLanguageTag.getDisplayName(locale)) != null && !displayName.trim().isEmpty()) {
                    linkedHashSet.add(displayName.trim());
                }
            }
        }
        if (linkedHashSet.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(linkedHashSet);
        Collections.sort(arrayList, Collator.getInstance(locale));
        return Collections.unmodifiableList(arrayList);
    }
}
