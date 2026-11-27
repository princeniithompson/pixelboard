package com.akshaykadam.pixelboard.extension.settings;

public final class GboardEmojiSettings {
    public static final boolean DEFAULT_FREQUENT_EMOJIS_ENABLED = false;
    public static final String PREF_KEY_FREQUENT_EMOJIS_ENABLED = "frequent_emojis_enabled";
    private static Boolean cachedFrequentEmojisEnabled;

    private GboardEmojiSettings() {
        new Object();
        return;
    }

    public static void invalidateCache() {
        cachedFrequentEmojisEnabled = 0;
        return;
    }

    public static boolean isFrequentEmojisEnabled(Context p0) {
        if (if-eqz(GboardEmojiSettings.cachedFrequentEmojisEnabled)) goto L_9;
        Boolean.booleanValue();
        return Boolean.booleanValue(..);
      L_9:
        if (if-nez(Boolean.booleanValue(..))) goto L_d;
        return 0;
      L_d:
        GboardEmojiSettings.preferences(Boolean.booleanValue(..));
        GboardEmojiSettings.readFrequentEmojisEnabled(GboardEmojiSettings.preferences(..));
        Boolean.valueOf(GboardEmojiSettings.readFrequentEmojisEnabled(..));
        cachedFrequentEmojisEnabled = Boolean.valueOf(..);
        return GboardEmojiSettings.readFrequentEmojisEnabled(..);
        return 0;
    }

    public static SharedPreferences preferences(Context p0) {
        GboardPatchesSettings.preferences(p0);
        return GboardPatchesSettings.preferences(..);
    }

    public static boolean readFrequentEmojisEnabled(SharedPreferences p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.getBoolean("frequent_emojis_enabled", 0);
        return SharedPreferences.getBoolean(..);
    }

    public static boolean writeFrequentEmojisEnabled(SharedPreferences p0, boolean p1) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        GboardEmojiSettings.invalidateCache();
        0.edit();
        SharedPreferences.edit(..).putBoolean("frequent_emojis_enabled", p1);
        SharedPreferences$Editor.commit();
        return SharedPreferences$Editor.commit(..);
    }

}
