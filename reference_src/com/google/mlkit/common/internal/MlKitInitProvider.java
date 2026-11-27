package com.google.mlkit.common.internal;

public class MlKitInitProvider extends ContentProvider {
    public MlKitInitProvider() {
        new ContentProvider();
        return;
    }

    public final void attachInfo(Context p0, ProviderInfo p1) {
        authority.equals("com.google.mlkit.common.mlkitinitprovider");
        if (if-nez(String.equals(..))) goto L_e;
        ContentProvider.attachInfo(p0, p1);
        return;
      L_e:
        new IllegalStateException("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.");
        throw new IllegalStateException(..);
    }

    public final int delete(Uri p0, String p1, String[] p2) {
        return 0;
    }

    public final String getType(Uri p0) {
        return 0;
    }

    public final Uri insert(Uri p0, ContentValues p1) {
        return 0;
    }

    public final boolean onCreate() {
        MlKitInitProvider.getContext();
        if (if-nez(MlKitInitProvider.getContext(..))) goto L_f;
        Log.i("MlKitInitProvider", "No context available. Manually call MlKit.initialize(), otherwise ML Kit will not be functional.");
      L_f:
        zey.e("MlKitInitProvider");
      L_18:
        return 0;
      L_19:
        throw "MlKitInitProvider";
    }

    public final Cursor query(Uri p0, String[] p1, String p2, String[] p3, String p4) {
        return 0;
    }

    public final int update(Uri p0, ContentValues p1, String p2, String[] p3) {
        return 0;
    }

}
