package com.heytap.health.videosdk;

import android.view.Surface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.file.model.Constant;
import com.heytap.health.videosdk.PlayManager;
import com.heytap.health.videosdk.PlayerState;
import com.heytap.health.videosdk.Step;
import com.heytap.health.videosdk.config.OutConfig;
import com.heytap.health.videosdk.proxy.FFMpegProxy;
import com.heytap.health.videosdk.utils.FFMpegUtils;
import com.heytap.health.videosdk.utils.LogHelper;
import com.heytap.health.videosdk.utils.MediaScope;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u00015B\u0005¢\u0006\u0002\u0010\u0002J:\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0012\u0010%\u001a\u00020\u00182\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020\u0018H\u0016J\"\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020-2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010.\u001a\u00020\u0018H\u0016J\u0018\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020(H\u0016J\b\u00101\u001a\u00020\u0018H\u0016J\b\u00102\u001a\u00020\u0018H\u0016J\b\u00103\u001a\u00020\u0018H\u0016J\u0010\u00104\u001a\u00020\u00182\u0006\u0010,\u001a\u00020-H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015¨\u00066"}, d2 = {"Lcom/heytap/health/videosdk/PlayManager;", "Lcom/heytap/health/videosdk/IPaly;", "()V", "TAG", "", "callCutting", "", "callStop", "iPalyListener", "Lcom/heytap/health/videosdk/IPalyListener;", "mProxy", "seekDoneFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "getSeekDoneFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "seekDoneFlow$delegate", "Lkotlin/Lazy;", "seekFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/heytap/health/videosdk/PlayManager$SeekBean;", "getSeekFlow", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "seekFlow$delegate", "cutting", "", "srcPath", Constant.DEST_PATH, "startTime", "", "endTime", "outConfig", "Lcom/heytap/health/videosdk/config/OutConfig;", "cb", "Lcom/heytap/health/videosdk/utils/FFMpegUtils$VideoCuttingInterface;", "getCurrTimestamp", "getPlayerState", "Lcom/heytap/health/videosdk/PlayerState;", "init", "nextStep", "step", "Lcom/heytap/health/videosdk/Step;", "pause", "prepare", "path", "surface", "Landroid/view/Surface;", "resume", "seekTo", "seekTime", TtmlNode.START, "stop", "surfaceDestroy", "surfaceReCreate", "SeekBean", "sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes10.dex */
public final class PlayManager implements IPaly {
    private boolean callCutting;
    private boolean callStop;

    @Nullable
    private IPalyListener iPalyListener;
    private IPaly mProxy;

    @NotNull
    private final String TAG = "PlayManager";

    /* renamed from: seekDoneFlow$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy seekDoneFlow = LazyKt.lazy(new Function0<MutableStateFlow<Boolean>>() { // from class: com.heytap.health.videosdk.PlayManager$seekDoneFlow$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MutableStateFlow<Boolean> invoke() {
            return StateFlowKt.MutableStateFlow(Boolean.TRUE);
        }
    });

    /* renamed from: seekFlow$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy seekFlow = LazyKt.lazy(new Function0<MutableSharedFlow<SeekBean>>() { // from class: com.heytap.health.videosdk.PlayManager$seekFlow$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MutableSharedFlow<PlayManager.SeekBean> invoke() {
            MutableSharedFlow<PlayManager.SeekBean> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 0, BufferOverflow.DROP_OLDEST);
            BuildersKt__Builders_commonKt.launch$default(MediaScope.INSTANCE, Dispatchers.getDefault(), null, new PlayManager$seekFlow$2$1$1(MutableSharedFlow, this.this$0, null), 2, null);
            return MutableSharedFlow;
        }
    });

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/videosdk/PlayManager$SeekBean;", "", "seekTime", "", "nextStep", "Lcom/heytap/health/videosdk/Step;", "(JLcom/heytap/health/videosdk/Step;)V", "getNextStep", "()Lcom/heytap/health/videosdk/Step;", "getSeekTime", "()J", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class SeekBean {

        @NotNull
        private final Step nextStep;
        private final long seekTime;

        public SeekBean(long j, @NotNull Step nextStep) {
            Intrinsics.checkNotNullParameter(nextStep, "nextStep");
            this.seekTime = j;
            this.nextStep = nextStep;
        }

        public static /* synthetic */ SeekBean copy$default(SeekBean seekBean, long j, Step step, int i, Object obj) {
            if ((i & 1) != 0) {
                j = seekBean.seekTime;
            }
            if ((i & 2) != 0) {
                step = seekBean.nextStep;
            }
            return seekBean.copy(j, step);
        }

        /* renamed from: component1, reason: from getter */
        public final long getSeekTime() {
            return this.seekTime;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Step getNextStep() {
            return this.nextStep;
        }

        @NotNull
        public final SeekBean copy(long seekTime, @NotNull Step nextStep) {
            Intrinsics.checkNotNullParameter(nextStep, "nextStep");
            return new SeekBean(seekTime, nextStep);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SeekBean)) {
                return false;
            }
            SeekBean seekBean = (SeekBean) other;
            return this.seekTime == seekBean.seekTime && Intrinsics.areEqual(this.nextStep, seekBean.nextStep);
        }

        @NotNull
        public final Step getNextStep() {
            return this.nextStep;
        }

        public final long getSeekTime() {
            return this.seekTime;
        }

        public int hashCode() {
            return (Long.hashCode(this.seekTime) * 31) + this.nextStep.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeekBean(seekTime=" + this.seekTime + ", nextStep=" + this.nextStep + ')';
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.videosdk.PlayManager$seekTo$2", f = "PlayManager.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.videosdk.PlayManager$seekTo$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Step $nextStep;
        final /* synthetic */ long $seekTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, Step step, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$seekTime = j;
            this.$nextStep = step;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PlayManager.this.new AnonymousClass2(this.$seekTime, this.$nextStep, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PlayManager.this.getSeekFlow().resetReplayCache();
                MutableSharedFlow seekFlow = PlayManager.this.getSeekFlow();
                SeekBean seekBean = new SeekBean(this.$seekTime, this.$nextStep);
                this.label = 1;
                if (seekFlow.emit(seekBean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.videosdk.PlayManager$stop$2", f = "PlayManager.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.videosdk.PlayManager$stop$2, reason: invalid class name and case insensitive filesystem */
    public static final class C11452 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "result", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.videosdk.PlayManager$stop$2$1", f = "PlayManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.heytap.health.videosdk.PlayManager$stop$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ PlayManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PlayManager playManager, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = playManager;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                boolean z = this.Z$0;
                LogHelper.INSTANCE.i(this.this$0.TAG, "stop seekDoneFlow result:" + z);
                if (z) {
                    IPaly iPaly = this.this$0.mProxy;
                    if (iPaly == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mProxy");
                        iPaly = null;
                    }
                    iPaly.stop();
                }
                return Unit.INSTANCE;
            }

            @Nullable
            public final Object invoke(boolean z, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C11452(Continuation<? super C11452> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PlayManager.this.new C11452(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PlayManager.this.callStop = true;
                boolean zBooleanValue = ((Boolean) PlayManager.this.getSeekDoneFlow().getValue()).booleanValue();
                LogHelper.INSTANCE.i(PlayManager.this.TAG, "stop,curr seekDoneFlow:" + zBooleanValue);
                IPaly iPaly = null;
                if (zBooleanValue) {
                    IPaly iPaly2 = PlayManager.this.mProxy;
                    if (iPaly2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mProxy");
                    } else {
                        iPaly = iPaly2;
                    }
                    iPaly.stop();
                } else {
                    Flow flowOnEach = FlowKt.onEach(PlayManager.this.getSeekDoneFlow(), new AnonymousClass1(PlayManager.this, null));
                    this.label = 1;
                    if (FlowKt.collect(flowOnEach, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C11452) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableStateFlow<Boolean> getSeekDoneFlow() {
        return (MutableStateFlow) this.seekDoneFlow.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableSharedFlow<SeekBean> getSeekFlow() {
        return (MutableSharedFlow) this.seekFlow.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nextStep(Step step) {
        LogHelper.INSTANCE.i(this.TAG, "nextStep: " + step);
        if (Intrinsics.areEqual(step, Step.PauseStep.INSTANCE)) {
            pause();
        } else if (Intrinsics.areEqual(step, Step.PlayStep.INSTANCE)) {
            start();
        } else {
            Intrinsics.areEqual(step, Step.UnknownStep.INSTANCE);
        }
    }

    @Override // com.heytap.health.videosdk.IPaly
    public void cutting(@NotNull String srcPath, @NotNull String destPath, long startTime, long endTime, @Nullable OutConfig outConfig, @NotNull FFMpegUtils.VideoCuttingInterface cb) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(destPath, "destPath");
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (this.mProxy != null) {
            this.callCutting = true;
            getSeekFlow().resetReplayCache();
            IPaly iPaly = this.mProxy;
            if (iPaly == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProxy");
                iPaly = null;
            }
            iPaly.cutting(srcPath, destPath, startTime, endTime, outConfig, cb);
            this.callCutting = false;
        }
    }

    @Override // com.heytap.health.videosdk.IPaly
    public long getCurrTimestamp() {
        IPaly iPaly = this.mProxy;
        if (iPaly == null) {
            return 0L;
        }
        if (iPaly == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProxy");
            iPaly = null;
        }
        return iPaly.getCurrTimestamp();
    }

    @Override // com.heytap.health.videosdk.IPaly
    @NotNull
    public PlayerState getPlayerState() {
        IPaly iPaly = this.mProxy;
        if (iPaly == null) {
            return PlayerState.Unknown.INSTANCE;
        }
        if (iPaly == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProxy");
            iPaly = null;
        }
        return iPaly.getPlayerState();
    }

    @Override // com.heytap.health.videosdk.IPaly
    public void init(@Nullable IPalyListener iPalyListener) {
        this.iPalyListener = iPalyListener;
    }

    @Override // com.heytap.health.videosdk.IPaly
    public void pause() {
        IPaly iPaly = this.mProxy;
        if (iPaly != null) {
            if (iPaly == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProxy");
                iPaly = null;
            }
            iPaly.pause();
        }
    }

    @Override // com.heytap.health.videosdk.IPaly
    public void prepare(@NotNull String path, @NotNull Surface surface, @Nullable OutConfig outConfig) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (path.length() == 0) {
            LogHelper.INSTANCE.i(this.TAG, "prepare path is empty");
            return;
        }
        FFMpegProxy fFMpegProxy = new FFMpegProxy();
        this.mProxy = fFMpegProxy;
        fFMpegProxy.init(this.iPalyListener);
        IPaly iPaly = this.mProxy;
        if (iPaly == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mProxy");
            iPaly = null;
        }
        iPaly.prepare(path, surface, outConfig);
    }

    @Override // com.heytap.health.videosdk.IPaly
    public void resume() {
        IPaly iPaly = this.mProxy;
        if (iPaly != null) {
            if (iPaly == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProxy");
                iPaly = null;
            }
            iPaly.resume();
        }
    }

    @Override // com.heytap.health.videosdk.IPaly
    public void seekTo(long seekTime, @NotNull Step nextStep) {
        Intrinsics.checkNotNullParameter(nextStep, "nextStep");
        if (this.mProxy != null) {
            BuildersKt__Builders_commonKt.launch$default(MediaScope.INSTANCE, Dispatchers.getIO(), null, new AnonymousClass2(seekTime, nextStep, null), 2, null);
        }
    }

    @Override // com.heytap.health.videosdk.IPaly
    public void start() {
        IPaly iPaly = this.mProxy;
        if (iPaly != null) {
            if (iPaly == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProxy");
                iPaly = null;
            }
            iPaly.start();
        }
    }

    @Override // com.heytap.health.videosdk.IPaly
    public void stop() {
        if (this.mProxy != null) {
            BuildersKt__Builders_commonKt.launch$default(MediaScope.INSTANCE, Dispatchers.getIO(), null, new C11452(null), 2, null);
        }
    }

    @Override // com.heytap.health.videosdk.IPaly
    public void surfaceDestroy() {
        IPaly iPaly = this.mProxy;
        if (iPaly != null) {
            if (iPaly == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProxy");
                iPaly = null;
            }
            iPaly.surfaceDestroy();
        }
    }

    @Override // com.heytap.health.videosdk.IPaly
    public void surfaceReCreate(@NotNull Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        IPaly iPaly = this.mProxy;
        if (iPaly != null) {
            if (iPaly == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProxy");
                iPaly = null;
            }
            iPaly.surfaceReCreate(surface);
        }
    }
}
