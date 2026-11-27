package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import kotlin.uuid.Uuid;

/* loaded from: classes.dex */
public final class GboardPatchesFeatureAvailability {
    public static final String FEATURE_ADVANCED_VOICE_TYPING = "com.akshaykadam.pixelboard.feature.advanced_voice_typing";
    public static final String FEATURE_AI_WRITING_TOOLS = "com.akshaykadam.pixelboard.feature.ai_writing_tools";
    private static final String TAG = "GboardPatches";

    private GboardPatchesFeatureAvailability() {
    }

    public static boolean hasFeature(Context context, String str) {
        if (context == null || str == null || str.isEmpty()) {
            return false;
        }
        return hasAnyFeature(context, str);
    }

    public static boolean hasAnyFeature(Context context, String... strArr) {
        Bundle bundle;
        if (context == null || strArr == null || strArr.length == 0) {
            return false;
        }
        for (String str : strArr) {
            if (str == null || str.isEmpty()) {
                return false;
            }
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (bundle = packageManager.getApplicationInfo(context.getPackageName(), Uuid.SIZE_BITS).metaData) == null) {
                return false;
            }
            for (String str2 : strArr) {
                if (bundle.getBoolean(str2, false)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            try {
                Log.w(TAG, "Failed to resolve feature marker: " + describeFeatures(strArr), th);
            } catch (Throwable th2) {
            }
            return false;
        }
    }

    private static String describeFeatures(String[] strArr) {
        if (strArr.length == 1) {
            return strArr[0];
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(strArr[i]);
        }
        return sb.toString();
    }
}
