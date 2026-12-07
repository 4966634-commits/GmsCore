package com.heytap.health.insight.newChart;

import com.google.gson.Gson;
import com.heytap.health.health.insight.ColorfulChartBean;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.SignsChart;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/health/insight/ColorfulChartBean;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.newChart.InsightChartHelper$parseColorfulData$2", f = "InsightChartHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InsightChartHelper$parseColorfulData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ColorfulChartBean>, Object> {
    final /* synthetic */ DevSignsData $devSignsData;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsightChartHelper$parseColorfulData$2(DevSignsData devSignsData, Continuation<? super InsightChartHelper$parseColorfulData$2> continuation) {
        super(2, continuation);
        this.$devSignsData = devSignsData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InsightChartHelper$parseColorfulData$2(this.$devSignsData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("InsightChartHelper", "parseColorfulData");
        SignsChart signsChartContent = this.$devSignsData.getSignsChartContent();
        Intrinsics.checkNotNull(signsChartContent);
        try {
            return (ColorfulChartBean) new Gson().fromJson(signsChartContent.getChartData(), ColorfulChartBean.class);
        } catch (Exception e) {
            f2b.g("InsightChartHelper", "parseColorfulData error:" + e.getMessage());
            return null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ColorfulChartBean> continuation) {
        return ((InsightChartHelper$parseColorfulData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
