package com.heytap.health.hrv.viewmodel;

import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStatus;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.hrv.bean.StressDayBean;
import com.heytap.health.hrv.model.StressDetailRepository;
import com.oplus.aiunit.vision.gm8;
import java.time.LocalDate;
import java.util.ArrayList;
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
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.StressDataChartVM$fetchDayDetailData$1", f = "StressDataChartVM.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStressDataChartVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressDataChartVM.kt\ncom/heytap/health/hrv/viewmodel/StressDataChartVM$fetchDayDetailData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,174:1\n1869#2,2:175\n*S KotlinDebug\n*F\n+ 1 StressDataChartVM.kt\ncom/heytap/health/hrv/viewmodel/StressDataChartVM$fetchDayDetailData$1\n*L\n82#1:175,2\n*E\n"})
/* loaded from: classes10.dex */
public final class StressDataChartVM$fetchDayDetailData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    int label;
    final /* synthetic */ StressDataChartVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressDataChartVM$fetchDayDetailData$1(StressDataChartVM stressDataChartVM, long j, long j2, Continuation<? super StressDataChartVM$fetchDayDetailData$1> continuation) {
        super(2, continuation);
        this.this$0 = stressDataChartVM;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StressDataChartVM$fetchDayDetailData$1(this.this$0, this.$startTime, this.$endTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StressDataChartVM$fetchDayDetailData$1 stressDataChartVM$fetchDayDetailData$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StressDetailRepository stressDetailRepository = this.this$0.mRepository;
            String str = this.this$0.ssoid;
            long j = this.$startTime;
            long j2 = this.$endTime;
            this.label = 1;
            stressDataChartVM$fetchDayDetailData$1 = this;
            obj = stressDetailRepository.c(str, 11, j, j2, stressDataChartVM$fetchDayDetailData$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            stressDataChartVM$fetchDayDetailData$1 = this;
        }
        StressDataChartVM stressDataChartVM = stressDataChartVM$fetchDayDetailData$1.this$0;
        long j3 = stressDataChartVM$fetchDayDetailData$1.$startTime;
        ArrayList arrayList = new ArrayList();
        for (PhysicalMentalStatus physicalMentalStatus : (List) obj) {
            TimeStampedData timeStampedData = new TimeStampedData(physicalMentalStatus.getStartTimestamp(), physicalMentalStatus.getStress());
            timeStampedData.setHeartRateType(physicalMentalStatus.getStressState());
            arrayList.add(timeStampedData);
        }
        StressDayBean stressDayBean = new StressDayBean();
        gm8.Companion companion = gm8.INSTANCE;
        stressDayBean.setCurMinTime(companion.k(companion.g(j3)));
        LocalDate localDatePlusDays = companion.g(j3).plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        stressDayBean.setCurMaxTime(companion.k(localDatePlusDays));
        stressDayBean.getChartDataList().addAll(arrayList);
        stressDataChartVM._chartData.postValue(stressDayBean);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StressDataChartVM$fetchDayDetailData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
