package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
final class GboardPatchesNavigationPath {
    private GboardPatchesNavigationPath() {
    }

    static ArrayList<String> capture(List<GboardPatchesSettingsContract.Feature> list, GboardPatchesSettingsContract.Feature feature) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (feature == null) {
            return arrayList;
        }
        if (list != null) {
            for (GboardPatchesSettingsContract.Feature feature2 : list) {
                if (feature2 != null) {
                    arrayList.add(feature2.getClass().getName());
                }
            }
        }
        arrayList.add(feature.getClass().getName());
        return arrayList;
    }

    static List<GboardPatchesSettingsContract.Feature> resolve(Context context, List<GboardPatchesSettingsContract.Feature> list, List<String> list2) {
        if (list2 == null || list2.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            GboardPatchesSettingsContract.Feature findAvailable = findAvailable(context, list, it.next());
            if (findAvailable == null) {
                return Collections.emptyList();
            }
            arrayList.add(findAvailable);
            try {
                list = findAvailable.getNavigationChildren();
            } catch (Throwable th) {
                return Collections.emptyList();
            }
        }
        return arrayList;
    }

    private static GboardPatchesSettingsContract.Feature findAvailable(Context context, List<GboardPatchesSettingsContract.Feature> list, String str) {
        if (str == null || list == null) {
            return null;
        }
        for (GboardPatchesSettingsContract.Feature feature : list) {
            if (feature != null && str.equals(feature.getClass().getName())) {
                try {
                    if (feature.isAvailable(context)) {
                        return feature;
                    }
                    return null;
                } catch (Throwable th) {
                    return null;
                }
            }
        }
        return null;
    }
}
