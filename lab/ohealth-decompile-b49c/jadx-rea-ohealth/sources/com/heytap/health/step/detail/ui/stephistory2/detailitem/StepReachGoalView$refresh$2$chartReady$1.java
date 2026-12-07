package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepReachGoalView$refresh$2$chartReady$1", f = "StepReachGoalView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepReachGoalView$refresh$2$chartReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Ref.ObjectRef<List<StepStat>> $afterStepStatList;
    final /* synthetic */ LocalDate $beforeEndDate;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ Ref.ObjectRef<List<StepStat>> $beforeStepStatList;
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepReachGoalView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepReachGoalView$refresh$2$chartReady$1(StepReachGoalView stepReachGoalView, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, Ref.ObjectRef<List<StepStat>> objectRef, Ref.ObjectRef<List<StepStat>> objectRef2, Continuation<? super StepReachGoalView$refresh$2$chartReady$1> continuation) {
        super(2, continuation);
        this.this$0 = stepReachGoalView;
        this.$beforeStartDate = localDate;
        this.$beforeEndDate = localDate2;
        this.$startDate = localDate3;
        this.$endDate = localDate4;
        this.$beforeStepStatList = objectRef;
        this.$afterStepStatList = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepReachGoalView$refresh$2$chartReady$1(this.this$0, this.$beforeStartDate, this.$beforeEndDate, this.$startDate, this.$endDate, this.$beforeStepStatList, this.$afterStepStatList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.this$0.chart == null || this.this$0.subViewRoot == null) {
            f2b.o("StepDetailReachGoalView", "refresh chart not ready, cache pendingRefresh");
            this.this$0.pendingRefresh = new StepReachGoalView.PendingRefresh(this.$beforeStartDate, this.$beforeEndDate, this.$startDate, this.$endDate, this.$beforeStepStatList.element, this.$afterStepStatList.element);
            z = false;
        } else {
            this.this$0.pendingRefresh = null;
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((StepReachGoalView$refresh$2$chartReady$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
