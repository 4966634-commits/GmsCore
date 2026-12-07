package com.heytap.health.sunshine.viewmodel;

import com.heytap.health.sunshine.model.SunshineRepository;
import com.oplus.aiunit.vision.f2b;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SunshineStatChartVM$fetchMonthData$1", f = "SunshineStatChartVM.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SunshineStatChartVM$fetchMonthData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    int label;
    final /* synthetic */ SunshineStatChartVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SunshineStatChartVM$fetchMonthData$1(SunshineStatChartVM sunshineStatChartVM, long j, long j2, Continuation<? super SunshineStatChartVM$fetchMonthData$1> continuation) {
        super(2, continuation);
        this.this$0 = sunshineStatChartVM;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SunshineStatChartVM$fetchMonthData$1(this.this$0, this.$startTime, this.$endTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SunshineStatChartVM$fetchMonthData$1 sunshineStatChartVM$fetchMonthData$1;
        SunshineRepository sunshineRepository;
        long j;
        long j2;
        Exception exc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                sunshineRepository = this.this$0.mRepository;
                j = this.$startTime;
                j2 = this.$endTime;
                this.label = 1;
                sunshineStatChartVM$fetchMonthData$1 = this;
            } catch (Exception e) {
                e = e;
                sunshineStatChartVM$fetchMonthData$1 = this;
                exc = e;
                f2b.g("SunshineStatChartVM", "fetchMonthData error: " + exc.getMessage());
                sunshineStatChartVM$fetchMonthData$1.this$0._monthStatList.postValue(CollectionsKt.emptyList());
                return Unit.INSTANCE;
            }
            try {
                obj = sunshineRepository.f(j, j2, sunshineStatChartVM$fetchMonthData$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e2) {
                e = e2;
                exc = e;
                f2b.g("SunshineStatChartVM", "fetchMonthData error: " + exc.getMessage());
                sunshineStatChartVM$fetchMonthData$1.this$0._monthStatList.postValue(CollectionsKt.emptyList());
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.throwOnFailure(obj);
                sunshineStatChartVM$fetchMonthData$1 = this;
            } catch (Exception e3) {
                exc = e3;
                sunshineStatChartVM$fetchMonthData$1 = this;
                f2b.g("SunshineStatChartVM", "fetchMonthData error: " + exc.getMessage());
                sunshineStatChartVM$fetchMonthData$1.this$0._monthStatList.postValue(CollectionsKt.emptyList());
                return Unit.INSTANCE;
            }
        }
        List list = (List) obj;
        list.isEmpty();
        sunshineStatChartVM$fetchMonthData$1.this$0._monthStatList.postValue(list);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SunshineStatChartVM$fetchMonthData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
