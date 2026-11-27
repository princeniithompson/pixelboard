package com.akshaykadam.pixelboard.extension.advancedvoice;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public final class GboardDictationPayloadDetector {
    private static final Pattern DICTATION_LIBRARY_ENTRY = Pattern.compile("^lib/[^/]+/libdictation_jni\\.so$");

    public enum Status {
        PRESENT,
        ABSENT,
        UNKNOWN
    }

    private GboardDictationPayloadDetector() {
    }

    public static Detection detect(Context context, List<String> list) {
        if (context == null || list == null || list.isEmpty()) {
            return Detection.unknown(null);
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return Detection.unknown(null);
        }
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                try {
                    return inspectPackageArchives(str, applicationArchivePaths(packageManager.getApplicationInfo(str, 0)));
                } catch (PackageManager.NameNotFoundException e) {
                } catch (Throwable th) {
                    return Detection.unknown(str);
                }
            }
        }
        return Detection.unknown(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005c, code lost:
    
        r0 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Detection inspectPackageArchives(String str, List<String> list) {
        ZipFile zipFile;
        Enumeration<? extends ZipEntry> entries;
        if (list == null || list.isEmpty()) {
            return Detection.unknown(str);
        }
        boolean z = false;
        boolean z2 = false;
        for (String str2 : list) {
            if (str2 == null || str2.isEmpty()) {
                z2 = true;
            } else {
                try {
                    zipFile = new ZipFile(str2);
                    try {
                        entries = zipFile.entries();
                    } finally {
                    }
                } catch (Throwable th) {
                }
                while (true) {
                    if (entries.hasMoreElements()) {
                        ZipEntry nextElement = entries.nextElement();
                        if (nextElement != null && DICTATION_LIBRARY_ENTRY.matcher(nextElement.getName()).matches()) {
                            Detection present = Detection.present(str);
                            zipFile.close();
                            return present;
                        }
                    } else {
                        try {
                            break;
                        } catch (Throwable th2) {
                            z = true;
                        }
                    }
                    z = true;
                    z2 = true;
                }
            }
        }
        return (!z || z2) ? Detection.unknown(str) : Detection.absent(str);
    }

    private static List<String> applicationArchivePaths(ApplicationInfo applicationInfo) {
        if (applicationInfo == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (applicationInfo.sourceDir != null && !applicationInfo.sourceDir.isEmpty()) {
            arrayList.add(applicationInfo.sourceDir);
        }
        if (applicationInfo.splitSourceDirs != null) {
            for (String str : applicationInfo.splitSourceDirs) {
                if (str != null && !str.isEmpty()) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public static final class Detection {
        private final String packageName;
        private final Status status;

        private Detection(Status status, String str) {
            this.status = status;
            this.packageName = str;
        }

        public Status getStatus() {
            return this.status;
        }

        public String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Detection present(String str) {
            return new Detection(Status.PRESENT, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Detection absent(String str) {
            return new Detection(Status.ABSENT, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Detection unknown(String str) {
            return new Detection(Status.UNKNOWN, str);
        }
    }
}
