package com.heytap.health.video.timeline;

import android.content.Context;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.ThumbnailDataSource;
import com.heytap.health.video.model.SeekMode;
import com.heytap.health.video.timeline.DefaultTimelineSession;
import com.oplus.aiunit.vision.ThumbnailFrame;
import com.oplus.aiunit.vision.TimelineSpec;
import com.oplus.aiunit.vision.TimelineState;
import com.oplus.aiunit.vision.chn;
import com.oplus.aiunit.vision.ihj;
import com.oplus.aiunit.vision.jhn;
import com.oplus.aiunit.vision.kcn;
import com.oplus.aiunit.vision.mq3;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.ygn;
import com.oplus.aiunit.vision.zho;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u0000 _2\u00020\u0001:\u0001'B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ>\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010#\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130!H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010\nJ\u000f\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010\nJ\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00104R\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00106R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00109R\u001c\u0010>\u001a\n <*\u0004\u0018\u00010;0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010=R\u0014\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010@R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001a0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0F8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010RR\u0016\u0010^\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010V¨\u0006`"}, d2 = {"Lcom/heytap/health/video/timeline/DefaultTimelineSession;", "Lcom/oplus/aiunit/vision/jhn;", "Landroid/content/Context;", "context", "Lcom/heytap/health/video/api/ThumbnailDataSource;", "thumbnailSource", "<init>", "(Landroid/content/Context;Lcom/heytap/health/video/api/ThumbnailDataSource;)V", "", CmcdData.STREAMING_FORMAT_SS, "()V", "", "requestId", "Lcom/oplus/aiunit/vision/qhn;", "squareSpec", "", "durationMs", "startIndex", "", "Lcom/oplus/aiunit/vision/icn;", "existingFrames", "x", "(ILcom/oplus/aiunit/vision/qhn;JILjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scrollPx", "viewportWidthPx", "spec", "Lcom/oplus/aiunit/vision/uhn;", "state", "v", "(IILcom/oplus/aiunit/vision/qhn;Lcom/oplus/aiunit/vision/uhn;)J", "timeMs", "t", "(J)V", "", "frames", "u", "(ILjava/util/List;)V", "w", "(Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qhn;)V", "Lcom/oplus/aiunit/vision/zho;", "player", "d", "(Lcom/oplus/aiunit/vision/zho;)V", "b", "c", "Lcom/oplus/aiunit/vision/ygn;", NotificationCompat.CATEGORY_EVENT, "e", "(Lcom/oplus/aiunit/vision/ygn;)V", "release", "Lcom/heytap/health/video/api/ThumbnailDataSource;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "loadGeneration", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "thumbnailExecutor", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "thumbnailDispatcher", "Lkotlinx/coroutines/flow/MutableStateFlow;", "f", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_state", "Lkotlinx/coroutines/flow/StateFlow;", "g", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/zho;", "boundPlayer", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/qhn;", "currentSpec", "j", "J", "lastSeekDispatchUptimeMs", "", "k", "Z", "hostPaused", CmcdData.STREAM_TYPE_LIVE, "I", "expectedSegmentCount", CmcdData.OBJECT_TYPE_MANIFEST, "cachedDurationMs", "n", "loadSoftStopped", "o", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultTimelineSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTimelineSession.kt\ncom/heytap/health/video/timeline/DefaultTimelineSession\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,406:1\n230#2,5:407\n230#2,5:412\n230#2,5:417\n230#2,5:422\n230#2,5:427\n230#2,5:432\n230#2,5:437\n230#2,5:442\n230#2,5:447\n230#2,5:452\n1869#3,2:457\n1#4:459\n*S KotlinDebug\n*F\n+ 1 DefaultTimelineSession.kt\ncom/heytap/health/video/timeline/DefaultTimelineSession\n*L\n95#1:407,5\n183#1:412,5\n191#1:417,5\n199#1:422,5\n217#1:427,5\n225#1:432,5\n229#1:437,5\n279#1:442,5\n328#1:447,5\n342#1:452,5\n394#1:457,2\n*E\n"})
/* loaded from: classes10.dex */
public final class DefaultTimelineSession implements jhn {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ThumbnailDataSource thumbnailSource;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger loadGeneration;

