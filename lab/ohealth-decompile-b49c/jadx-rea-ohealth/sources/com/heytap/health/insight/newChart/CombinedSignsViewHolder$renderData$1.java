package com.heytap.health.insight.newChart;

import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.insight.net.SignsChartBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.m3a;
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
@DebugMetadata(c = "com.heytap.health.insight.newChart.CombinedSignsViewHolder$renderData$1", f = "CombinedSignsViewHolder.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CombinedSignsViewHolder$renderData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DevSignsData $devSignsData;
    int label;
    final /* synthetic */ CombinedSignsViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedSignsViewHolder$renderData$1(CombinedSignsViewHolder combinedSignsViewHolder, DevSignsData devSignsData, Continuation<? super CombinedSignsViewHolder$renderData$1> continuation) {
        super(2, continuation);
        this.this$0 = combinedSignsViewHolder;
        this.$devSignsData = devSignsData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CombinedSignsViewHolder$renderData$1(this.this$0, this.$devSignsData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.b0(this.$devSignsData.getCode());
            m3a.e(this.this$0.itemView.getContext(), this.$devSignsData.getIcon(), this.this$0.X());
            InsightChartHelper insightChartHelper = this.this$0.chartHelper;
            DevSignsData devSignsData = this.$devSignsData;
            this.label = 1;
            obj = insightChartHelper.f(devSignsData, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SignsChartBean signsChartBean = (SignsChartBean) obj;
        f2b.c("InsightCombinedSignsViewHolder", "parse signsChartBean:" + signsChartBean);
        if (signsChartBean != null) {
            CombinedSignsViewHolder combinedSignsViewHolder = this.this$0;
            combinedSignsViewHolder.v0(this.$devSignsData, signsChartBean);
            combinedSignsViewHolder.u0().f(signsChartBean, combinedSignsViewHolder.t0());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CombinedSignsViewHolder$renderData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
