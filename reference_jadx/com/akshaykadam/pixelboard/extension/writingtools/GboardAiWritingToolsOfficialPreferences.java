package com.akshaykadam.pixelboard.extension.writingtools;

import com.akshaykadam.pixelboard.extension.C0070R;

/* loaded from: classes.dex */
public final class GboardAiWritingToolsOfficialPreferences {
    public static final int PROOFREAD_PREF_KEY = 2132019687;
    public static final int WRITING_TOOLS_CATEGORY_KEY = 2132020491;
    public static final int WRITING_TOOLS_PREF_KEY = 2132019983;
    private static final Object LOCK = new Object();
    private static volatile Snapshot observedSnapshot = new Snapshot(null, null);

    private GboardAiWritingToolsOfficialPreferences() {
    }

    public static void notePreferenceValue(int i, boolean z) {
        synchronized (LOCK) {
            Snapshot snapshot = observedSnapshot;
            Boolean bool = snapshot.proofreadEnabled;
            Boolean bool2 = snapshot.writingToolsEnabled;
            if (i == C0070R.string.string_0x7f1409e7) {
                bool = Boolean.valueOf(z);
            } else if (i != 2132019983) {
                return;
            } else {
                bool2 = Boolean.valueOf(z);
            }
            observedSnapshot = new Snapshot(bool, bool2);
        }
    }

    public static Snapshot snapshot() {
        return observedSnapshot;
    }

    public static void clearForTest() {
        synchronized (LOCK) {
            observedSnapshot = new Snapshot(null, null);
        }
    }

    public static final class Snapshot {
        public final Boolean proofreadEnabled;
        public final Boolean writingToolsEnabled;

        public Snapshot(Boolean bool, Boolean bool2) {
            this.proofreadEnabled = bool;
            this.writingToolsEnabled = bool2;
        }

        public boolean shouldEnableProofread() {
            return !Boolean.FALSE.equals(this.proofreadEnabled);
        }

        public boolean shouldEnableWritingTools() {
            return !Boolean.FALSE.equals(this.writingToolsEnabled);
        }

        public boolean shouldEnableAnyFeature() {
            return shouldEnableProofread() || shouldEnableWritingTools();
        }
    }
}
