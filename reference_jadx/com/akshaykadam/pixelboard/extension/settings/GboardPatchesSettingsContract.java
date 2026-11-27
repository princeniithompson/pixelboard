package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class GboardPatchesSettingsContract {

    public interface BinaryDocumentConsumer {
        void accept(BinaryDocument binaryDocument);
    }

    public interface BooleanValueConsumer {
        void accept(boolean z);
    }

    public interface Intent {
        void apply(Host host);
    }

    public interface ManagedDialogAction {
        boolean show(Runnable runnable);
    }

    public enum PanelStyle {
        CARD,
        FLAT
    }

    public interface PositiveIntegerConsumer {
        void accept(int i);
    }

    public enum PreviewLayout {
        SIDE_BY_SIDE,
        STACKED
    }

    public enum RefreshScope {
        NONE,
        FULL_SCREEN,
        LIVE_STATUS_ONLY
    }

    public enum SectionStyle {
        DEFAULT,
        ADVANCED,
        CHANGELOG
    }

    public enum StatusTone {
        NEUTRAL,
        INFO,
        WARNING
    }

    public interface StringListConsumer {
        void accept(List<String> list);
    }

    public interface StringValueConsumer {
        void accept(String str);
    }

    public interface TextValueConsumer {
        void accept(String str);
    }

    public interface ToggleAction {
        void accept(boolean z);
    }

    public interface Feature {
        Screen buildScreen(FeatureHost featureHost);

        String getEntrySummary();

        String getEntryTitle();

        /* renamed from: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$Feature$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static boolean $default$isAvailable(Feature _this, Context context) {
                return true;
            }

            public static void $default$onHidden(Feature _this, FeatureHost featureHost) {
            }

            public static void $default$onVisible(Feature _this, FeatureHost featureHost) {
            }

            public static boolean $default$requiresOfflineSpeechLanguages(Feature _this) {
                return false;
            }
        }

        default void openRootEntry(FeatureHost featureHost) {
            GboardPatchesSettingsContract.openFeature(featureHost, this);
        }

        default boolean isAvailable(Context context) {
            return true;
        }

        default boolean requiresOfflineSpeechLanguages() {
            return false;
        }

        default List<Feature> getNavigationChildren() {
            return Collections.emptyList();
        }

        default void onVisible(FeatureHost featureHost) {
        }

        default void onHidden(FeatureHost featureHost) {
        }
    }

    public interface FeatureHost {
        Context getContext();

        void submit(Intent intent);

        /* renamed from: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$FeatureHost$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
        }

        default OfflineSpeechLanguages getOfflineSpeechLanguages() {
            return OfflineSpeechLanguages.loading();
        }
    }

    public interface Host extends FeatureHost {
        void createTextDocument(String str, String str2, String str3, Runnable runnable);

        void openFeature(Feature feature);

        void openTextDocument(String[] strArr, StringValueConsumer stringValueConsumer);

        void refresh();

        void showChoiceDialog(String str, String[] strArr, String[] strArr2, String str2, String str3, Runnable runnable, StringValueConsumer stringValueConsumer);

        void showManagedDialog(ManagedDialogAction managedDialogAction);

        void showPositiveIntegerDialog(String str, String str2, int i, PositiveIntegerConsumer positiveIntegerConsumer);

        void showPreviewDialog(PreviewSpec previewSpec);

        void showTextInputDialog(String str, String str2, String str3, TextValueConsumer textValueConsumer);

        /* renamed from: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$Host$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$showMessage(Host _this, String str) {
            }

            public static void $default$submit(Host _this, Intent intent) {
                if (intent != null) {
                    intent.apply(_this);
                }
            }

            public static void $default$openExternalUrl(Host _this, String str) {
                throw new UnsupportedOperationException("External URL navigation is unavailable");
            }

            public static void $default$openSpeechRecognitionAndSynthesisStoreListing(Host _this) {
                throw new UnsupportedOperationException("Speech Recognition & Synthesis store navigation is unavailable");
            }

            public static void $default$openLiveTranscribeLanguageManager(Host _this) {
                throw new UnsupportedOperationException("Live Transcribe navigation is unavailable");
            }

            public static void $default$openTargetSettingsHeader(Host _this, int i) {
                throw new UnsupportedOperationException("Target settings navigation is unavailable");
            }

            public static void $default$showMultiChoiceDialog(Host _this, String str, String[] strArr, String[] strArr2, boolean[] zArr, String str2, StringListConsumer stringListConsumer) {
                throw new UnsupportedOperationException("Multi-choice dialog is unavailable");
            }

            public static void $default$createBinaryDocument(Host _this, String str, String str2, byte[] bArr, Runnable runnable) {
                throw new UnsupportedOperationException("Binary document export is unavailable");
            }

            public static void $default$openBinaryDocument(Host _this, String[] strArr, BinaryDocumentConsumer binaryDocumentConsumer) {
                throw new UnsupportedOperationException("Binary document import is unavailable");
            }

            public static void $default$requestTargetRestart(Host _this) {
                throw new UnsupportedOperationException("Target restart is unavailable");
            }

            public static void $default$openDocumentTree(Host _this, String str, StringValueConsumer stringValueConsumer) {
                throw new UnsupportedOperationException("Folder picker is unavailable");
            }

            public static void $default$requestRuntimePermission(Host _this, String str, BooleanValueConsumer booleanValueConsumer) {
                if (booleanValueConsumer != null) {
                    booleanValueConsumer.accept(false);
                }
            }

            public static void $default$openAllFilesAccessSettings(Host _this, String str) {
                throw new UnsupportedOperationException("All files access settings are unavailable");
            }

            public static void $default$openBatteryOptimizationSettings(Host _this, String str) {
                throw new UnsupportedOperationException("Battery optimization settings are unavailable");
            }
        }

        @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.FeatureHost
        default void submit(Intent intent) {
            if (intent != null) {
                intent.apply(this);
            }
        }

        default void openExternalUrl(String str) {
            throw new UnsupportedOperationException("External URL navigation is unavailable");
        }

        default void openSpeechRecognitionAndSynthesisStoreListing() {
            throw new UnsupportedOperationException("Speech Recognition & Synthesis store navigation is unavailable");
        }

        default void openLiveTranscribeLanguageManager() {
            throw new UnsupportedOperationException("Live Transcribe navigation is unavailable");
        }

        default void openTargetSettingsHeader(int i) {
            throw new UnsupportedOperationException("Target settings navigation is unavailable");
        }

        default void showMultiChoiceDialog(String str, String[] strArr, String[] strArr2, boolean[] zArr, String str2, StringListConsumer stringListConsumer) {
            throw new UnsupportedOperationException("Multi-choice dialog is unavailable");
        }

        default void createBinaryDocument(String str, String str2, byte[] bArr, Runnable runnable) {
            throw new UnsupportedOperationException("Binary document export is unavailable");
        }

        default void openBinaryDocument(String[] strArr, BinaryDocumentConsumer binaryDocumentConsumer) {
            throw new UnsupportedOperationException("Binary document import is unavailable");
        }

        default void requestTargetRestart() {
            throw new UnsupportedOperationException("Target restart is unavailable");
        }

        default void openDocumentTree(String str, StringValueConsumer stringValueConsumer) {
            throw new UnsupportedOperationException("Folder picker is unavailable");
        }

        default void requestRuntimePermission(String str, BooleanValueConsumer booleanValueConsumer) {
            if (booleanValueConsumer != null) {
                booleanValueConsumer.accept(false);
            }
        }

        default void openAllFilesAccessSettings(String str) {
            throw new UnsupportedOperationException("All files access settings are unavailable");
        }

        default void openBatteryOptimizationSettings(String str) {
            throw new UnsupportedOperationException("Battery optimization settings are unavailable");
        }

        default void showMessage(String str) {
        }
    }

    public static void refresh(FeatureHost featureHost) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda21
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.refresh();
            }
        });
    }

    public static void openFeature(FeatureHost featureHost, final Feature feature) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda11
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.openFeature(GboardPatchesSettingsContract.Feature.this);
            }
        });
    }

    public static void openExternalUrl(FeatureHost featureHost, final String str) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda17
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.openExternalUrl(str);
            }
        });
    }

    public static void openSpeechRecognitionAndSynthesisStoreListing(FeatureHost featureHost) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda8
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.openSpeechRecognitionAndSynthesisStoreListing();
            }
        });
    }

    public static void openLiveTranscribeLanguageManager(FeatureHost featureHost) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda0
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.openLiveTranscribeLanguageManager();
            }
        });
    }

    public static void openTargetSettingsHeader(FeatureHost featureHost, final int i) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda6
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.openTargetSettingsHeader(i);
            }
        });
    }

    public static void showChoiceDialog(FeatureHost featureHost, final String str, final String[] strArr, final String[] strArr2, final String str2, final String str3, final Runnable runnable, final StringValueConsumer stringValueConsumer) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda14
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.showChoiceDialog(str, strArr, strArr2, str2, str3, runnable, stringValueConsumer);
            }
        });
    }

    public static void showMultiChoiceDialog(FeatureHost featureHost, final String str, final String[] strArr, final String[] strArr2, final boolean[] zArr, final String str2, final StringListConsumer stringListConsumer) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda5
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.showMultiChoiceDialog(str, strArr, strArr2, zArr, str2, stringListConsumer);
            }
        });
    }

    public static void showPositiveIntegerDialog(FeatureHost featureHost, final String str, final String str2, final int i, final PositiveIntegerConsumer positiveIntegerConsumer) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda9
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.showPositiveIntegerDialog(str, str2, i, positiveIntegerConsumer);
            }
        });
    }

    public static void showTextInputDialog(FeatureHost featureHost, final String str, final String str2, final String str3, final TextValueConsumer textValueConsumer) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda20
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.showTextInputDialog(str, str2, str3, textValueConsumer);
            }
        });
    }

    public static void showPreviewDialog(FeatureHost featureHost, final PreviewSpec previewSpec) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda12
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.showPreviewDialog(GboardPatchesSettingsContract.PreviewSpec.this);
            }
        });
    }

    public static void showManagedDialog(FeatureHost featureHost, final ManagedDialogAction managedDialogAction) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda3
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.showManagedDialog(GboardPatchesSettingsContract.ManagedDialogAction.this);
            }
        });
    }

    public static void createTextDocument(FeatureHost featureHost, final String str, final String str2, final String str3, final Runnable runnable) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda19
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.createTextDocument(str, str2, str3, runnable);
            }
        });
    }

    public static void openTextDocument(FeatureHost featureHost, final String[] strArr, final StringValueConsumer stringValueConsumer) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda10
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.openTextDocument(strArr, stringValueConsumer);
            }
        });
    }

    public static void createBinaryDocument(FeatureHost featureHost, final String str, final String str2, final byte[] bArr, final Runnable runnable) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda18
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.createBinaryDocument(str, str2, bArr, runnable);
            }
        });
    }

    public static void openBinaryDocument(FeatureHost featureHost, final String[] strArr, final BinaryDocumentConsumer binaryDocumentConsumer) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda13
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.openBinaryDocument(strArr, binaryDocumentConsumer);
            }
        });
    }

    public static void requestTargetRestart(FeatureHost featureHost) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda15
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.requestTargetRestart();
            }
        });
    }

    public static void openDocumentTree(FeatureHost featureHost, final String str, final StringValueConsumer stringValueConsumer) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda2
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.openDocumentTree(str, stringValueConsumer);
            }
        });
    }

    public static void requestRuntimePermission(FeatureHost featureHost, final String str, final BooleanValueConsumer booleanValueConsumer) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda1
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.requestRuntimePermission(str, booleanValueConsumer);
            }
        });
    }

    public static void openAllFilesAccessSettings(FeatureHost featureHost, final String str) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda7
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.openAllFilesAccessSettings(str);
            }
        });
    }

    public static void openBatteryOptimizationSettings(FeatureHost featureHost, final String str) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda16
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.openBatteryOptimizationSettings(str);
            }
        });
    }

    public static void showMessage(FeatureHost featureHost, final String str) {
        submit(featureHost, new Intent() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract$$ExternalSyntheticLambda4
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Intent
            public final void apply(GboardPatchesSettingsContract.Host host) {
                host.showMessage(str);
            }
        });
    }

    private static void submit(FeatureHost featureHost, Intent intent) {
        if (featureHost != null) {
            featureHost.submit(intent);
        }
    }

    public static final class OfflineSpeechLanguages {
        private final List<String> languageTags;
        private final Status status;

        public enum Status {
            LOADING,
            AVAILABLE,
            UNSUPPORTED,
            UNAVAILABLE,
            ERROR
        }

        private OfflineSpeechLanguages(Status status, List<String> list) {
            List arrayList;
            this.status = status == null ? Status.ERROR : status;
            if (list == null) {
                arrayList = Collections.emptyList();
            } else {
                arrayList = new ArrayList(list);
            }
            this.languageTags = Collections.unmodifiableList(arrayList);
        }

        public static OfflineSpeechLanguages loading() {
            return new OfflineSpeechLanguages(Status.LOADING, Collections.emptyList());
        }

        public static OfflineSpeechLanguages available(List<String> list) {
            return new OfflineSpeechLanguages(Status.AVAILABLE, list);
        }

        public static OfflineSpeechLanguages unsupported() {
            return new OfflineSpeechLanguages(Status.UNSUPPORTED, Collections.emptyList());
        }

        public static OfflineSpeechLanguages unavailable() {
            return new OfflineSpeechLanguages(Status.UNAVAILABLE, Collections.emptyList());
        }

        public static OfflineSpeechLanguages error() {
            return new OfflineSpeechLanguages(Status.ERROR, Collections.emptyList());
        }

        public Status getStatus() {
            return this.status;
        }

        public List<String> getLanguageTags() {
            return this.languageTags;
        }
    }

    public static final class BinaryDocument {
        private final byte[] data;
        private final String displayName;
        private final String mimeType;

        public BinaryDocument(String str, String str2, byte[] bArr) {
            this.displayName = str;
            this.mimeType = str2;
            this.data = bArr == null ? new byte[0] : (byte[]) bArr.clone();
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public String getMimeType() {
            return this.mimeType;
        }

        public byte[] getData() {
            return (byte[]) this.data.clone();
        }
    }

    public static final class RefreshPolicy {
        private static final RefreshPolicy NONE = new RefreshPolicy(0, RefreshScope.NONE);
        private final long intervalMs;
        private final RefreshScope scope;

        public RefreshPolicy(long j, RefreshScope refreshScope) {
            this.intervalMs = Math.max(0L, j);
            this.scope = refreshScope == null ? RefreshScope.NONE : refreshScope;
        }

        public long getIntervalMs() {
            return this.intervalMs;
        }

        public RefreshScope getScope() {
            return this.scope;
        }

        public boolean isLiveStatusOnly() {
            return this.scope == RefreshScope.LIVE_STATUS_ONLY;
        }

        public static RefreshPolicy none() {
            return NONE;
        }

        public static RefreshPolicy fullScreen(long j) {
            return new RefreshPolicy(j, RefreshScope.FULL_SCREEN);
        }

        public static RefreshPolicy liveStatusOnly(long j) {
            return new RefreshPolicy(j, RefreshScope.LIVE_STATUS_ONLY);
        }
    }

    public static abstract class PreviewMedia {
        private final String caption;

        protected PreviewMedia(String str) {
            this.caption = str;
        }

        public String getCaption() {
            return this.caption;
        }
    }

    public static final class PreviewImage extends PreviewMedia {
        private final String assetPath;

        public PreviewImage(String str, String str2) {
            super(str2);
            this.assetPath = str;
        }

        public String getAssetPath() {
            return this.assetPath;
        }
    }

    public static final class PreviewVideo extends PreviewMedia {
        private final String assetPath;

        public static PreviewVideo fromAsset(String str, String str2) {
            return new PreviewVideo(str, str2);
        }

        private PreviewVideo(String str, String str2) {
            super(str2);
            this.assetPath = str;
        }

        public String getAssetPath() {
            return this.assetPath;
        }
    }

    public static final class PreviewSpec {
        private final PreviewLayout layout;
        private final List<PreviewMedia> mediaItems;
        private final String message;
        private final String title;

        public PreviewSpec(String str, String str2, PreviewMedia... previewMediaArr) {
            this(str, str2, PreviewLayout.SIDE_BY_SIDE, (List<? extends PreviewMedia>) Arrays.asList(previewMediaArr));
        }

        public PreviewSpec(String str, String str2, PreviewLayout previewLayout, PreviewMedia... previewMediaArr) {
            this(str, str2, previewLayout, (List<? extends PreviewMedia>) Arrays.asList(previewMediaArr));
        }

        public PreviewSpec(String str, String str2, List<? extends PreviewMedia> list) {
            this(str, str2, PreviewLayout.SIDE_BY_SIDE, list);
        }

        public PreviewSpec(String str, String str2, PreviewLayout previewLayout, List<? extends PreviewMedia> list) {
            this.title = str;
            this.message = str2;
            this.layout = previewLayout;
            this.mediaItems = Collections.unmodifiableList(new ArrayList(list));
        }

        public String getTitle() {
            return this.title;
        }

        public String getMessage() {
            return this.message;
        }

        public PreviewLayout getLayout() {
            return this.layout;
        }

        public List<PreviewMedia> getMediaItems() {
            return this.mediaItems;
        }
    }

    public static final class StatusBlock {
        private final String summary;
        private final String title;
        private final StatusTone tone;

        public StatusBlock(String str, String str2) {
            this(str, str2, StatusTone.NEUTRAL);
        }

        public StatusBlock(String str, String str2, StatusTone statusTone) {
            this.title = str;
            this.summary = str2;
            this.tone = statusTone == null ? StatusTone.NEUTRAL : statusTone;
        }

        public String getTitle() {
            return this.title;
        }

        public String getSummary() {
            return this.summary;
        }

        public StatusTone getTone() {
            return this.tone;
        }
    }

    public static final class Section {
        private final String description;
        private final List<Row> items;
        private final SectionStyle style;
        private final String title;

        public Section(String str, List<? extends Row> list) {
            this(str, null, SectionStyle.DEFAULT, list);
        }

        public Section(String str, String str2, SectionStyle sectionStyle, List<? extends Row> list) {
            this.title = str;
            this.description = str2;
            this.style = sectionStyle == null ? SectionStyle.DEFAULT : sectionStyle;
            this.items = Collections.unmodifiableList(new ArrayList(list));
        }

        public String getTitle() {
            return this.title;
        }

        public String getDescription() {
            return this.description;
        }

        public SectionStyle getStyle() {
            return this.style;
        }

        public List<Row> getItems() {
            return this.items;
        }
    }

    public static final class Screen {
        private final String headerBadge;
        private final String headerSummary;
        private final String headerTitle;
        private final PanelStyle panelStyle;
        private final CommandRow primaryAction;
        private final RefreshPolicy refreshPolicy;
        private final boolean restartActionVisible;
        private final List<Section> sections;
        private final List<StatusBlock> statusBlocks;
        private final String toolbarTitle;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Screen(String str, String str2, String str3, String str4, List<Row> list) {
            this(str, str2, str3, str4, r5, r6, RefreshPolicy.none(), PanelStyle.FLAT, null);
            List singletonList;
            List emptyList = Collections.emptyList();
            if (list.isEmpty()) {
                singletonList = Collections.emptyList();
            } else {
                singletonList = Collections.singletonList(new Section(null, list));
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Screen(String str, String str2, String str3, String str4, List<Row> list, long j) {
            this(str, str2, str3, str4, r5, r6, r7, PanelStyle.FLAT, null);
            List singletonList;
            RefreshPolicy none;
            List emptyList = Collections.emptyList();
            if (list.isEmpty()) {
                singletonList = Collections.emptyList();
            } else {
                singletonList = Collections.singletonList(new Section(null, list));
            }
            if (j > 0) {
                none = RefreshPolicy.fullScreen(j);
            } else {
                none = RefreshPolicy.none();
            }
        }

        public Screen(String str, String str2, String str3, String str4, List<StatusBlock> list, List<Section> list2) {
            this(str, str2, str3, str4, list, list2, RefreshPolicy.none(), PanelStyle.FLAT, null);
        }

        public Screen(String str, String str2, String str3, String str4, List<StatusBlock> list, List<Section> list2, RefreshPolicy refreshPolicy) {
            this(str, str2, str3, str4, list, list2, refreshPolicy, PanelStyle.FLAT, null);
        }

        public Screen(String str, String str2, String str3, String str4, List<StatusBlock> list, List<Section> list2, RefreshPolicy refreshPolicy, PanelStyle panelStyle) {
            this(str, str2, str3, str4, list, list2, refreshPolicy, panelStyle, null);
        }

        public Screen(String str, String str2, String str3, String str4, List<StatusBlock> list, List<Section> list2, RefreshPolicy refreshPolicy, PanelStyle panelStyle, CommandRow commandRow) {
            this(str, str2, str3, str4, list, list2, refreshPolicy, panelStyle, commandRow, true);
        }

        public Screen(String str, String str2, String str3, String str4, List<StatusBlock> list, List<Section> list2, RefreshPolicy refreshPolicy, PanelStyle panelStyle, CommandRow commandRow, boolean z) {
            this.toolbarTitle = str;
            this.headerBadge = str2;
            this.headerTitle = str3;
            this.headerSummary = str4;
            this.statusBlocks = Collections.unmodifiableList(new ArrayList(list));
            this.sections = Collections.unmodifiableList(new ArrayList(list2));
            this.refreshPolicy = refreshPolicy == null ? RefreshPolicy.none() : refreshPolicy;
            this.panelStyle = panelStyle == null ? PanelStyle.FLAT : panelStyle;
            this.primaryAction = commandRow;
            this.restartActionVisible = z;
        }

        public boolean isRestartActionVisible() {
            return this.restartActionVisible;
        }

        public String getToolbarTitle() {
            return this.toolbarTitle;
        }

        public String getHeaderBadge() {
            return this.headerBadge;
        }

        public String getHeaderTitle() {
            return this.headerTitle;
        }

        public String getHeaderSummary() {
            return this.headerSummary;
        }

        public List<StatusBlock> getStatusBlocks() {
            return this.statusBlocks;
        }

        public List<Section> getSections() {
            return this.sections;
        }

        public RefreshPolicy getRefreshPolicy() {
            return this.refreshPolicy;
        }

        public PanelStyle getPanelStyle() {
            return this.panelStyle;
        }

        public CommandRow getPrimaryAction() {
            return this.primaryAction;
        }

        public long getRefreshIntervalMs() {
            return this.refreshPolicy.getIntervalMs();
        }

        public List<Row> getRows() {
            ArrayList arrayList = new ArrayList();
            Iterator<Section> it = this.sections.iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().getItems());
            }
            return Collections.unmodifiableList(arrayList);
        }
    }

    public static abstract class Row {
        private final String badge;
        private final boolean enabled;
        private final PreviewSpec previewSpec;
        private final String summary;
        private final CharSequence title;

        protected Row(CharSequence charSequence, String str, boolean z) {
            this(charSequence, str, z, null, null);
        }

        protected Row(CharSequence charSequence, String str, boolean z, PreviewSpec previewSpec) {
            this(charSequence, str, z, previewSpec, null);
        }

        protected Row(CharSequence charSequence, String str, boolean z, PreviewSpec previewSpec, String str2) {
            this.title = charSequence;
            this.summary = str;
            this.enabled = z;
            this.previewSpec = previewSpec;
            this.badge = str2;
        }

        public CharSequence getTitle() {
            return this.title;
        }

        public String getSummary() {
            return this.summary;
        }

        public boolean isEnabled() {
            return this.enabled;
        }

        public PreviewSpec getPreviewSpec() {
            return this.previewSpec;
        }

        public String getBadge() {
            return this.badge;
        }
    }

    public static class NavigationRow extends Row {
        private final Runnable action;
        private final boolean showChevron;
        private final String trailingText;

        public NavigationRow(CharSequence charSequence, String str, boolean z, Runnable runnable) {
            this(charSequence, str, null, z, runnable, null, true);
        }

        public NavigationRow(CharSequence charSequence, String str, String str2, boolean z, Runnable runnable) {
            this(charSequence, str, str2, z, runnable, null, true);
        }

        public NavigationRow(CharSequence charSequence, String str, String str2, boolean z, Runnable runnable, boolean z2) {
            this(charSequence, str, str2, z, runnable, null, z2);
        }

        public NavigationRow(CharSequence charSequence, String str, String str2, boolean z, Runnable runnable, PreviewSpec previewSpec) {
            this(charSequence, str, str2, z, runnable, previewSpec, true);
        }

        public NavigationRow(CharSequence charSequence, String str, String str2, boolean z, Runnable runnable, PreviewSpec previewSpec, boolean z2) {
            super(charSequence, str, z, previewSpec);
            this.action = runnable;
            this.trailingText = str2;
            this.showChevron = z2;
        }

        public Runnable getAction() {
            return this.action;
        }

        public String getTrailingText() {
            return this.trailingText;
        }

        public boolean shouldShowChevron() {
            return this.showChevron;
        }
    }

    public static class ToggleRow extends Row {
        private final boolean checked;
        private final ToggleAction toggleAction;

        public ToggleRow(CharSequence charSequence, String str, boolean z, boolean z2, ToggleAction toggleAction) {
            this(charSequence, str, z, z2, toggleAction, null, null);
        }

        public ToggleRow(CharSequence charSequence, String str, String str2, boolean z, boolean z2, ToggleAction toggleAction) {
            this(charSequence, str, z, z2, toggleAction, null, str2);
        }

        public ToggleRow(CharSequence charSequence, String str, boolean z, boolean z2, ToggleAction toggleAction, PreviewSpec previewSpec) {
            this(charSequence, str, z, z2, toggleAction, previewSpec, null);
        }

        public ToggleRow(CharSequence charSequence, String str, boolean z, boolean z2, ToggleAction toggleAction, PreviewSpec previewSpec, String str2) {
            super(charSequence, str, z, previewSpec, str2);
            this.checked = z2;
            this.toggleAction = toggleAction;
        }

        public boolean isChecked() {
            return this.checked;
        }

        public ToggleAction getToggleAction() {
            return this.toggleAction;
        }
    }

    public static class RadioRow extends Row {
        private final boolean checked;
        private final Drawable iconDrawable;
        private final Runnable selectAction;

        public RadioRow(CharSequence charSequence, String str, boolean z, boolean z2, Runnable runnable) {
            this(charSequence, str, z, z2, runnable, null);
        }

        public RadioRow(CharSequence charSequence, String str, boolean z, boolean z2, Runnable runnable, Drawable drawable) {
            super(charSequence, str, z);
            this.checked = z2;
            this.selectAction = runnable;
            this.iconDrawable = drawable;
        }

        public boolean isChecked() {
            return this.checked;
        }

        public Runnable getSelectAction() {
            return this.selectAction;
        }

        public Drawable getIconDrawable() {
            return this.iconDrawable;
        }
    }

    public static class SelectorRow extends Row {
        private final Runnable action;
        private final String currentValue;

        public SelectorRow(CharSequence charSequence, String str, String str2, boolean z, Runnable runnable) {
            this(charSequence, str, str2, z, runnable, null);
        }

        public SelectorRow(CharSequence charSequence, String str, String str2, boolean z, Runnable runnable, PreviewSpec previewSpec) {
            super(charSequence, str, z, previewSpec);
            this.currentValue = str2;
            this.action = runnable;
        }

        public String getCurrentValue() {
            return this.currentValue;
        }

        public Runnable getAction() {
            return this.action;
        }
    }

    public static class DetailRow extends Row {
        private final boolean monospace;

        public DetailRow(CharSequence charSequence, String str, boolean z) {
            this(charSequence, str, z, false);
        }

        public DetailRow(CharSequence charSequence, String str, boolean z, boolean z2) {
            super(charSequence, str, z);
            this.monospace = z2;
        }

        public boolean isMonospace() {
            return this.monospace;
        }
    }

    public static class CommandRow extends Row {
        private final Runnable action;
        private final boolean animating;
        private final Drawable iconDrawable;

        public CommandRow(CharSequence charSequence, String str, boolean z, Runnable runnable) {
            this(charSequence, str, z, runnable, null, null, false);
        }

        public CommandRow(CharSequence charSequence, String str, boolean z, Runnable runnable, PreviewSpec previewSpec) {
            this(charSequence, str, z, runnable, previewSpec, null, false);
        }

        public CommandRow(CharSequence charSequence, String str, boolean z, Runnable runnable, PreviewSpec previewSpec, Drawable drawable) {
            this(charSequence, str, z, runnable, previewSpec, drawable, false);
        }

        public CommandRow(CharSequence charSequence, String str, boolean z, Runnable runnable, PreviewSpec previewSpec, Drawable drawable, boolean z2) {
            super(charSequence, str, z, previewSpec);
            this.action = runnable;
            this.iconDrawable = drawable;
            this.animating = z2;
        }

        public Runnable getAction() {
            return this.action;
        }

        public Drawable getIconDrawable() {
            return this.iconDrawable;
        }

        public boolean isAnimating() {
            return this.animating;
        }
    }

    public static class PrimaryCommandRow extends CommandRow {
        public PrimaryCommandRow(CharSequence charSequence, String str, boolean z, Runnable runnable) {
            this(charSequence, str, z, runnable, false);
        }

        public PrimaryCommandRow(CharSequence charSequence, String str, boolean z, Runnable runnable, boolean z2) {
            super(charSequence, str, z, runnable, null, null, z2);
        }

        public PrimaryCommandRow(CharSequence charSequence, String str, boolean z, Runnable runnable, Drawable drawable) {
            this(charSequence, str, z, runnable, drawable, false);
        }

        public PrimaryCommandRow(CharSequence charSequence, String str, boolean z, Runnable runnable, Drawable drawable, boolean z2) {
            super(charSequence, str, z, runnable, null, drawable, z2);
        }
    }

    public static final class DangerRow extends CommandRow {
        private final String confirmMessage;
        private final String confirmTitle;

        public DangerRow(CharSequence charSequence, String str, boolean z, Runnable runnable, String str2, String str3) {
            super(charSequence, str, z, runnable);
            this.confirmTitle = str2;
            this.confirmMessage = str3;
        }

        public String getConfirmTitle() {
            return this.confirmTitle;
        }

        public String getConfirmMessage() {
            return this.confirmMessage;
        }
    }

    public static final class ActionRow extends Row {
        private final Runnable action;
        private final boolean showChevron;

        public ActionRow(CharSequence charSequence, String str, boolean z, Runnable runnable) {
            this(charSequence, str, z, true, runnable, null);
        }

        public ActionRow(CharSequence charSequence, String str, boolean z, boolean z2, Runnable runnable) {
            this(charSequence, str, z, z2, runnable, null);
        }

        public ActionRow(CharSequence charSequence, String str, boolean z, Runnable runnable, PreviewSpec previewSpec) {
            this(charSequence, str, z, true, runnable, previewSpec);
        }

        public ActionRow(CharSequence charSequence, String str, boolean z, boolean z2, Runnable runnable, PreviewSpec previewSpec) {
            super(charSequence, str, z, previewSpec);
            this.action = runnable;
            this.showChevron = z2;
        }

        public Runnable getAction() {
            return this.action;
        }

        public boolean shouldShowChevron() {
            return this.showChevron;
        }
    }

    public static final class InfoRow extends Row {
        public InfoRow(CharSequence charSequence, String str, boolean z) {
            super(charSequence, str, z);
        }

        public InfoRow(CharSequence charSequence, String str, boolean z, PreviewSpec previewSpec) {
            super(charSequence, str, z, previewSpec);
        }
    }

    public static final class SwitchRow extends Row {
        private final boolean checked;
        private final ToggleAction toggleAction;

        public SwitchRow(CharSequence charSequence, String str, boolean z, boolean z2, ToggleAction toggleAction) {
            this(charSequence, str, z, z2, toggleAction, null);
        }

        public SwitchRow(CharSequence charSequence, String str, boolean z, boolean z2, ToggleAction toggleAction, PreviewSpec previewSpec) {
            super(charSequence, str, z, previewSpec);
            this.checked = z2;
            this.toggleAction = toggleAction;
        }

        public boolean isChecked() {
            return this.checked;
        }

        public ToggleAction getToggleAction() {
            return this.toggleAction;
        }
    }

    private GboardPatchesSettingsContract() {
    }
}
