package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import androidx.lifecycle.MutableLiveData;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.oplus.aiunit.vision.d8l;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel$fetchDetail$1", f = "StepDetailViewModel.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepDetailViewModel$fetchDetail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    Object L$0;
    int label;
    final /* synthetic */ StepDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailViewModel$fetchDetail$1(StepDetailViewModel stepDetailViewModel, LocalDate localDate, LocalDate localDate2, Continuation<? super StepDetailViewModel$fetchDetail$1> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailViewModel;
        this.$startDate = localDate;
        this.$endDate = localDate2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailViewModel$fetchDetail$1(this.this$0, this.$startDate, this.$endDate, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.Map] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d8l d8lVar;
        ?? Plus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            d8l d8lVarW0 = this.this$0.w0();
            StepDetailSuspendRepo stepDetailSuspendRepoT0 = this.this$0.t0();
            LocalDate localDate = this.$startDate;
            LocalDate localDate2 = this.$endDate;
            this.L$0 = d8lVarW0;
            this.label = 1;
            Object objI = stepDetailSuspendRepoT0.i(localDate, localDate2, this);
            if (objI == coroutine_suspended) {
                return coroutine_suspended;
            }
            d8lVar = d8lVarW0;
            obj = objI;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d8lVar = (d8l) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        StepDetailViewModel stepDetailViewModel = this.this$0;
        LocalDate localDate3 = this.$startDate;
        LocalDate localDate4 = this.$endDate;
        stepDetailViewModel.detailMinDate = (LocalDate) RangesKt.coerceAtLeast(stepDetailViewModel.detailMinDate, localDate3);
        stepDetailViewModel.detailMaxDate = (LocalDate) RangesKt.coerceAtLeast(stepDetailViewModel.detailMaxDate, localDate4);
        HashMap<LocalDate, List<HealthSingleBarEntry>> mapB = d8lVar.b((List) obj);
        HashMap<LocalDate, List<HealthSingleBarEntry>> value = this.this$0.p0().getValue();
        f2b.c("StepDetailViewModel", "fetchDetail back:" + mapB);
        MutableLiveData<HashMap<LocalDate, List<HealthSingleBarEntry>>> mutableLiveDataP0 = this.this$0.p0();
        if (value != null && (Plus = MapsKt.plus(value, mapB)) != 0) {
            value = Plus;
        }
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type java.util.HashMap<java.time.LocalDate, kotlin.collections.MutableList<com.heytap.health.core.widget.charts.data.HealthSingleBarEntry>>");
        mutableLiveDataP0.postValue(value);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailViewModel$fetchDetail$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
