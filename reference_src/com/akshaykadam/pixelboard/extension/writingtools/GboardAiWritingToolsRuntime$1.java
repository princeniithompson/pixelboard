package com.akshaykadam.pixelboard.extension.writingtools;

class GboardAiWritingToolsRuntime$1 extends BroadcastReceiver {
    final Context val$context;

    GboardAiWritingToolsRuntime$1(Context p0) {
        val$context = p0;
        new BroadcastReceiver();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        GboardAiWritingToolsRuntime.-$$Nest$sminitializeDefaultPreferences(val$context);
        GboardAiWritingToolsRuntime.-$$Nest$sfgetCE_PREFERENCES_INITIALIZED();
        AtomicBoolean.set(1);
        Context.unregisterReceiver(this);
      L_14:
        return;
    }

}
