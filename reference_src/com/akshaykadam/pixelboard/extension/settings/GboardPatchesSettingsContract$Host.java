package com.akshaykadam.pixelboard.extension.settings;

public abstract class GboardPatchesSettingsContract$Host {
    public void createBinaryDocument(String p0, String p1, byte[] p2, Runnable p3) {
        new UnsupportedOperationException("Binary document export is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public abstract void createTextDocument(String p0, String p1, String p2, Runnable p3) {
        // native or abstract
    }

    public void openAllFilesAccessSettings(String p0) {
        new UnsupportedOperationException("All files access settings are unavailable");
        throw new UnsupportedOperationException(..);
    }

    public void openBatteryOptimizationSettings(String p0) {
        new UnsupportedOperationException("Battery optimization settings are unavailable");
        throw new UnsupportedOperationException(..);
    }

    public void openBinaryDocument(String[] p0, GboardPatchesSettingsContract$BinaryDocumentConsumer p1) {
        new UnsupportedOperationException("Binary document import is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public void openDocumentTree(String p0, GboardPatchesSettingsContract$StringValueConsumer p1) {
        new UnsupportedOperationException("Folder picker is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public void openExternalUrl(String p0) {
        new UnsupportedOperationException("External URL navigation is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public abstract void openFeature(GboardPatchesSettingsContract$Feature p0) {
        // native or abstract
    }

    public void openLiveTranscribeLanguageManager() {
        new UnsupportedOperationException("Live Transcribe navigation is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public void openSpeechRecognitionAndSynthesisStoreListing() {
        new UnsupportedOperationException("Speech Recognition & Synthesis store navigation is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public void openTargetSettingsHeader(int p0) {
        new UnsupportedOperationException("Target settings navigation is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public abstract void openTextDocument(String[] p0, GboardPatchesSettingsContract$StringValueConsumer p1) {
        // native or abstract
    }

    public abstract void refresh() {
        // native or abstract
    }

    public void requestRuntimePermission(String p0, GboardPatchesSettingsContract$BooleanValueConsumer p1) {
        if (if-eqz(p1)) goto L_6;
        p1.accept(0);
      L_6:
        return;
    }

    public void requestTargetRestart() {
        new UnsupportedOperationException("Target restart is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public abstract void showChoiceDialog(String p0, String[] p1, String[] p2, String p3, String p4, Runnable p5, GboardPatchesSettingsContract$StringValueConsumer p6) {
        // native or abstract
    }

    public abstract void showManagedDialog(GboardPatchesSettingsContract$ManagedDialogAction p0) {
        // native or abstract
    }

    public void showMessage(String p0) {
        return;
    }

    public void showMultiChoiceDialog(String p0, String[] p1, String[] p2, boolean[] p3, String p4, GboardPatchesSettingsContract$StringListConsumer p5) {
        new UnsupportedOperationException("Multi-choice dialog is unavailable");
        throw new UnsupportedOperationException(..);
    }

    public abstract void showPositiveIntegerDialog(String p0, String p1, int p2, GboardPatchesSettingsContract$PositiveIntegerConsumer p3) {
        // native or abstract
    }

    public abstract void showPreviewDialog(GboardPatchesSettingsContract$PreviewSpec p0) {
        // native or abstract
    }

    public abstract void showTextInputDialog(String p0, String p1, String p2, GboardPatchesSettingsContract$TextValueConsumer p3) {
        // native or abstract
    }

    public void submit(GboardPatchesSettingsContract$Intent p0) {
        if (if-eqz(p0)) goto L_5;
        p0.apply(this);
      L_5:
        return;
    }

}
