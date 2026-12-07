package com.heytap.sports.track.widget;

import com.oplus.aiunit.vision.MapStyle;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/y8b;", "it", "", "<anonymous>", "(Lcom/oplus/aiunit/vision/y8b;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.sports.track.widget.TrackAniView$observeState$2", f = "TrackAniView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class TrackAniView$observeState$2 extends SuspendLambda implements Function2<MapStyle, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TrackAniView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAniView$observeState$2(TrackAniView trackAniView, Continuation<? super TrackAniView$observeState$2> continuation) {
        super(2, continuation);
        this.this$0 = trackAniView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrackAniView$observeState$2 trackAniView$observeState$2 = new TrackAniView$observeState$2(this.this$0, continuation);
        trackAniView$observeState$2.L$0 = obj;
        return trackAniView$observeState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MapStyle mapStyle, Continuation<? super Unit> continuation) {
        return ((TrackAniView$observeState$2) create(mapStyle, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MapStyle mapStyle = (MapStyle) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("track_ani", "map style change  > " + mapStyle);
        this.this$0.k0(mapStyle);
        return Unit.INSTANCE;
    }
}
