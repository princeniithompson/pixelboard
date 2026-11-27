package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.util.Log;
import com.akshaykadam.pixelboard.extension.keyboard.GboardAiVoiceSettingsGroupFeature;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract;
import com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class GboardPatchesSettingsFeatureRegistry {
    private static final String TAG = "PixelBoard";

    private GboardPatchesSettingsFeatureRegistry() {
    }

    public static List<GboardPatchesSettingsContract.Feature> features(Context context) {
        ArrayList arrayList = new ArrayList();
        addIfAvailable(context, arrayList, new GboardAiVoiceSettingsGroupFeature(context));
        addIfAvailable(context, arrayList, new PixelBoardUpdateFeature(context));
        return Collections.unmodifiableList(arrayList);
    }

    private static void addIfAvailable(Context context, List<GboardPatchesSettingsContract.Feature> list, GboardPatchesSettingsContract.Feature feature) {
        try {
            if (feature.isAvailable(context)) {
                list.add(feature);
            }
        } catch (Throwable th) {
            Log.w(TAG, "Failed to evaluate feature availability: " + feature.getClass().getName(), th);
        }
    }
}