    /* renamed from: d, reason: from kotlin metadata */
    public final ExecutorService thumbnailExecutor;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ExecutorCoroutineDispatcher thumbnailDispatcher;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<TimelineState> _state;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<TimelineState> state;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public zho boundPlayer;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public TimelineSpec currentSpec;

    /* renamed from: j, reason: from kotlin metadata */
    public long lastSeekDispatchUptimeMs;

    /* renamed from: k, reason: from kotlin metadata */
    public volatile boolean hostPaused;

    /* renamed from: l, reason: from kotlin metadata */
    public int expectedSegmentCount;

    /* renamed from: m, reason: from kotlin metadata */
    public long cachedDurationMs;

    /* renamed from: n, reason: from kotlin metadata */
    public volatile boolean loadSoftStopped;

    public DefaultTimelineSession(@NotNull Context context, @NotNull ThumbnailDataSource thumbnailSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(thumbnailSource, "thumbnailSource");
        this.thumbnailSource = thumbnailSource;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.loadGeneration = new AtomicInteger(0);
        ExecutorService thumbnailExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.oplus.aiunit.vision.eh5
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return DefaultTimelineSession.y(runnable);
            }
        });
        this.thumbnailExecutor = thumbnailExecutor;
        Intrinsics.checkNotNullExpressionValue(thumbnailExecutor, "thumbnailExecutor");
        this.thumbnailDispatcher = ExecutorsKt.from(thumbnailExecutor);
        MutableStateFlow<TimelineState> MutableStateFlow = StateFlowKt.MutableStateFlow(new TimelineState(0L, null, 0L, false, 0, null, false, 127, null));
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    public static final Thread y(Runnable runnable) {
        Thread thread = new Thread(runnable, "timeline-thumbnail");
        thread.setDaemon(true);
        return thread;
    }

    @Override // com.oplus.aiunit.vision.jhn
    public void a(@NotNull TimelineSpec spec) {
        DefaultTimelineSession defaultTimelineSession = this;
        Intrinsics.checkNotNullParameter(spec, "spec");
        defaultTimelineSession.hostPaused = false;
        int iIncrementAndGet = defaultTimelineSession.loadGeneration.incrementAndGet();
        defaultTimelineSession.loadSoftStopped = false;
        int iC = kcn.a.c(spec.getThumbWidthPx(), spec.getThumbHeightPx());
        TimelineSpec timelineSpecB = TimelineSpec.b(spec, null, 0L, iC, iC, 3, null);
        defaultTimelineSession.currentSpec = timelineSpecB;
        defaultTimelineSession.w(defaultTimelineSession._state.getValue().f());
        defaultTimelineSession.expectedSegmentCount = 0;
        defaultTimelineSession.cachedDurationMs = 0L;
        MutableStateFlow<TimelineState> mutableStateFlow = defaultTimelineSession._state;
        while (true) {
            TimelineState value = mutableStateFlow.getValue();
            if (mutableStateFlow.compareAndSet(value, TimelineState.b(value, 0L, null, 0L, false, iC, CollectionsKt.emptyList(), true, 15, null))) {
                BuildersKt__Builders_commonKt.launch$default(defaultTimelineSession.scope, null, null, new DefaultTimelineSession$load$2(defaultTimelineSession, iIncrementAndGet, timelineSpecB, spec, iC, null), 3, null);
                return;
            }
            defaultTimelineSession = this;
        }
    }

    @Override // com.oplus.aiunit.vision.jhn
    public void b() {
        if (this.hostPaused) {
            return;
        }
        this.hostPaused = true;
        tho.d("DefaultTimelineSession", "onHostPause loading=" + this._state.getValue().getLoading() + " thumbs=" + this._state.getValue().f().size() + "/" + this.expectedSegmentCount);
        BuildersKt__Builders_commonKt.launch$default(this.scope, this.thumbnailDispatcher, null, new DefaultTimelineSession$onHostPause$1(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.jhn
    public void c() {
        if (this.hostPaused) {
            this.hostPaused = false;
            TimelineSpec timelineSpec = this.currentSpec;
            if (timelineSpec == null) {
                return;
            }
            TimelineState value = this._state.getValue();
            if (!value.getLoading() || this.expectedSegmentCount <= 0 || value.f().size() >= this.expectedSegmentCount) {
                tho.d("DefaultTimelineSession", "onHostResume no pending thumbnail load");
                return;
            }
            int iIncrementAndGet = this.loadGeneration.incrementAndGet();
            this.loadSoftStopped = false;
            tho.d("DefaultTimelineSession", "onHostResume continue from " + value.f().size() + "/" + this.expectedSegmentCount + " request=" + iIncrementAndGet);
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new DefaultTimelineSession$onHostResume$1(this, iIncrementAndGet, timelineSpec, value, null), 3, null);
        }
    }

    @Override // com.oplus.aiunit.vision.jhn
    public void d(@Nullable zho player) {
        this.boundPlayer = player;
    }

    @Override // com.oplus.aiunit.vision.jhn
    public void e(@NotNull ygn event) {
        TimelineState value;
        TimelineState value2;
        TimelineState value3;
        TimelineState value4;
        Intrinsics.checkNotNullParameter(event, "event");
        TimelineSpec timelineSpec = this.currentSpec;
        if (timelineSpec == null) {
            return;
        }
        TimelineState value5 = this._state.getValue();
        if (event instanceof ygn.ScrubMove) {
            ygn.ScrubMove scrubMove = (ygn.ScrubMove) event;
            long jV = v(scrubMove.getScrollPx(), scrubMove.getViewportWidthPx(), timelineSpec, value5);
            MutableStateFlow<TimelineState> mutableStateFlow = this._state;
            do {
                value4 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value4, TimelineState.b(value4, 0L, null, jV, false, 0, null, false, 123, null)));
            t(jV);
            zho zhoVar = this.boundPlayer;
            if (zhoVar != null) {
                zhoVar.q(jV, SeekMode.PREVIEW);
                return;
            }
            return;
        }
        boolean z = event instanceof ygn.ScrubEnd;
        if (!z && !(event instanceof ygn.FlingSettled)) {
            if (event instanceof ygn.SetIndicator) {
                long jA = value5.getTrim().a(((ygn.SetIndicator) event).getTimeMs(), value5.getDurationMs());
                MutableStateFlow<TimelineState> mutableStateFlow2 = this._state;
                do {
                    value3 = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value3, TimelineState.b(value3, 0L, null, jA, false, 0, null, false, 123, null)));
                return;
            }
            if (!(event instanceof ygn.SetTrim)) {
                throw new NoWhenBranchMatchedException();
            }
            MutableStateFlow<TimelineState> mutableStateFlow3 = this._state;
            do {
                value2 = mutableStateFlow3.getValue();
            } while (!mutableStateFlow3.compareAndSet(value2, TimelineState.b(value2, 0L, ((ygn.SetTrim) event).getTrim(), 0L, false, 0, null, false, 125, null)));
            return;
        }
        int viewportWidthPx = 0;
        int scrollPx = z ? ((ygn.ScrubEnd) event).getScrollPx() : event instanceof ygn.FlingSettled ? ((ygn.FlingSettled) event).getScrollPx() : 0;
        if (z) {
            viewportWidthPx = ((ygn.ScrubEnd) event).getViewportWidthPx();
        } else if (event instanceof ygn.FlingSettled) {
            viewportWidthPx = ((ygn.FlingSettled) event).getViewportWidthPx();
        }
        long jV2 = v(scrollPx, viewportWidthPx, timelineSpec, value5);
        MutableStateFlow<TimelineState> mutableStateFlow4 = this._state;
        do {
            value = mutableStateFlow4.getValue();
        } while (!mutableStateFlow4.compareAndSet(value, TimelineState.b(value, 0L, null, jV2, false, 0, null, false, 115, null)));
        zho zhoVar2 = this.boundPlayer;
        if (zhoVar2 != null) {
            zhoVar2.q(jV2, SeekMode.PRECISE);
        }
        zho zhoVar3 = this.boundPlayer;
        if (zhoVar3 != null) {
            zhoVar3.g();
        }
    }

    @Override // com.oplus.aiunit.vision.jhn
    @NotNull
    public StateFlow<TimelineState> getState() {
        return this.state;
    }

    @Override // com.oplus.aiunit.vision.jhn
    public void release() {
        this.hostPaused = false;
        this.loadSoftStopped = false;
        this.expectedSegmentCount = 0;
        this.cachedDurationMs = 0L;
        this.loadGeneration.incrementAndGet();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.thumbnailExecutor.shutdown();
        s();
        w(this._state.getValue().f());
        this._state.setValue(new TimelineState(0L, null, 0L, false, 0, null, false, 127, null));
        this.boundPlayer = null;
        this.currentSpec = null;
    }

    public final void s() {
        ThumbnailDataSource thumbnailDataSource = this.thumbnailSource;
        if (thumbnailDataSource instanceof mq3) {
            ((mq3) thumbnailDataSource).e();
        } else if (thumbnailDataSource instanceof ihj) {
            ((ihj) thumbnailDataSource).e();
        } else if (thumbnailDataSource instanceof re8) {
            ((re8) thumbnailDataSource).e();
        }
    }

    public final void t(long timeMs) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - this.lastSeekDispatchUptimeMs < 20) {
            return;
        }
        this.lastSeekDispatchUptimeMs = jUptimeMillis;
    }

    public final void u(int requestId, List<ThumbnailFrame> frames) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getMain().getImmediate(), null, new DefaultTimelineSession$emitThumbnailProgress$1(requestId, this, new ArrayList(frames), null), 2, null);
    }

    public final long v(int scrollPx, int viewportWidthPx, TimelineSpec spec, TimelineState state) {
        return state.getTrim().a(chn.a.d(scrollPx, viewportWidthPx, state.getSegmentWidthPx(), state.getDurationMs(), spec.getStepMs()), state.getDurationMs());
    }

    public final void w(List<ThumbnailFrame> frames) {
        for (ThumbnailFrame thumbnailFrame : frames) {
            if (!thumbnailFrame.getBitmap().isRecycled()) {
                thumbnailFrame.getBitmap().recycle();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(int i, TimelineSpec timelineSpec, long j, int i2, List<ThumbnailFrame> list, Continuation<? super Unit> continuation) {
        DefaultTimelineSession$runThumbnailLoad$1 defaultTimelineSession$runThumbnailLoad$1;
        long j2;
        List list2;
        long j3;
        int i3;
        TimelineState value;
        int i4 = i;
        if (continuation instanceof DefaultTimelineSession$runThumbnailLoad$1) {
            defaultTimelineSession$runThumbnailLoad$1 = (DefaultTimelineSession$runThumbnailLoad$1) continuation;
            int i5 = defaultTimelineSession$runThumbnailLoad$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                defaultTimelineSession$runThumbnailLoad$1.label = i5 - Integer.MIN_VALUE;
            } else {
                defaultTimelineSession$runThumbnailLoad$1 = new DefaultTimelineSession$runThumbnailLoad$1(this, continuation);
            }
        }
        DefaultTimelineSession$runThumbnailLoad$1 defaultTimelineSession$runThumbnailLoad$12 = defaultTimelineSession$runThumbnailLoad$1;
        Object obj = defaultTimelineSession$runThumbnailLoad$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = defaultTimelineSession$runThumbnailLoad$12.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            int iC = chn.a.c(j, timelineSpec.getStepMs());
            this.expectedSegmentCount = iC;
            this.cachedDurationMs = j;
            if (i2 >= iC) {
                if (i4 != this.loadGeneration.get()) {
                    return Unit.INSTANCE;
                }
                MutableStateFlow<TimelineState> mutableStateFlow = this._state;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, TimelineState.b(value, j, null, 0L, false, 0, list, false, 30, null)));
                return Unit.INSTANCE;
            }
            List mutableList = CollectionsKt.toMutableList((Collection) list);
            int i7 = iC - i2;
            long[] jArr = new long[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                jArr[i8] = (i2 + i8) * timelineSpec.getStepMs() * 1000;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int thumbWidthPx = timelineSpec.getThumbWidthPx();
            ExecutorCoroutineDispatcher executorCoroutineDispatcher = this.thumbnailDispatcher;
            DefaultTimelineSession$runThumbnailLoad$3 defaultTimelineSession$runThumbnailLoad$3 = new DefaultTimelineSession$runThumbnailLoad$3(this, timelineSpec, jArr, thumbWidthPx, i4, i2, mutableList, null);
            defaultTimelineSession$runThumbnailLoad$12.L$0 = SpillingKt.nullOutSpilledVariable(timelineSpec);
            defaultTimelineSession$runThumbnailLoad$12.L$1 = SpillingKt.nullOutSpilledVariable(list);
            defaultTimelineSession$runThumbnailLoad$12.L$2 = mutableList;
            defaultTimelineSession$runThumbnailLoad$12.L$3 = SpillingKt.nullOutSpilledVariable(jArr);
            defaultTimelineSession$runThumbnailLoad$12.I$0 = i4;
            defaultTimelineSession$runThumbnailLoad$12.J$0 = j;
            defaultTimelineSession$runThumbnailLoad$12.I$1 = i2;
            defaultTimelineSession$runThumbnailLoad$12.I$2 = iC;
            defaultTimelineSession$runThumbnailLoad$12.I$3 = i7;
            j2 = jCurrentTimeMillis;
            defaultTimelineSession$runThumbnailLoad$12.J$1 = j2;
            defaultTimelineSession$runThumbnailLoad$12.I$4 = thumbWidthPx;
            defaultTimelineSession$runThumbnailLoad$12.label = 1;
            if (BuildersKt.withContext(executorCoroutineDispatcher, defaultTimelineSession$runThumbnailLoad$3, defaultTimelineSession$runThumbnailLoad$12) == coroutine_suspended) {
                return coroutine_suspended;
            }
            list2 = mutableList;
            j3 = j;
            i3 = iC;
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = defaultTimelineSession$runThumbnailLoad$12.J$1;
            i3 = defaultTimelineSession$runThumbnailLoad$12.I$2;
            long j4 = defaultTimelineSession$runThumbnailLoad$12.J$0;
            int i9 = defaultTimelineSession$runThumbnailLoad$12.I$0;
            list2 = (List) defaultTimelineSession$runThumbnailLoad$12.L$2;
            ResultKt.throwOnFailure(obj);
            j3 = j4;
            i4 = i9;
        }
        if (i4 != this.loadGeneration.get()) {
            return Unit.INSTANCE;
        }
        if (this.loadSoftStopped || this.hostPaused) {
            long j5 = j3;
            this.loadSoftStopped = false;
            MutableStateFlow<TimelineState> mutableStateFlow2 = this._state;
            while (true) {
                TimelineState value2 = mutableStateFlow2.getValue();
                long j6 = j5;
                if (mutableStateFlow2.compareAndSet(value2, TimelineState.b(value2, j6, null, 0L, false, 0, CollectionsKt.toList(list2), true, 30, null))) {
                    tho.d("DefaultTimelineSession", "timeline load soft-stopped request=" + i4 + " frames=" + list2.size() + "/" + i3);
                    return Unit.INSTANCE;
                }
                j5 = j6;
            }
        } else {
            MutableStateFlow<TimelineState> mutableStateFlow3 = this._state;
            while (true) {
                TimelineState value3 = mutableStateFlow3.getValue();
                long j7 = j3;
                if (mutableStateFlow3.compareAndSet(value3, TimelineState.b(value3, j3, null, 0L, false, 0, CollectionsKt.toList(list2), false, 30, null))) {
                    tho.d("DefaultTimelineSession", "timeline load done request=" + i4 + " frames=" + list2.size() + "/" + i3 + " durationMs=" + j7 + " elapsedMs=" + (System.currentTimeMillis() - j2));
                    return Unit.INSTANCE;
                }
                j3 = j7;
            }
        }
    }
}
