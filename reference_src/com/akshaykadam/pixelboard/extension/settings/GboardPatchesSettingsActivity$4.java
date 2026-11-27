package com.akshaykadam.pixelboard.extension.settings;

class GboardPatchesSettingsActivity$4 {
    final GboardPatchesSettingsActivity this$0;
    final int val$queryGeneration;
    final ComponentName val$recognitionService;

    GboardPatchesSettingsActivity$4(GboardPatchesSettingsActivity p0, int p1, ComponentName p2) {
        val$queryGeneration = p1;
        val$recognitionService = p2;
        this$0 = p0;
        new Object();
        return;
    }

    public void onError(int p0) {
        GboardPatchesSettingsActivity.-$$Nest$fgetofflineSpeechLanguageQueryGeneration(this$0);
        if (if-eq(val$queryGeneration, GboardPatchesSettingsActivity.-$$Nest$fgetofflineSpeechLanguageQueryGeneration(..))) goto L_b;
        return;
      L_b:
        new StringBuilder();
        new StringBuilder(..).append("Speech Services recognition support callback reported error ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).append("; waiting for timeout or a later support result");
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..));
        return;
    }

    public void onSupportResult(RecognitionSupport p0) {
        GboardPatchesSettingsActivity.-$$Nest$fgetofflineSpeechLanguageQueryGeneration(this$0);
        if (if-eq(val$queryGeneration, GboardPatchesSettingsActivity.-$$Nest$fgetofflineSpeechLanguageQueryGeneration(..))) goto L_b;
        return;
      L_b:
        if (if-nez(p0)) goto L_12;
        Collections.emptyList();
      L_12:
        Collections.emptyList(..).getInstalledOnDeviceLanguages();
      L_16:
        ComponentName.flattenToShortString();
        String.valueOf(RecognitionSupport.getInstalledOnDeviceLanguages(..));
        new StringBuilder();
        new StringBuilder(..).append("Speech Services installed offline languages from ");
        StringBuilder.append(..).append(ComponentName.flattenToShortString(..));
        StringBuilder.append(..).append(": ");
        StringBuilder.append(..).append(String.valueOf(..));
        StringBuilder.append(..).toString();
        Log.i("GboardPatches", StringBuilder.toString(..));
        GboardPatchesSettingsContract$OfflineSpeechLanguages.available(RecognitionSupport.getInstalledOnDeviceLanguages(..));
        GboardPatchesSettingsActivity.-$$Nest$mcompleteOfflineSpeechLanguageQuery(this$0, val$queryGeneration, GboardPatchesSettingsContract$OfflineSpeechLanguages.available(..));
        return;
    }

}
