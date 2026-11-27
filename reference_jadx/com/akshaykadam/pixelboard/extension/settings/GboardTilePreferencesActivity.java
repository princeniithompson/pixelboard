package com.akshaykadam.pixelboard.extension.settings;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import java.util.ArrayList;
import kotlin.uuid.Uuid;

/* loaded from: classes.dex */
public final class GboardTilePreferencesActivity extends Activity {
    public static final String META_DATA_NAVIGATION_PATH = "com.akshaykadam.pixelboard.tile.NAVIGATION_PATH";
    public static final String PATH_SEPARATOR = ";";
    private static final String TAG = "GboardTileSettings";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            ArrayList<String> resolveNavigationPath = resolveNavigationPath(getIntent());
            if (!resolveNavigationPath.isEmpty()) {
                startActivity(new Intent(this, (Class<?>) GboardPatchesSettingsActivity.class).addFlags(335544320).putStringArrayListExtra(GboardPatchesSettingsActivity.EXTRA_NAVIGATION_PATH, resolveNavigationPath));
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    private ArrayList<String> resolveNavigationPath(Intent intent) throws PackageManager.NameNotFoundException {
        ComponentName componentName;
        ArrayList<String> arrayList = new ArrayList<>();
        String str = null;
        if (intent == null) {
            componentName = null;
        } else {
            componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.COMPONENT_NAME");
        }
        if (componentName == null || !getPackageName().equals(componentName.getPackageName())) {
            return arrayList;
        }
        ServiceInfo serviceInfo = getPackageManager().getServiceInfo(componentName, Uuid.SIZE_BITS);
        if (serviceInfo.metaData != null) {
            str = serviceInfo.metaData.getString(META_DATA_NAVIGATION_PATH);
        }
        if (str == null) {
            return arrayList;
        }
        for (String str2 : str.split(PATH_SEPARATOR, -1)) {
            String trim = str2.trim();
            if (!trim.isEmpty()) {
                arrayList.add(trim);
            }
        }
        return arrayList;
    }
}
