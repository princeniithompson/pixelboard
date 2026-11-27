package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsProvider extends ContentProvider {
    public static final String AUTHORITY_SUFFIX = ".gboard_patches";
    private static final String TAG = "PixelBoard";

    public GboardPatchesSettingsProvider() {
        new ContentProvider();
        return;
    }

    public Bundle call(String p0, String p1, Bundle p2) {
        new Bundle();
        return new Bundle(..);
    }

    public int delete(Uri p0, String p1, String[] p2) {
        return 0;
    }

    public String getType(Uri p0) {
        return "application/vnd.android.package-archive";
    }

    public Uri insert(Uri p0, ContentValues p1) {
        return 0;
    }

    public boolean onCreate() {
        return 1;
    }

    public ParcelFileDescriptor openFile(Uri p0, String p1) {
        GboardPatchesSettingsProvider.getContext();
        if (if-eqz(GboardPatchesSettingsProvider.getContext(..))) goto L_1e;
        Context.getApplicationInfo();
        new File(sourceDir);
        new File(..).exists();
        if (if-eqz(File.exists(..))) goto L_1e;
        ParcelFileDescriptor.open(new File(..), 0x10000000);
        return ParcelFileDescriptor.open(..);
      L_1e:
        new FileNotFoundException("APK file not found");
        throw new FileNotFoundException(..);
    }

    public Cursor query(Uri p0, String[] p1, String p2, String[] p3, String p4) {
        return 0;
    }

    public int update(Uri p0, ContentValues p1, String p2, String[] p3) {
        return 0;
    }

}
