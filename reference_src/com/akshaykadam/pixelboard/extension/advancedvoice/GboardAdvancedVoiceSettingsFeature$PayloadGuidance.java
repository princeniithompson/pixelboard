package com.akshaykadam.pixelboard.extension.advancedvoice;

final class GboardAdvancedVoiceSettingsFeature$PayloadGuidance {
    private final String commandSummary;
    private final String commandTitle;
    private final String statusSummary;
    private final String statusTitle;

    static String -$$Nest$fgetcommandSummary(GboardAdvancedVoiceSettingsFeature$PayloadGuidance p0) {
        return commandSummary;
    }

    static String -$$Nest$fgetcommandTitle(GboardAdvancedVoiceSettingsFeature$PayloadGuidance p0) {
        return commandTitle;
    }

    static String -$$Nest$fgetstatusSummary(GboardAdvancedVoiceSettingsFeature$PayloadGuidance p0) {
        return statusSummary;
    }

    static String -$$Nest$fgetstatusTitle(GboardAdvancedVoiceSettingsFeature$PayloadGuidance p0) {
        return statusTitle;
    }

    private GboardAdvancedVoiceSettingsFeature$PayloadGuidance(String p0, String p1, String p2, String p3) {
        new Object();
        statusTitle = p0;
        statusSummary = p1;
        commandTitle = p2;
        commandSummary = p3;
        return;
    }

    GboardAdvancedVoiceSettingsFeature$PayloadGuidance(String p0, String p1, String p2, String p3, GboardAdvancedVoiceSettingsFeature-IA p4) {
        new GboardAdvancedVoiceSettingsFeature$PayloadGuidance(p0, p1, p2, p3);
        return;
    }

}
