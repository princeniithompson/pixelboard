package com.akshaykadam.pixelboard.extension.advancedvoice;

import android.content.Context;
import android.content.pm.PackageManager;

/* loaded from: classes.dex */
public final class GboardSpeechServicesDetector {
    public static final String PACKAGE_NAME = "com.google.android.tts";

    public enum Status {
        PRESENT,
        ABSENT,
        UNKNOWN
    }

    private GboardSpeechServicesDetector() {
    }

    public static Status detect(Context context) {
        if (context == null) {
            return Status.UNKNOWN;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return Status.UNKNOWN;
            }
            packageManager.getApplicationInfo(PACKAGE_NAME, 0);
            return Status.PRESENT;
        } catch (PackageManager.NameNotFoundException e) {
            return Status.ABSENT;
        } catch (Throwable th) {
            return Status.UNKNOWN;
        }
    }
}
