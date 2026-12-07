package com.heytap.health.video.timeline;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.ThumbnailFrame;
import com.oplus.aiunit.vision.TimelineSpec;
import com.oplus.aiunit.vision.TimelineState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.timeline.DefaultTimelineSession$onHostResume$1", f = "DefaultTimelineSession.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_RELAX_DATA_BIG_CORE_DETAIL_VALUE}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDefaultTimelineSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTimelineSession.kt\ncom/heytap/health/video/timeline/DefaultTimelineSession$onHostResume$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,406:1\n1#2:407\n*E\n"})
/* loaded from: classes10.dex */
public final class DefaultTimelineSession$onHostResume$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $requestId;
    final /* synthetic */ TimelineState $s;
    final /* synthetic */ TimelineSpec $spec;
    int label;
    final /* synthetic */ DefaultTimelineSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTimelineSession$onHostResume$1(DefaultTimelineSession defaultTimelineSession, int i, TimelineSpec timelineSpec, TimelineState timelineState, Continuation<? super DefaultTimelineSession$onHostResume$1> continuation) {
        super(2, continuation);
        this.this$0 = defaultTimelineSession;
        this.$requestId = i;
        this.$spec = timelineSpec;
        this.$s = timelineState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultTimelineSession$onHostResume$1(this.this$0, this.$requestId, this.$spec, this.$s, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DefaultTimelineSession defaultTimelineSession = this.this$0;
            int i2 = this.$requestId;
            TimelineSpec timelineSpec = this.$spec;
            Long lBoxLong = Boxing.boxLong(defaultTimelineSession.cachedDurationMs);
            if (lBoxLong.longValue() <= 0) {
                lBoxLong = null;
            }
            long jLongValue = lBoxLong != null ? lBoxLong.longValue() : this.$s.getDurationMs();
            int size = this.$s.f().size();
            List<ThumbnailFrame> listF = this.$s.f();
            this.label = 1;
            if (defaultTimelineSession.x(i2, timelineSpec, jLongValue, size, listF, this) == coroutine_suspended) {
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
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DefaultTimelineSession$onHostResume$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
