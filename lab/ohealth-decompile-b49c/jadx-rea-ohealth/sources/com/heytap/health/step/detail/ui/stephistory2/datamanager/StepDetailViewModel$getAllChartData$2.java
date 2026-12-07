package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.step.detail.bean.StepChartType;
import com.oplus.aiunit.vision.StepStat;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel$getAllChartData$2", f = "StepDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStepDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepDetailViewModel.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel$getAllChartData$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,401:1\n1#2:402\n*E\n"})
/* loaded from: classes11.dex */
public final class StepDetailViewModel$getAllChartData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TimeStampedData>>, Object> {
    final /* synthetic */ StepChartType $chartType;
    int label;
    final /* synthetic */ StepDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailViewModel$getAllChartData$2(StepDetailViewModel stepDetailViewModel, StepChartType stepChartType, Continuation<? super StepDetailViewModel$getAllChartData$2> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailViewModel;
        this.$chartType = stepChartType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailViewModel$getAllChartData$2(this.this$0, this.$chartType, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ConcurrentHashMap<LocalDate, StepStat> value = this.this$0.u0().getValue();
        if (value != null) {
            StepDetailViewModel stepDetailViewModel = this.this$0;
            List<TimeStampedData> listD = stepDetailViewModel.s0().d(value, this.$chartType);
            if (listD != null) {
                return listD;
            }
        }
        return CollectionsKt.listOf(new TimeStampedData(System.currentTimeMillis(), -1.0f));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TimeStampedData>> continuation) {
        return ((StepDetailViewModel$getAllChartData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
