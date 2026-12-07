package com.heytap.health.step.detail.ui.stephistory2.fragment;

import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.step.detail.bean.StepChartType;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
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
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailWeekFrag$initChart$1", f = "StepDetailWeekFrag.kt", i = {1}, l = {167, FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE}, m = "invokeSuspend", n = {"chartData"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class StepDetailWeekFrag$initChart$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ StepDetailWeekFrag this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailWeekFrag$initChart$1(StepDetailWeekFrag stepDetailWeekFrag, Continuation<? super StepDetailWeekFrag$initChart$1> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailWeekFrag;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailWeekFrag$initChart$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0071, code lost:
    
        if (r1.V3(r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StepDetailViewModel detailViewModel = this.this$0.getDetailViewModel();
            StepChartType stepChartType = StepChartType.WEEK;
            this.label = 1;
            obj = detailViewModel.g0(stepChartType, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        List<TimeStampedData> list = (List) obj;
        this.this$0.V0().setXStart(this.this$0.V0().getXAxisTimeUnit().timeStampToUnitDouble(list.get(0).getTimestamp()));
        this.this$0.V0().setBarData(list);
        StepDetailWeekFrag stepDetailWeekFrag = this.this$0;
        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailWeekFrag$initChart$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
