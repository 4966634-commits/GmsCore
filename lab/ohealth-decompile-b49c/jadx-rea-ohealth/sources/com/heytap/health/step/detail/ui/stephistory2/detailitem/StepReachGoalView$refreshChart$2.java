package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.widget.LinearLayout;
import com.oplus.aiunit.vision.StepStat;
import java.time.LocalDate;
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
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView$refreshChart$2", f = "StepReachGoalView.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepReachGoalView$refreshChart$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<StepStat> $afterStatList;
    final /* synthetic */ LocalDate $beforeEndDate;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ List<StepStat> $beforeStatList;
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepReachGoalView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepReachGoalView$refreshChart$2(StepReachGoalView stepReachGoalView, List<StepStat> list, List<StepStat> list2, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, Continuation<? super StepReachGoalView$refreshChart$2> continuation) {
        super(2, continuation);
        this.this$0 = stepReachGoalView;
        this.$beforeStatList = list;
        this.$afterStatList = list2;
        this.$beforeStartDate = localDate;
        this.$beforeEndDate = localDate2;
        this.$startDate = localDate3;
        this.$endDate = localDate4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepReachGoalView$refreshChart$2(this.this$0, this.$beforeStatList, this.$afterStatList, this.$beforeStartDate, this.$beforeEndDate, this.$startDate, this.$endDate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.M(this.$beforeStatList, this.$afterStatList)) {
                LinearLayout linearLayout = this.this$0.chartParent;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                return Unit.INSTANCE;
            }
            LinearLayout linearLayout2 = this.this$0.chartParent;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            LinearLayout linearLayout3 = this.this$0.chartParent;
            if (linearLayout3 != null) {
                linearLayout3.requestLayout();
            }
            StepReachGoalView stepReachGoalView = this.this$0;
            LocalDate localDate = this.$beforeStartDate;
            LocalDate localDate2 = this.$beforeEndDate;
            LocalDate localDate3 = this.$startDate;
            LocalDate localDate4 = this.$endDate;
            List<StepStat> list = this.$beforeStatList;
            List<StepStat> list2 = this.$afterStatList;
            this.label = 1;
            if (stepReachGoalView.Q(localDate, localDate2, localDate3, localDate4, list, list2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepReachGoalView$refreshChart$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
