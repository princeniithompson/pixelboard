package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract {
    private GboardPatchesSettingsContract() {
        new Object();
        return;
    }

    public static void createBinaryDocument(GboardPatchesSettingsContract$FeatureHost p0, String p1, String p2, byte[] p3, Runnable p4) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda18(p1, p2, p3, p4);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda18(..));
        return;
    }

    public static void createTextDocument(GboardPatchesSettingsContract$FeatureHost p0, String p1, String p2, String p3, Runnable p4) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda19(p1, p2, p3, p4);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda19(..));
        return;
    }

    static void lambda$createBinaryDocument$0(String p0, String p1, byte[] p2, Runnable p3, GboardPatchesSettingsContract$Host p4) {
        p4.createBinaryDocument(p0, p1, p2, p3);
        return;
    }

    static void lambda$createTextDocument$0(String p0, String p1, String p2, Runnable p3, GboardPatchesSettingsContract$Host p4) {
        p4.createTextDocument(p0, p1, p2, p3);
        return;
    }

    static void lambda$openAllFilesAccessSettings$0(String p0, GboardPatchesSettingsContract$Host p1) {
        p1.openAllFilesAccessSettings(p0);
        return;
    }

    static void lambda$openBatteryOptimizationSettings$0(String p0, GboardPatchesSettingsContract$Host p1) {
        p1.openBatteryOptimizationSettings(p0);
        return;
    }

    static void lambda$openBinaryDocument$0(String[] p0, GboardPatchesSettingsContract$BinaryDocumentConsumer p1, GboardPatchesSettingsContract$Host p2) {
        p2.openBinaryDocument(p0, p1);
        return;
    }

    static void lambda$openDocumentTree$0(String p0, GboardPatchesSettingsContract$StringValueConsumer p1, GboardPatchesSettingsContract$Host p2) {
        p2.openDocumentTree(p0, p1);
        return;
    }

    static void lambda$openExternalUrl$0(String p0, GboardPatchesSettingsContract$Host p1) {
        p1.openExternalUrl(p0);
        return;
    }

    static void lambda$openFeature$0(GboardPatchesSettingsContract$Feature p0, GboardPatchesSettingsContract$Host p1) {
        p1.openFeature(p0);
        return;
    }

    static void lambda$openTargetSettingsHeader$0(int p0, GboardPatchesSettingsContract$Host p1) {
        p1.openTargetSettingsHeader(p0);
        return;
    }

    static void lambda$openTextDocument$0(String[] p0, GboardPatchesSettingsContract$StringValueConsumer p1, GboardPatchesSettingsContract$Host p2) {
        p2.openTextDocument(p0, p1);
        return;
    }

    static void lambda$requestRuntimePermission$0(String p0, GboardPatchesSettingsContract$BooleanValueConsumer p1, GboardPatchesSettingsContract$Host p2) {
        p2.requestRuntimePermission(p0, p1);
        return;
    }

    static void lambda$showChoiceDialog$0(String p0, String[] p1, String[] p2, String p3, String p4, Runnable p5, GboardPatchesSettingsContract$StringValueConsumer p6, GboardPatchesSettingsContract$Host p7) {
        p7.showChoiceDialog(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    static void lambda$showManagedDialog$0(GboardPatchesSettingsContract$ManagedDialogAction p0, GboardPatchesSettingsContract$Host p1) {
        p1.showManagedDialog(p0);
        return;
    }

    static void lambda$showMessage$0(String p0, GboardPatchesSettingsContract$Host p1) {
        p1.showMessage(p0);
        return;
    }

    static void lambda$showMultiChoiceDialog$0(String p0, String[] p1, String[] p2, boolean[] p3, String p4, GboardPatchesSettingsContract$StringListConsumer p5, GboardPatchesSettingsContract$Host p6) {
        p6.showMultiChoiceDialog(p0, p1, p2, p3, p4, p5);
        return;
    }

    static void lambda$showPositiveIntegerDialog$0(String p0, String p1, int p2, GboardPatchesSettingsContract$PositiveIntegerConsumer p3, GboardPatchesSettingsContract$Host p4) {
        p4.showPositiveIntegerDialog(p0, p1, p2, p3);
        return;
    }

    static void lambda$showPreviewDialog$0(GboardPatchesSettingsContract$PreviewSpec p0, GboardPatchesSettingsContract$Host p1) {
        p1.showPreviewDialog(p0);
        return;
    }

    static void lambda$showTextInputDialog$0(String p0, String p1, String p2, GboardPatchesSettingsContract$TextValueConsumer p3, GboardPatchesSettingsContract$Host p4) {
        p4.showTextInputDialog(p0, p1, p2, p3);
        return;
    }

    public static void openAllFilesAccessSettings(GboardPatchesSettingsContract$FeatureHost p0, String p1) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda7(p1);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda7(..));
        return;
    }

    public static void openBatteryOptimizationSettings(GboardPatchesSettingsContract$FeatureHost p0, String p1) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda16(p1);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda16(..));
        return;
    }

    public static void openBinaryDocument(GboardPatchesSettingsContract$FeatureHost p0, String[] p1, GboardPatchesSettingsContract$BinaryDocumentConsumer p2) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda13(p1, p2);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda13(..));
        return;
    }

    public static void openDocumentTree(GboardPatchesSettingsContract$FeatureHost p0, String p1, GboardPatchesSettingsContract$StringValueConsumer p2) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda2(p1, p2);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda2(..));
        return;
    }

    public static void openExternalUrl(GboardPatchesSettingsContract$FeatureHost p0, String p1) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda17(p1);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda17(..));
        return;
    }

    public static void openFeature(GboardPatchesSettingsContract$FeatureHost p0, GboardPatchesSettingsContract$Feature p1) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda11(p1);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda11(..));
        return;
    }

    public static void openLiveTranscribeLanguageManager(GboardPatchesSettingsContract$FeatureHost p0) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda0();
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda0(..));
        return;
    }

    public static void openSpeechRecognitionAndSynthesisStoreListing(GboardPatchesSettingsContract$FeatureHost p0) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda8();
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda8(..));
        return;
    }

    public static void openTargetSettingsHeader(GboardPatchesSettingsContract$FeatureHost p0, int p1) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda6(p1);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda6(..));
        return;
    }

    public static void openTextDocument(GboardPatchesSettingsContract$FeatureHost p0, String[] p1, GboardPatchesSettingsContract$StringValueConsumer p2) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda10(p1, p2);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda10(..));
        return;
    }

    public static void refresh(GboardPatchesSettingsContract$FeatureHost p0) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda21();
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda21(..));
        return;
    }

    public static void requestRuntimePermission(GboardPatchesSettingsContract$FeatureHost p0, String p1, GboardPatchesSettingsContract$BooleanValueConsumer p2) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda1(p1, p2);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda1(..));
        return;
    }

    public static void requestTargetRestart(GboardPatchesSettingsContract$FeatureHost p0) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda15();
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda15(..));
        return;
    }

    public static void showChoiceDialog(GboardPatchesSettingsContract$FeatureHost p0, String p1, String[] p2, String[] p3, String p4, String p5, Runnable p6, GboardPatchesSettingsContract$StringValueConsumer p7) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda14(p1, p2, p3, p4, p5, p6, p7);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda14(..));
        return;
    }

    public static void showManagedDialog(GboardPatchesSettingsContract$FeatureHost p0, GboardPatchesSettingsContract$ManagedDialogAction p1) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda3(p1);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda3(..));
        return;
    }

    public static void showMessage(GboardPatchesSettingsContract$FeatureHost p0, String p1) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda4(p1);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda4(..));
        return;
    }

    public static void showMultiChoiceDialog(GboardPatchesSettingsContract$FeatureHost p0, String p1, String[] p2, String[] p3, boolean[] p4, String p5, GboardPatchesSettingsContract$StringListConsumer p6) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda5(p1, p2, p3, p4, p5, p6);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda5(..));
        return;
    }

    public static void showPositiveIntegerDialog(GboardPatchesSettingsContract$FeatureHost p0, String p1, String p2, int p3, GboardPatchesSettingsContract$PositiveIntegerConsumer p4) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda9(p1, p2, p3, p4);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda9(..));
        return;
    }

    public static void showPreviewDialog(GboardPatchesSettingsContract$FeatureHost p0, GboardPatchesSettingsContract$PreviewSpec p1) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda12(p1);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda12(..));
        return;
    }

    public static void showTextInputDialog(GboardPatchesSettingsContract$FeatureHost p0, String p1, String p2, String p3, GboardPatchesSettingsContract$TextValueConsumer p4) {
        new GboardPatchesSettingsContract$$ExternalSyntheticLambda20(p1, p2, p3, p4);
        GboardPatchesSettingsContract.submit(p0, new GboardPatchesSettingsContract$$ExternalSyntheticLambda20(..));
        return;
    }

    private static void submit(GboardPatchesSettingsContract$FeatureHost p0, GboardPatchesSettingsContract$Intent p1) {
        if (if-eqz(p0)) goto L_5;
        p0.submit(p1);
      L_5:
        return;
    }

}
