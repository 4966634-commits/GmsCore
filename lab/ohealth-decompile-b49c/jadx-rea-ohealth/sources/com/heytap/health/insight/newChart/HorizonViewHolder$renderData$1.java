package com.heytap.health.insight.newChart;

import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.HorizonChartBean;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.newChart.HorizonViewHolder$renderData$1", f = "HorizonViewHolder.kt", i = {0}, l = {72}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nHorizonViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HorizonViewHolder.kt\ncom/heytap/health/insight/newChart/HorizonViewHolder$renderData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
/* loaded from: classes10.dex */
public final class HorizonViewHolder$renderData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DevSignsData $devSignsData;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HorizonViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonViewHolder$renderData$1(HorizonViewHolder horizonViewHolder, DevSignsData devSignsData, Continuation<? super HorizonViewHolder$renderData$1> continuation) {
        super(2, continuation);
        this.this$0 = horizonViewHolder;
        this.$devSignsData = devSignsData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HorizonViewHolder$renderData$1 horizonViewHolder$renderData$1 = new HorizonViewHolder$renderData$1(this.this$0, this.$devSignsData, continuation);
        horizonViewHolder$renderData$1.L$0 = obj;
        return horizonViewHolder$renderData$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            m3a.e(this.this$0.itemView.getContext(), this.$devSignsData.getIcon(), this.this$0.X());
            InsightChartHelper insightChartHelper = this.this$0.chartHelper;
            DevSignsData devSignsData = this.$devSignsData;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = insightChartHelper.g(devSignsData, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        HorizonChartBean horizonChartBean = (HorizonChartBean) obj;
        if (horizonChartBean != null) {
            HorizonViewHolder horizonViewHolder = this.this$0;
            horizonViewHolder.B0();
            horizonViewHolder.C0(horizonChartBean);
        } else {
            f2b.g("InsightHorizonViewHolder", "bindData parseHorizonData error");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HorizonViewHolder$renderData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
