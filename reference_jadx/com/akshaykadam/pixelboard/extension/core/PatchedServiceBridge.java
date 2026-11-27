package com.akshaykadam.pixelboard.extension.core;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public final class PatchedServiceBridge {

    public interface OnServiceBoundListener {
        void onServiceBound(Context context, Object obj);
    }

    private PatchedServiceBridge() {
    }

    public static void initialize(Context context) {
    }

    public static void registerOnServiceBoundListener(OnServiceBoundListener onServiceBoundListener) {
    }

    public static SharedPreferences remotePreferences(String str) {
        return null;
    }
}
