package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$OfflineSpeechLanguages {
    private final List languageTags;
    private final GboardPatchesSettingsContract$OfflineSpeechLanguages$Status status;

    private GboardPatchesSettingsContract$OfflineSpeechLanguages(GboardPatchesSettingsContract$OfflineSpeechLanguages$Status p0, List p1) {
        new Object();
        if (if-nez(p0)) goto L_7;
      L_7:
        status = GboardPatchesSettingsContract$OfflineSpeechLanguages$Status.ERROR;
        if (if-nez(p1)) goto L_10;
        Collections.emptyList();
      L_10:
        new ArrayList(p1);
      L_15:
        Collections.unmodifiableList(new ArrayList(..));
        languageTags = Collections.unmodifiableList(..);
        return;
    }

    public static GboardPatchesSettingsContract$OfflineSpeechLanguages available(List p0) {
        new GboardPatchesSettingsContract$OfflineSpeechLanguages(GboardPatchesSettingsContract$OfflineSpeechLanguages$Status.AVAILABLE, p0);
        return new GboardPatchesSettingsContract$OfflineSpeechLanguages(..);
    }

    public static GboardPatchesSettingsContract$OfflineSpeechLanguages error() {
        Collections.emptyList();
        new GboardPatchesSettingsContract$OfflineSpeechLanguages(GboardPatchesSettingsContract$OfflineSpeechLanguages$Status.ERROR, Collections.emptyList(..));
        return new GboardPatchesSettingsContract$OfflineSpeechLanguages(..);
    }

    public static GboardPatchesSettingsContract$OfflineSpeechLanguages loading() {
        Collections.emptyList();
        new GboardPatchesSettingsContract$OfflineSpeechLanguages(GboardPatchesSettingsContract$OfflineSpeechLanguages$Status.LOADING, Collections.emptyList(..));
        return new GboardPatchesSettingsContract$OfflineSpeechLanguages(..);
    }

    public static GboardPatchesSettingsContract$OfflineSpeechLanguages unavailable() {
        Collections.emptyList();
        new GboardPatchesSettingsContract$OfflineSpeechLanguages(GboardPatchesSettingsContract$OfflineSpeechLanguages$Status.UNAVAILABLE, Collections.emptyList(..));
        return new GboardPatchesSettingsContract$OfflineSpeechLanguages(..);
    }

    public static GboardPatchesSettingsContract$OfflineSpeechLanguages unsupported() {
        Collections.emptyList();
        new GboardPatchesSettingsContract$OfflineSpeechLanguages(GboardPatchesSettingsContract$OfflineSpeechLanguages$Status.UNSUPPORTED, Collections.emptyList(..));
        return new GboardPatchesSettingsContract$OfflineSpeechLanguages(..);
    }

    public List getLanguageTags() {
        return languageTags;
    }

    public GboardPatchesSettingsContract$OfflineSpeechLanguages$Status getStatus() {
        return status;
    }

}
