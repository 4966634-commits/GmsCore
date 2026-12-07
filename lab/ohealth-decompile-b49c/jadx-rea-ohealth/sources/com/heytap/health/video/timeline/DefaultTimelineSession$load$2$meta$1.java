package com.heytap.health.video.timeline;

import com.oplus.aiunit.vision.TimelineSpec;
import com.oplus.aiunit.vision.VideoMetadata;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/vho;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/vho;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.timeline.DefaultTimelineSession$load$2$meta$1", f = "DefaultTimelineSession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DefaultTimelineSession$load$2$meta$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VideoMetadata>, Object> {
    final /* synthetic */ TimelineSpec $spec;
    int label;
    final /* synthetic */ DefaultTimelineSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTimelineSession$load$2$meta$1(DefaultTimelineSession defaultTimelineSession, TimelineSpec timelineSpec, Continuation<? super DefaultTimelineSession$load$2$meta$1> continuation) {
        super(2, continuation);
        this.this$0 = defaultTimelineSession;
        this.$spec = timelineSpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultTimelineSession$load$2$meta$1(this.this$0, this.$spec, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.thumbnailSource.a(this.$spec.getVideoUri());
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VideoMetadata> continuation) {
        return ((DefaultTimelineSession$load$2$meta$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
