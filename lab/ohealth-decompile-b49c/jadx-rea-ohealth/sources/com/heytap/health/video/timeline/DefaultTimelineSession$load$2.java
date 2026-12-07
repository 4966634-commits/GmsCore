package com.heytap.health.video.timeline;

import com.oplus.aiunit.vision.TimelineSpec;
import com.oplus.aiunit.vision.TimelineState;
import com.oplus.aiunit.vision.VideoMetadata;
import com.oplus.aiunit.vision.chn;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.flow.MutableStateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.timeline.DefaultTimelineSession$load$2", f = "DefaultTimelineSession.kt", i = {2}, l = {104, 107, 121}, m = "invokeSuspend", n = {"meta"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nDefaultTimelineSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTimelineSession.kt\ncom/heytap/health/video/timeline/DefaultTimelineSession$load$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,406:1\n230#2,5:407\n*S KotlinDebug\n*F\n+ 1 DefaultTimelineSession.kt\ncom/heytap/health/video/timeline/DefaultTimelineSession$load$2\n*L\n113#1:407,5\n*E\n"})
/* loaded from: classes10.dex */
public final class DefaultTimelineSession$load$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $requestId;
    final /* synthetic */ TimelineSpec $spec;
    final /* synthetic */ TimelineSpec $squareSpec;
    final /* synthetic */ int $thumbSidePx;
    Object L$0;
    int label;
    final /* synthetic */ DefaultTimelineSession this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.video.timeline.DefaultTimelineSession$load$2$1", f = "DefaultTimelineSession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.video.timeline.DefaultTimelineSession$load$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ DefaultTimelineSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DefaultTimelineSession defaultTimelineSession, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = defaultTimelineSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.s();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTimelineSession$load$2(DefaultTimelineSession defaultTimelineSession, int i, TimelineSpec timelineSpec, TimelineSpec timelineSpec2, int i2, Continuation<? super DefaultTimelineSession$load$2> continuation) {
        super(2, continuation);
        this.this$0 = defaultTimelineSession;
        this.$requestId = i;
        this.$squareSpec = timelineSpec;
        this.$spec = timelineSpec2;
        this.$thumbSidePx = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultTimelineSession$load$2(this.this$0, this.$requestId, this.$squareSpec, this.$spec, this.$thumbSidePx, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00de, code lost:
    
        if (r0.x(r1, r4, r3, 0, r6, r7) == r8) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objWithContext;
        DefaultTimelineSession$load$2 defaultTimelineSession$load$2 = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = defaultTimelineSession$load$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ExecutorCoroutineDispatcher executorCoroutineDispatcher = defaultTimelineSession$load$2.this$0.thumbnailDispatcher;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(defaultTimelineSession$load$2.this$0, null);
            defaultTimelineSession$load$2.label = 1;
            if (BuildersKt.withContext(executorCoroutineDispatcher, anonymousClass1, defaultTimelineSession$load$2) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            objWithContext = obj;
            VideoMetadata videoMetadata = (VideoMetadata) objWithContext;
            if (defaultTimelineSession$load$2.$requestId == defaultTimelineSession$load$2.this$0.loadGeneration.get()) {
                return Unit.INSTANCE;
            }
            defaultTimelineSession$load$2.this$0.cachedDurationMs = videoMetadata.getDurationMs();
            defaultTimelineSession$load$2.this$0.expectedSegmentCount = chn.a.c(videoMetadata.getDurationMs(), defaultTimelineSession$load$2.$squareSpec.getStepMs());
            MutableStateFlow mutableStateFlow = defaultTimelineSession$load$2.this$0._state;
            int i2 = defaultTimelineSession$load$2.$thumbSidePx;
            while (true) {
                Object value = mutableStateFlow.getValue();
                int i3 = i2;
                if (mutableStateFlow.compareAndSet(value, TimelineState.b((TimelineState) value, videoMetadata.getDurationMs(), null, 0L, false, i3, null, true, 46, null))) {
                    break;
                }
                defaultTimelineSession$load$2 = this;
                i2 = i3;
            }
            DefaultTimelineSession defaultTimelineSession = defaultTimelineSession$load$2.this$0;
            int i4 = defaultTimelineSession$load$2.$requestId;
            TimelineSpec timelineSpec = defaultTimelineSession$load$2.$squareSpec;
            long durationMs = videoMetadata.getDurationMs();
            List listEmptyList = CollectionsKt.emptyList();
            defaultTimelineSession$load$2.L$0 = SpillingKt.nullOutSpilledVariable(videoMetadata);
            defaultTimelineSession$load$2.label = 3;
        }
        ExecutorCoroutineDispatcher executorCoroutineDispatcher2 = defaultTimelineSession$load$2.this$0.thumbnailDispatcher;
        DefaultTimelineSession$load$2$meta$1 defaultTimelineSession$load$2$meta$1 = new DefaultTimelineSession$load$2$meta$1(defaultTimelineSession$load$2.this$0, defaultTimelineSession$load$2.$spec, null);
        defaultTimelineSession$load$2.label = 2;
        objWithContext = BuildersKt.withContext(executorCoroutineDispatcher2, defaultTimelineSession$load$2$meta$1, defaultTimelineSession$load$2);
        if (objWithContext != coroutine_suspended) {
            VideoMetadata videoMetadata2 = (VideoMetadata) objWithContext;
            if (defaultTimelineSession$load$2.$requestId == defaultTimelineSession$load$2.this$0.loadGeneration.get()) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DefaultTimelineSession$load$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
