package com.akshaykadam.pixelboard.extension.settings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.chromium.net.UrlRequest;

/* loaded from: classes.dex */
public final class GboardPatchesSettingsOrchestrator<F, I> {
    private final List<F> backStack = new ArrayList();
    private F current;
    private boolean fatal;
    private int modalCount;
    private long refreshIntervalMs;
    private int renderGeneration;
    private boolean resumed;

    public enum EffectKind {
        REQUEST_RENDER,
        APPLY_RENDER,
        APPLY_RECOVERY,
        REFRESH_DEPENDENCIES,
        SCROLL_TO_TOP,
        SCHEDULE_REFRESH,
        CANCEL_REFRESH,
        CANCEL_PENDING_RENDER,
        EXECUTE_INTENT,
        EXIT,
        SHOW_FATAL
    }

    public static final class Event<F, I> {
        private final F feature;
        private final int generation;
        private final Kind kind;
        private final List<F> path;
        private final I payload;
        private final long refreshIntervalMs;

        private enum Kind {
            RESUME,
            PAUSE,
            REQUEST_RENDER,
            OPEN,
            REPLACE_PATH,
            BACK,
            RENDER_READY,
            RENDER_FAILED,
            RECOVERY_READY,
            RECOVERY_FAILED,
            FATAL,
            FEATURE_INTENT,
            MODAL_SHOWN,
            MODAL_DISMISSED
        }

        private Event(Kind kind, F f, List<F> list, int i, long j) {
            this(kind, f, list, i, j, null);
        }

        private Event(Kind kind, F f, List<F> list, int i, long j, I i2) {
            this.kind = kind;
            this.feature = f;
            this.path = list;
            this.generation = i;
            this.refreshIntervalMs = j;
            this.payload = i2;
        }

        public static <F, I> Event<F, I> resume() {
            return simple(Kind.RESUME);
        }

        public static <F, I> Event<F, I> pause() {
            return simple(Kind.PAUSE);
        }

        public static <F, I> Event<F, I> requestRender() {
            return simple(Kind.REQUEST_RENDER);
        }

        public static <F, I> Event<F, I> open(F f) {
            return new Event<>(Kind.OPEN, f, Collections.emptyList(), 0, 0L);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
        public static <F, I> Event<F, I> replacePath(List<? extends F> list) {
            ArrayList arrayList;
            if (list == null) {
                arrayList = Collections.emptyList();
            } else {
                arrayList = new ArrayList(list);
            }
            return new Event<>(Kind.REPLACE_PATH, null, arrayList, 0, 0L);
        }

        public static <F, I> Event<F, I> back() {
            return simple(Kind.BACK);
        }

        public static <F, I> Event<F, I> renderReady(int i, long j) {
            return new Event<>(Kind.RENDER_READY, null, Collections.emptyList(), i, j);
        }

        public static <F, I> Event<F, I> renderFailed(int i) {
            return new Event<>(Kind.RENDER_FAILED, null, Collections.emptyList(), i, 0L);
        }

        public static <F, I> Event<F, I> recoveryReady(int i, long j) {
            return new Event<>(Kind.RECOVERY_READY, null, Collections.emptyList(), i, j);
        }

        public static <F, I> Event<F, I> recoveryFailed(int i) {
            return new Event<>(Kind.RECOVERY_FAILED, null, Collections.emptyList(), i, 0L);
        }

        public static <F, I> Event<F, I> fatal() {
            return simple(Kind.FATAL);
        }

        public static <F, I> Event<F, I> featureIntent(I i) {
            return new Event<>(Kind.FEATURE_INTENT, null, Collections.emptyList(), 0, 0L, i);
        }

        public static <F, I> Event<F, I> modalShown() {
            return simple(Kind.MODAL_SHOWN);
        }

        public static <F, I> Event<F, I> modalDismissed() {
            return simple(Kind.MODAL_DISMISSED);
        }

        private static <F, I> Event<F, I> simple(Kind kind) {
            return new Event<>(kind, null, Collections.emptyList(), 0, 0L);
        }
    }

    public static final class Effect<F, I> {
        private final long delayMs;
        private final F feature;
        private final int generation;
        private final EffectKind kind;
        private final I payload;

