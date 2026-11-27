package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsFeatureRegistry {
    private static final String TAG = "PixelBoard";

    private GboardPatchesSettingsFeatureRegistry() {
        new Object();
        return;
    }

    private static void addIfAvailable(Context p0, List p1, GboardPatchesSettingsContract$Feature p2) {
        p2.isAvailable(p0);
        if (if-eqz(GboardPatchesSettingsContract$Feature.isAvailable(..))) goto L_9;
        p1.add(p2);
      L_9:
        p2.getClass();
        Object.getClass(..).getName();
        new StringBuilder();
        new StringBuilder(..).append("Failed to evaluate feature availability: ");
        StringBuilder.append(..).append(Class.getName(..));
        StringBuilder.append(..).toString();
        Log.w("PixelBoard", StringBuilder.toString(..), GboardPatchesSettingsContract$Feature.isAvailable(..));
      L_2b:
        return;
    }

    public static List features(Context p0) {
        new ArrayList();
        new GboardAiVoiceSettingsGroupFeature(p0);
        GboardPatchesSettingsFeatureRegistry.addIfAvailable(p0, new ArrayList(..), new GboardAiVoiceSettingsGroupFeature(..));
        new PixelBoardUpdateFeature(p0);
        GboardPatchesSettingsFeatureRegistry.addIfAvailable(p0, new ArrayList(..), new PixelBoardUpdateFeature(..));
        Collections.unmodifiableList(new ArrayList(..));
        return Collections.unmodifiableList(..);
    }

}
