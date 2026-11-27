package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesFeatureAvailability {
    public static final String FEATURE_ADVANCED_VOICE_TYPING = "com.akshaykadam.pixelboard.feature.advanced_voice_typing";
    public static final String FEATURE_AI_WRITING_TOOLS = "com.akshaykadam.pixelboard.feature.ai_writing_tools";
    private static final String TAG = "GboardPatches";

    private GboardPatchesFeatureAvailability() {
        new Object();
        return;
    }

    private static String describeFeatures(String[] p0) {
        if (if-ne(v0, 1)) goto L_8;
        return p0;
      L_8:
        new StringBuilder();
      L_e:
        if (if-ge(0, 1)) goto L_20;
        if (if-lez(0)) goto L_18;
        new StringBuilder(..).append(", ");
      L_18:
        new StringBuilder(..).append(", ");
      L_20:
        new StringBuilder(..).toString();
        return StringBuilder.toString(..);
    }

    public static boolean hasAnyFeature(Context p0, String[] p1) {
        if (if-eqz(p0)) goto L_6c;
        if (if-eqz(p1)) goto L_6c;
        if (if-nez(v1)) goto L_9;
      L_9:
      L_b:
        if (if-ge(0, v1)) goto L_1c;
        if (if-eqz(v3)) goto L_1b;
        String.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_18;
      L_18:
      L_1b:
        return 0;
      L_1c:
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_23;
      L_23:
        Context.getApplicationContext(..).getPackageManager();
        if (if-nez(Context.getPackageManager(..))) goto L_2a;
        return 0;
      L_2a:
        Context.getApplicationContext(..).getPackageName();
        Context.getPackageManager(..).getApplicationInfo(Context.getPackageName(..), 128);
        if (if-nez(metaData)) goto L_3a;
        return 0;
      L_3a:
      L_3c:
        if (if-ge(0, Context.getPackageManager(..))) goto L_4b;
        metaData.getBoolean(String.isEmpty(..), 0);
        if (if-eqz(Bundle.getBoolean(..))) goto L_48;
        return 1;
      L_48:
      L_4b:
        return 0;
        GboardPatchesFeatureAvailability.describeFeatures(p1);
        new StringBuilder();
        new StringBuilder(..).append("Failed to resolve feature marker: ");
        StringBuilder.append(..).append(GboardPatchesFeatureAvailability.describeFeatures(..));
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), 1);
      L_6b:
        return 0;
      L_6c:
        return 0;
    }

    public static boolean hasFeature(Context p0, String p1) {
        if (if-eqz(p0)) goto L_14;
        if (if-eqz(p1)) goto L_14;
        p1.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_b;
      L_b:
        GboardPatchesFeatureAvailability.hasAnyFeature(p0, v2);
        return GboardPatchesFeatureAvailability.hasAnyFeature(..);
      L_14:
        return 0;
    }

}
