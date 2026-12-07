package com.heytap.health.step.detail.ui.stephistory2.fragment;

import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.view.StepRecycleAttrHelper;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.WeekPair;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag$refreshViewOnSetGoalSuccess$1", f = "StepDetailBaseFrag.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {453, 460}, m = "invokeSuspend", n = {"beforeStartDate", "beforeEndDate", "startDate", "endDate", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "beforeStats", "afterStats"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes11.dex */
public final class StepDetailBaseFrag$refreshViewOnSetGoalSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WeekPair $weekPair;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ StepDetailBaseFrag this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailBaseFrag$refreshViewOnSetGoalSuccess$1(WeekPair weekPair, StepDetailBaseFrag stepDetailBaseFrag, Continuation<? super StepDetailBaseFrag$refreshViewOnSetGoalSuccess$1> continuation) {
        super(2, continuation);
        this.$weekPair = weekPair;
        this.this$0 = stepDetailBaseFrag;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailBaseFrag$refreshViewOnSetGoalSuccess$1(this.$weekPair, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0104, code lost:
    
        if (r9.O(r1, r2, r3, r4, r7, r0, r11) != r8) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        LocalDate localDate;
        LocalDate localDate2;
        LocalDate localDate3;
        LocalDate localDate4;
        Object objQ0;
        List<StepStat> list;
        List<StepStat> list2;
        StepRecycleAttrHelper stepRecycleAttrHelper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            LocalDate localDate5 = (LocalDate) this.L$3;
            LocalDate localDate6 = (LocalDate) this.L$2;
            localDate2 = (LocalDate) this.L$1;
            LocalDate localDate7 = (LocalDate) this.L$0;
            ResultKt.throwOnFailure(obj);
            localDate3 = localDate6;
            localDate = localDate7;
            localDate4 = localDate5;
            objQ0 = obj;
            Triple triple = (Triple) objQ0;
            list = (List) triple.component2();
            list2 = (List) triple.component3();
            f2b.o("StepDetailBaseFrag", "beforeStartDate:" + localDate + ",beforeEndDate:" + localDate2 + ",startDate:" + localDate + ",endDate:" + localDate2);
            stepRecycleAttrHelper = this.this$0.getStepRecycleAttrHelper();
            if (stepRecycleAttrHelper != null && (r9 = stepRecycleAttrHelper.f()) != null) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(localDate);
                this.L$1 = SpillingKt.nullOutSpilledVariable(localDate2);
                this.L$2 = SpillingKt.nullOutSpilledVariable(localDate3);
                this.L$3 = SpillingKt.nullOutSpilledVariable(localDate4);
                this.L$4 = SpillingKt.nullOutSpilledVariable(list);
                this.L$5 = SpillingKt.nullOutSpilledVariable(list2);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        WeekPair weekPair = this.$weekPair;
        LocalDate beforeStartDate = weekPair.getBeforeStartDate();
        LocalDate beforeEndDate = weekPair.getBeforeEndDate();
        LocalDate startDate = weekPair.getStartDate();
        LocalDate endDate = weekPair.getEndDate();
        a.Companion companion = a.INSTANCE;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        if (companion.w(startDate, endDate, localDateNow)) {
            StepDetailBaseFrag stepDetailBaseFrag = this.this$0;
            this.L$0 = beforeStartDate;
            this.L$1 = beforeEndDate;
            this.L$2 = startDate;
            this.L$3 = endDate;
            this.label = 1;
            localDate = beforeStartDate;
            localDate2 = beforeEndDate;
            localDate3 = startDate;
            localDate4 = endDate;
            objQ0 = stepDetailBaseFrag.Q0(localDate, localDate2, localDate3, localDate4, this);
            if (objQ0 != coroutine_suspended) {
                Triple triple2 = (Triple) objQ0;
                list = (List) triple2.component2();
                list2 = (List) triple2.component3();
                f2b.o("StepDetailBaseFrag", "beforeStartDate:" + localDate + ",beforeEndDate:" + localDate2 + ",startDate:" + localDate + ",endDate:" + localDate2);
                stepRecycleAttrHelper = this.this$0.getStepRecycleAttrHelper();
                if (stepRecycleAttrHelper != null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(localDate);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(localDate2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(localDate3);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(localDate4);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(list2);
                    this.label = 2;
                }
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailBaseFrag$refreshViewOnSetGoalSuccess$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
