package com.heytap.health.video.timeline;

import com.oplus.aiunit.vision.ThumbnailFrame;
import com.oplus.aiunit.vision.TimelineState;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.timeline.DefaultTimelineSession$emitThumbnailProgress$1", f = "DefaultTimelineSession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDefaultTimelineSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTimelineSession.kt\ncom/heytap/health/video/timeline/DefaultTimelineSession$emitThumbnailProgress$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,406:1\n230#2,5:407\n*S KotlinDebug\n*F\n+ 1 DefaultTimelineSession.kt\ncom/heytap/health/video/timeline/DefaultTimelineSession$emitThumbnailProgress$1\n*L\n384#1:407,5\n*E\n"})
/* loaded from: classes10.dex */
public final class DefaultTimelineSession$emitThumbnailProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $requestId;
    final /* synthetic */ ArrayList<ThumbnailFrame> $snapshot;
    int label;
    final /* synthetic */ DefaultTimelineSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTimelineSession$emitThumbnailProgress$1(int i, DefaultTimelineSession defaultTimelineSession, ArrayList<ThumbnailFrame> arrayList, Continuation<? super DefaultTimelineSession$emitThumbnailProgress$1> continuation) {
        super(2, continuation);
        this.$requestId = i;
        this.this$0 = defaultTimelineSession;
        this.$snapshot = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultTimelineSession$emitThumbnailProgress$1(this.$requestId, this.this$0, this.$snapshot, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$requestId != this.this$0.loadGeneration.get()) {
            return Unit.INSTANCE;
        }
        MutableStateFlow mutableStateFlow = this.this$0._state;
        ArrayList<ThumbnailFrame> arrayList = this.$snapshot;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, TimelineState.b((TimelineState) value, 0L, null, 0L, false, 0, arrayList, true, 31, null)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DefaultTimelineSession$emitThumbnailProgress$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
