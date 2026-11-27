package com.akshaykadam.pixelboard.extension.settings;

public final class GboardTilePreferencesActivity extends Activity {
    public static final String META_DATA_NAVIGATION_PATH = "com.akshaykadam.pixelboard.tile.NAVIGATION_PATH";
    public static final String PATH_SEPARATOR = ";";
    private static final String TAG = "GboardTileSettings";

    public GboardTilePreferencesActivity() {
        new Activity();
        return;
    }

    private ArrayList resolveNavigationPath(Intent p0) {
        new ArrayList();
        if (if-nez(p0)) goto L_a;
      L_a:
        0.getParcelableExtra("android.intent.extra.COMPONENT_NAME");
      L_12:
        if (if-eqz(Intent.getParcelableExtra(..))) goto L_5b;
        GboardTilePreferencesActivity.getPackageName();
        Intent.getParcelableExtra(..).getPackageName();
        String.equals(ComponentName.getPackageName(..));
        if (if-nez(String.equals(..))) goto L_23;
      L_23:
        GboardTilePreferencesActivity.getPackageManager();
        PackageManager.getServiceInfo(Intent.getParcelableExtra(..), 128);
        if (if-nez(metaData)) goto L_32;
      L_32:
        metaData.getString("com.akshaykadam.pixelboard.tile.NAVIGATION_PATH");
      L_3a:
        if (if-nez(Bundle.getString(..))) goto L_3d;
        return new ArrayList(..);
      L_3d:
        Bundle.getString(..).split(";", -1);
      L_46:
        if (if-ge(0, Bundle.getString(..))) goto L_5a;
        128.trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_57;
        new ArrayList(..).add(String.trim(..));
      L_57:
      L_5a:
        return new ArrayList(..);
      L_5b:
        return new ArrayList(..);
    }

    protected void onCreate(Bundle p0) {
        Activity.onCreate(p0);
        GboardTilePreferencesActivity.getIntent();
        GboardTilePreferencesActivity.resolveNavigationPath(GboardTilePreferencesActivity.getIntent(..));
        ArrayList.isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_27;
        new Intent(this, GboardPatchesSettingsActivity.class);
        new Intent(..).addFlags(0x14000000);
        Intent.addFlags(..).putStringArrayListExtra("com.akshaykadam.pixelboard.extension.extra.PATCHES_NAVIGATION_PATH", GboardTilePreferencesActivity.resolveNavigationPath(..));
        GboardTilePreferencesActivity.startActivity(Intent.putStringArrayListExtra(..));
      L_27:
        GboardTilePreferencesActivity.finish();
        Log.w("GboardTileSettings", "Failed to dispatch tile preferences", Intent.putStringArrayListExtra(..));
      L_34:
        return;
        GboardTilePreferencesActivity.finish();
        throw Intent.putStringArrayListExtra(..);
    }

}
