package com.heytap.sports.track.widget;

import com.google.android.gms.maps.a;
import com.google.android.gms.maps.model.LatLng;
import com.oplus.aiunit.vision.f2b;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.track.widget.TrackAniView$onMapLoadedListener$1$1", f = "TrackAniView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class TrackAniView$onMapLoadedListener$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $it;
    int label;
    final /* synthetic */ TrackAniView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAniView$onMapLoadedListener$1$1(TrackAniView trackAniView, a aVar, Continuation<? super TrackAniView$onMapLoadedListener$1$1> continuation) {
        super(2, continuation);
        this.this$0 = trackAniView;
        this.$it = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrackAniView$onMapLoadedListener$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.googleMap = this.$it;
        this.$it.k().a(false);
        this.$it.k().g(false);
        this.$it.k().d(false);
        this.$it.k().e(false);
        this.$it.k().c(false);
        this.$it.k().f(false);
        this.$it.k().b(false);
        this.$it.m(false);
        this.$it.s(false);
        this.$it.q(false);
        f2b.o("track_ani", "=======================OnMapLoadedListener===========");
        List<LatLng> listG = this.this$0.getTrackData().g();
        if (listG != null && !listG.isEmpty()) {
            TrackAniView trackAniView = this.this$0;
            trackAniView.e0(trackAniView.externalReplay);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TrackAniView$onMapLoadedListener$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
