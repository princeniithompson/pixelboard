package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$Host$-CC {
    public static void $default$createBinaryDocument(GboardPatchesSettingsContract$Host p0, String p1, String p2, byte[] p3, Runnable p4) {
        new UnsupportedOperationException("Binary document export is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public static void $default$openAllFilesAccessSettings(GboardPatchesSettingsContract$Host p0, String p1) {
        new UnsupportedOperationException("All files access settings are unavailable");
        throw new UnsupportedOperationException(..);
    }

    public static void $default$openBatteryOptimizationSettings(GboardPatchesSettingsContract$Host p0, String p1) {
        new UnsupportedOperationException("Battery optimization settings are unavailable");
        throw new UnsupportedOperationException(..);
    }

    public static void $default$openBinaryDocument(GboardPatchesSettingsContract$Host p0, String[] p1, GboardPatchesSettingsContract$BinaryDocumentConsumer p2) {
        new UnsupportedOperationException("Binary document import is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public static void $default$openDocumentTree(GboardPatchesSettingsContract$Host p0, String p1, GboardPatchesSettingsContract$StringValueConsumer p2) {
        new UnsupportedOperationException("Folder picker is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public static void $default$openExternalUrl(GboardPatchesSettingsContract$Host p0, String p1) {
        new UnsupportedOperationException("External URL navigation is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public static void $default$openLiveTranscribeLanguageManager(GboardPatchesSettingsContract$Host p0) {
        new UnsupportedOperationException("Live Transcribe navigation is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public static void $default$openSpeechRecognitionAndSynthesisStoreListing(GboardPatchesSettingsContract$Host p0) {
        new UnsupportedOperationException("Speech Recognition & Synthesis store navigation is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public static void $default$openTargetSettingsHeader(GboardPatchesSettingsContract$Host p0, int p1) {
        new UnsupportedOperationException("Target settings navigation is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public static void $default$requestRuntimePermission(GboardPatchesSettingsContract$Host p0, String p1, GboardPatchesSettingsContract$BooleanValueConsumer p2) {
        if (if-eqz(p2)) goto L_6;
        p2.accept(0);
      L_6:
        return;
    }

    public static void $default$requestTargetRestart(GboardPatchesSettingsContract$Host p0) {
        new UnsupportedOperationException("Target restart is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public static void $default$showMessage(GboardPatchesSettingsContract$Host p0, String p1) {
        return;
    }

    public static void $default$showMultiChoiceDialog(GboardPatchesSettingsContract$Host p0, String p1, String[] p2, String[] p3, boolean[] p4, String p5, GboardPatchesSettingsContract$StringListConsumer p6) {
        new UnsupportedOperationException("Multi-choice dialog is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public static void $default$submit(GboardPatchesSettingsContract$Host p0, GboardPatchesSettingsContract$Intent p1) {
        if (if-eqz(p1)) goto L_5;
        p1.apply(p0);
      L_5:
        return;
    }

}
