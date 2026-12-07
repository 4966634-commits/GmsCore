package com.heytap.health.video.depth;

import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.q98;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/q98;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/q98;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositePlayerView$applyFusedStage$2", f = "DepthCompositePlayerView.kt", i = {}, l = {ScreenMirrorSportProto.DataType.DETAIL_AVG_VERTICAL_OSCILLATION_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DepthCompositePlayerView$applyFusedStage$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super q98>, Object> {
    final /* synthetic */ FusedStageApplySpec $spec;
    int label;
    final /* synthetic */ DepthCompositePlayerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositePlayerView$applyFusedStage$2(DepthCompositePlayerView depthCompositePlayerView, FusedStageApplySpec fusedStageApplySpec, Continuation<? super DepthCompositePlayerView$applyFusedStage$2> continuation) {
        super(2, continuation);
        this.this$0 = depthCompositePlayerView;
        this.$spec = fusedStageApplySpec;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DepthCompositePlayerView$applyFusedStage$2(this.this$0, this.$spec, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        DepthCompositePlayerView depthCompositePlayerView = this.this$0;
        FusedStageApplySpec fusedStageApplySpec = this.$spec;
        this.label = 1;
        Object objQ1 = depthCompositePlayerView.q1(fusedStageApplySpec, this);
        return objQ1 == coroutine_suspended ? coroutine_suspended : objQ1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super q98> continuation) {
        return ((DepthCompositePlayerView$applyFusedStage$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
