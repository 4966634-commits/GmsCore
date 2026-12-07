package com.heytap.sports.track.widget;

import com.heytap.sports.track.data.TraceStyle;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/heytap/sports/track/data/TraceStyle;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.track.widget.TrackAniView$observeState$6", f = "TrackAniView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class TrackAniView$observeState$6 extends SuspendLambda implements Function2<TraceStyle, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TrackAniView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAniView$observeState$6(TrackAniView trackAniView, Continuation<? super TrackAniView$observeState$6> continuation) {
        super(2, continuation);
        this.this$0 = trackAniView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrackAniView$observeState$6 trackAniView$observeState$6 = new TrackAniView$observeState$6(this.this$0, continuation);
        trackAniView$observeState$6.L$0 = obj;
        return trackAniView$observeState$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(TraceStyle traceStyle, Continuation<? super Unit> continuation) {
        return ((TrackAniView$observeState$6) create(traceStyle, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        TraceStyle traceStyle = (TraceStyle) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("track_ani", "track style change  > " + traceStyle);
        this.this$0.V0(traceStyle);
        return Unit.INSTANCE;
    }
}
