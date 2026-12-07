package com.heytap.sports.track.widget;

import android.content.Context;
import com.oplus.aiunit.vision.DataStyle;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.uw4;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/l25;", "it", "", "<anonymous>", "(Lcom/oplus/aiunit/vision/l25;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.sports.track.widget.TrackAniView$observeState$8", f = "TrackAniView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTrackAniView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackAniView.kt\ncom/heytap/sports/track/widget/TrackAniView$observeState$8\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,492:1\n1869#2,2:493\n*S KotlinDebug\n*F\n+ 1 TrackAniView.kt\ncom/heytap/sports/track/widget/TrackAniView$observeState$8\n*L\n329#1:493,2\n*E\n"})
/* loaded from: classes7.dex */
public final class TrackAniView$observeState$8 extends SuspendLambda implements Function2<DataStyle, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TrackAniView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackAniView$observeState$8(TrackAniView trackAniView, Continuation<? super TrackAniView$observeState$8> continuation) {
        super(2, continuation);
        this.this$0 = trackAniView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrackAniView$observeState$8 trackAniView$observeState$8 = new TrackAniView$observeState$8(this.this$0, continuation);
        trackAniView$observeState$8.L$0 = obj;
        return trackAniView$observeState$8;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(DataStyle dataStyle, Continuation<? super Unit> continuation) {
        return ((TrackAniView$observeState$8) create(dataStyle, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DataStyle dataStyle = (DataStyle) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("track_ani", "data curve style change  > " + dataStyle);
        this.this$0.getCurveContainer().removeAllViews();
        this.this$0.showTimeing = false;
        List<uw4> listA = dataStyle.a();
        TrackAniView trackAniView = this.this$0;
        for (uw4 uw4Var : listA) {
            if (uw4Var.b().isEmpty()) {
                trackAniView.showTimeing = true;
            } else {
                Context context = trackAniView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                TrackCurveLayout trackCurveLayout = new TrackCurveLayout(context, null, 2, null);
                if (uw4Var.d() != null) {
                    trackCurveLayout.d(uw4Var.d(), uw4Var.b());
                }
                trackAniView.getCurveContainer().addView(trackCurveLayout, -1, -2);
            }
        }
        return Unit.INSTANCE;
    }
}