        private Effect(EffectKind effectKind, int i, F f, long j) {
            this(effectKind, i, f, j, (Object) null);
        }

        private Effect(EffectKind effectKind, int i, F f, long j, I i2) {
            this.kind = effectKind;
            this.generation = i;
            this.feature = f;
            this.delayMs = j;
            this.payload = i2;
        }

        public EffectKind getKind() {
            return this.kind;
        }

        public int getGeneration() {
            return this.generation;
        }

        public F getFeature() {
            return this.feature;
        }

        public long getDelayMs() {
            return this.delayMs;
        }

        public I getPayload() {
            return this.payload;
        }
    }

    public static final class State<F> {
        private final List<F> backStack;
        private final F current;
        private final boolean fatal;
        private final int modalCount;
        private final long refreshIntervalMs;
        private final int renderGeneration;
        private final boolean resumed;

        private State(F f, List<F> list, int i, boolean z, int i2, long j, boolean z2) {
            this.current = f;
            this.backStack = Collections.unmodifiableList(new ArrayList(list));
            this.renderGeneration = i;
            this.resumed = z;
            this.modalCount = i2;
            this.refreshIntervalMs = j;
            this.fatal = z2;
        }

        public F getCurrent() {
            return this.current;
        }

        public List<F> getBackStack() {
            return this.backStack;
        }

        public int getRenderGeneration() {
            return this.renderGeneration;
        }

        public boolean isResumed() {
            return this.resumed;
        }

        public int getModalCount() {
            return this.modalCount;
        }

        public long getRefreshIntervalMs() {
            return this.refreshIntervalMs;
        }

        public boolean isFatal() {
            return this.fatal;
        }
    }

    public static final class Transition<F, I> {
        private final List<Effect<F, I>> effects;
        private final State<F> state;

        private Transition(State<F> state, List<Effect<F, I>> list) {
            this.state = state;
            this.effects = Collections.unmodifiableList(new ArrayList(list));
        }

        public State<F> getState() {
            return this.state;
        }

        public List<Effect<F, I>> getEffects() {
            return this.effects;
        }
    }

