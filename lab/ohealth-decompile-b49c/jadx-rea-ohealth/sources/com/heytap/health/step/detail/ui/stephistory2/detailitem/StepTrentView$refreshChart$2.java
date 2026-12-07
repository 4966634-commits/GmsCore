package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.widget.LinearLayout;
import com.oplus.aiunit.vision.StepStat;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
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
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.detailitem.StepTrentView$refreshChart$2", f = "StepTrentView.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStepTrentView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepTrentView.kt\ncom/heytap/health/step/detail/ui/stephistory2/detailitem/StepTrentView$refreshChart$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,243:1\n1#2:244\n*E\n"})
/* loaded from: classes11.dex */
public final class StepTrentView$refreshChart$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<StepStat> $afterStepStatList;
    final /* synthetic */ LocalDate $beforeEndDate;
    final /* synthetic */ LocalDate $beforeStartDate;
    final /* synthetic */ List<StepStat> $beforeStepStatList;
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepTrentView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepTrentView$refreshChart$2(List<StepStat> list, List<StepStat> list2, StepTrentView stepTrentView, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, Continuation<? super StepTrentView$refreshChart$2> continuation) {
        super(2, continuation);
        this.$beforeStepStatList = list;
        this.$afterStepStatList = list2;
        this.this$0 = stepTrentView;
        this.$beforeStartDate = localDate;
        this.$beforeEndDate = localDate2;
        this.$startDate = localDate3;
        this.$endDate = localDate4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepTrentView$refreshChart$2(this.$beforeStepStatList, this.$afterStepStatList, this.this$0, this.$beforeStartDate, this.$beforeEndDate, this.$startDate, this.$endDate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator<T> it = this.$beforeStepStatList.iterator();
            int step = 0;
            while (it.hasNext()) {
                step += ((StepStat) it.next()).getStep();
            }
            if (step == 0) {
                Iterator<T> it2 = this.$afterStepStatList.iterator();
                int step2 = 0;
                while (it2.hasNext()) {
                    step2 += ((StepStat) it2.next()).getStep();
                }
                if (step2 == 0) {
                    LinearLayout linearLayout = this.this$0.chartParent;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    return Unit.INSTANCE;
                }
            }
            LinearLayout linearLayout2 = this.this$0.chartParent;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            StepTrentView stepTrentView = this.this$0;
            LocalDate localDate = this.$beforeStartDate;
            LocalDate localDate2 = this.$beforeEndDate;
            LocalDate localDate3 = this.$startDate;
            LocalDate localDate4 = this.$endDate;
            List<StepStat> list = this.$beforeStepStatList;
            List<StepStat> list2 = this.$afterStepStatList;
            this.label = 1;
            if (stepTrentView.B(localDate, localDate2, localDate3, localDate4, list, list2, this) == coroutine_suspended) {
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
        return ((StepTrentView$refreshChart$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
