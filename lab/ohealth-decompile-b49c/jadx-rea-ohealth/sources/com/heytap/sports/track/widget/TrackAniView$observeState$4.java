package com.heytap.sports.track.widget;

import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.track.widget.TrackAniView$observeState$4", f = "TrackAniView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class TrackAniView$observeState$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ TrackAniView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAniView$observeState$4(TrackAniView trackAniView, Continuation<? super TrackAniView$observeState$4> continuation) {
        super(2, continuation);
        this.this$0 = trackAniView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrackAniView$observeState$4 trackAniView$observeState$4 = new TrackAniView$observeState$4(this.this$0, continuation);
        trackAniView$observeState$4.Z$0 = ((Boolean) obj).booleanValue();
        return trackAniView$observeState$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("track_ani", "text color change because of map light style change > " + z);
        this.this$0.W(z);
        return Unit.INSTANCE;
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((TrackAniView$observeState$4) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