    public synchronized Transition<F, I> accept(Event<F, I> event) {
        F remove;
        if (event == null) {
            return transition(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        if (this.fatal) {
            return transition(arrayList);
        }
        switch (((Event) event).kind.ordinal()) {
            case 0:
                this.resumed = true;
                add(arrayList, EffectKind.REFRESH_DEPENDENCIES);
                requestRender(arrayList);
                break;
            case 1:
                this.resumed = false;
                this.renderGeneration++;
                add(arrayList, EffectKind.CANCEL_PENDING_RENDER);
                cancelRefresh(arrayList);
                break;
            case 2:
                requestRender(arrayList);
                break;
            case 3:
                if (((Event) event).feature != null) {
                    if (this.current == null) {
                        this.backStack.clear();
                    } else {
                        this.backStack.add(this.current);
                    }
                    this.current = (F) ((Event) event).feature;
                    navigationEffects(arrayList);
                    break;
                }
                break;
            case 4:
                replacePath(((Event) event).path, arrayList);
                break;
            case 5:
                if (this.current == null) {
                    add(arrayList, EffectKind.EXIT);
                    break;
                } else {
                    if (this.backStack.isEmpty()) {
                        remove = null;
                    } else {
                        remove = this.backStack.remove(this.backStack.size() - 1);
                    }
                    this.current = remove;
                    navigationEffects(arrayList);
                    break;
                }
            case 6:
                if (isCurrent(((Event) event).generation)) {
                    this.refreshIntervalMs = Math.max(0L, ((Event) event).refreshIntervalMs);
                    add(arrayList, EffectKind.APPLY_RENDER);
                    cancelRefresh(arrayList);
                    scheduleRefreshIfAllowed(arrayList);
                    break;
                }
                break;
            case 7:
                if (isCurrent(((Event) event).generation)) {
                    add(arrayList, EffectKind.APPLY_RECOVERY);
                    break;
                }
                break;
            case 8:
                if (isCurrent(((Event) event).generation)) {
                    this.refreshIntervalMs = Math.max(0L, ((Event) event).refreshIntervalMs);
                    add(arrayList, EffectKind.APPLY_RECOVERY);
                    cancelRefresh(arrayList);
                    scheduleRefreshIfAllowed(arrayList);
                    break;
                }
                break;
            case 9:
                if (isCurrent(((Event) event).generation)) {
                    enterFatal(arrayList);
                    break;
                }
                break;
            case 10:
                enterFatal(arrayList);
                break;
            case 11:
                if (((Event) event).payload != null) {
                    arrayList.add(new Effect<>(EffectKind.EXECUTE_INTENT, this.renderGeneration, this.current, 0L, ((Event) event).payload));
                    break;
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                this.modalCount++;
                cancelRefresh(arrayList);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                if (this.modalCount > 0) {
                    this.modalCount--;
                }
                scheduleRefreshIfAllowed(arrayList);
                break;
        }
        return transition(arrayList);
    }

    /* renamed from: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsOrchestrator$1 */
    static /* synthetic */ class C00821 {

        /* renamed from: $SwitchMap$com$akshaykadam$pixelboard$extension$settings$GboardPatchesSettingsOrchestrator$Event$Kind */
        static final /* synthetic */ int[] f14501x972d565a;

        static {
            int[] iArr = new int[Event.Kind.values().length];
            f14501x972d565a = iArr;
            try {
                iArr[Event.Kind.RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14501x972d565a[Event.Kind.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14501x972d565a[Event.Kind.REQUEST_RENDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14501x972d565a[Event.Kind.OPEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14501x972d565a[Event.Kind.REPLACE_PATH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14501x972d565a[Event.Kind.BACK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14501x972d565a[Event.Kind.RENDER_READY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14501x972d565a[Event.Kind.RENDER_FAILED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14501x972d565a[Event.Kind.RECOVERY_READY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14501x972d565a[Event.Kind.RECOVERY_FAILED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14501x972d565a[Event.Kind.FATAL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14501x972d565a[Event.Kind.FEATURE_INTENT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14501x972d565a[Event.Kind.MODAL_SHOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14501x972d565a[Event.Kind.MODAL_DISMISSED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public synchronized State<F> snapshot() {
        return new State<>(this.current, this.backStack, this.renderGeneration, this.resumed, this.modalCount, this.refreshIntervalMs, this.fatal);
    }

    private void replacePath(List<F> list, List<Effect<F, I>> list2) {
        ArrayList arrayList = new ArrayList();
        for (F f : list) {
            if (f != null) {
                arrayList.add(f);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.backStack.clear();
        this.backStack.addAll(arrayList.subList(0, arrayList.size() - 1));
        this.current = (F) arrayList.get(arrayList.size() - 1);
        navigationEffects(list2);
    }

    private void navigationEffects(List<Effect<F, I>> list) {
        add(list, EffectKind.REFRESH_DEPENDENCIES);
        add(list, EffectKind.SCROLL_TO_TOP);
        requestRender(list);
    }

    private void requestRender(List<Effect<F, I>> list) {
        this.renderGeneration++;
        list.add(new Effect<>(EffectKind.REQUEST_RENDER, this.renderGeneration, (Object) this.current, 0L));
    }

    private void scheduleRefreshIfAllowed(List<Effect<F, I>> list) {
        if (this.resumed && this.modalCount == 0 && this.refreshIntervalMs > 0) {
            list.add(new Effect<>(EffectKind.SCHEDULE_REFRESH, this.renderGeneration, (Object) this.current, this.refreshIntervalMs));
        }
    }

    private void cancelRefresh(List<Effect<F, I>> list) {
        list.add(new Effect<>(EffectKind.CANCEL_REFRESH, this.renderGeneration, (Object) this.current, this.refreshIntervalMs));
    }

    private boolean isCurrent(int i) {
        return i == this.renderGeneration;
    }

    private void enterFatal(List<Effect<F, I>> list) {
        this.fatal = true;
        this.renderGeneration++;
        cancelRefresh(list);
        add(list, EffectKind.SHOW_FATAL);
    }

    private void add(List<Effect<F, I>> list, EffectKind effectKind) {
        list.add(new Effect<>(effectKind, this.renderGeneration, (Object) this.current, 0L));
    }

    private Transition<F, I> transition(List<Effect<F, I>> list) {
        return new Transition<>(snapshot(), list);
    }
}
