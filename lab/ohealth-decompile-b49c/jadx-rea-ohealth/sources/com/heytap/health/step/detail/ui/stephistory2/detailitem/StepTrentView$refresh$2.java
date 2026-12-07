package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepTrentView$refresh$2", f = "StepTrentView.kt", i = {0, 0, 1, 1}, l = {113, 114}, m = "invokeSuspend", n = {"beforeStepStatList", "afterStepStatList", "beforeStepStatList", "afterStepStatList"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes11.dex */
public final class StepTrentView$refresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<StepStat> $afterStatList;
    final /* synthetic */ LocalDate $beforeEndDate;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ List<StepStat> $beforeStatList;
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StepTrentView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepTrentView$refresh$2(StepTrentView stepTrentView, LocalDate localDate, LocalDate localDate2, List<StepStat> list, LocalDate localDate3, LocalDate localDate4, List<StepStat> list2, Continuation<? super StepTrentView$refresh$2> continuation) {
        super(2, continuation);
        this.this$0 = stepTrentView;
        this.$beforeStartDate = localDate;
        this.$beforeEndDate = localDate2;
        this.$beforeStatList = list;
        this.$startDate = localDate3;
        this.$endDate = localDate4;
        this.$afterStatList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepTrentView$refresh$2(this.this$0, this.$beforeStartDate, this.$beforeEndDate, this.$beforeStatList, this.$startDate, this.$endDate, this.$afterStatList, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00da, code lost:
    
        if (r0.A(r1, r2, r3, r4, r5, r6, r12) == r8) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<StepStat> listK;
        List<StepStat> listK2;
        List<StepStat> list;
        List<StepStat> list2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("StepDetailTrentView", "refresh:" + Thread.currentThread().getName());
            if (this.this$0.getMode() == BaseItemView.CARD_MODE.YEAR) {
                listK = this.this$0.dataHandler.l(this.$beforeStartDate, this.$beforeEndDate, this.$beforeStatList);
                listK2 = this.this$0.dataHandler.l(this.$startDate, this.$endDate, this.$afterStatList);
            } else {
                listK = this.this$0.dataHandler.k(this.$beforeStartDate, this.$beforeEndDate, this.$beforeStatList);
                listK2 = this.this$0.dataHandler.k(this.$startDate, this.$endDate, this.$afterStatList);
            }
            list = listK;
            list2 = listK2;
            StepTrentView stepTrentView = this.this$0;
            LocalDate localDate = this.$beforeStartDate;
            LocalDate localDate2 = this.$beforeEndDate;
            LocalDate localDate3 = this.$startDate;
            LocalDate localDate4 = this.$endDate;
            this.L$0 = list;
            this.L$1 = list2;
            this.label = 1;
            if (stepTrentView.C(localDate, localDate2, localDate3, localDate4, list, list2, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            f2b.o("StepDetailTrentView", "refresh end:" + Thread.currentThread().getName());
            return Unit.INSTANCE;
        }
        List<StepStat> list3 = (List) this.L$1;
        List<StepStat> list4 = (List) this.L$0;
        ResultKt.throwOnFailure(obj);
        list2 = list3;
        list = list4;
        StepTrentView stepTrentView2 = this.this$0;
        LocalDate localDate5 = this.$beforeStartDate;
        LocalDate localDate6 = this.$beforeEndDate;
        LocalDate localDate7 = this.$startDate;
        LocalDate localDate8 = this.$endDate;
        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
        this.L$1 = SpillingKt.nullOutSpilledVariable(list2);
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepTrentView$refresh$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
