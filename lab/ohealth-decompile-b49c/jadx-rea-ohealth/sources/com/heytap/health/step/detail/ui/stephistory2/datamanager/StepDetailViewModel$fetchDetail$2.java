package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.oplus.aiunit.vision.d8l;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.HashMap;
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
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel$fetchDetail$2", f = "StepDetailViewModel.kt", i = {0, 0}, l = {257}, m = "invokeSuspend", n = {"startDate", "endDate"}, s = {"L$0", "L$1"})
/* loaded from: classes11.dex */
public final class StepDetailViewModel$fetchDetail$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $clickDate;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StepDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailViewModel$fetchDetail$2(StepDetailViewModel stepDetailViewModel, LocalDate localDate, Continuation<? super StepDetailViewModel$fetchDetail$2> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailViewModel;
        this.$clickDate = localDate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailViewModel$fetchDetail$2(this.this$0, this.$clickDate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LocalDate localDate;
        LocalDate localDate2;
        d8l d8lVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StepDetailViewModel.DayExistDataRange dayExistDataRangeN0 = this.this$0.n0(this.$clickDate);
            LocalDate startDate = dayExistDataRangeN0.getStartDate();
            LocalDate endDate = dayExistDataRangeN0.getEndDate();
            d8l d8lVarW0 = this.this$0.w0();
            StepDetailSuspendRepo stepDetailSuspendRepoT0 = this.this$0.t0();
            this.L$0 = startDate;
            this.L$1 = endDate;
            this.L$2 = d8lVarW0;
            this.label = 1;
            Object objI = stepDetailSuspendRepoT0.i(startDate, endDate, this);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
            localDate = endDate;
            obj = objI;
            localDate2 = startDate;
            d8lVar = d8lVarW0;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d8lVar = (d8l) this.L$2;
            localDate = (LocalDate) this.L$1;
            localDate2 = (LocalDate) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        StepDetailViewModel stepDetailViewModel = this.this$0;
        stepDetailViewModel.detailMinDate = localDate2;
        stepDetailViewModel.detailMaxDate = localDate;
        HashMap<LocalDate, List<HealthSingleBarEntry>> mapB = d8lVar.b((List) obj);
        f2b.c("StepDetailViewModel", "fetchDetail " + this.$clickDate + " details:" + mapB);
        this.this$0.p0().postValue(mapB);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailViewModel$fetchDetail$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
