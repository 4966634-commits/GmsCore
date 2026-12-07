package com.heytap.health.step.detail.ui.stephistory2.fragment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.health.step.detail.ui.stephistory2.view.StepRecycleAttrHelper;
import com.oplus.aiunit.vision.StepStat;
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
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag$refreshStatView$1", f = "StepDetailBaseFrag.kt", i = {2, 3, 4, 4}, l = {419, 421, TypedValues.CycleType.TYPE_WAVE_OFFSET, 426, 428}, m = "invokeSuspend", n = {"beforeStats", "beforeStats", "beforeStats", "afterStats"}, s = {"L$0", "L$0", "L$0", "L$1"})
/* loaded from: classes11.dex */
public final class StepDetailBaseFrag$refreshStatView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ boolean $isPatch;
    final /* synthetic */ LocalDate $lastWeekEndDay;
    final /* synthetic */ LocalDate $lastWeekStartDay;
    final /* synthetic */ LocalDate $startDate;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StepDetailBaseFrag this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailBaseFrag$refreshStatView$1(StepDetailBaseFrag stepDetailBaseFrag, LocalDate localDate, LocalDate localDate2, boolean z, LocalDate localDate3, LocalDate localDate4, Continuation<? super StepDetailBaseFrag$refreshStatView$1> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailBaseFrag;
        this.$lastWeekStartDay = localDate;
        this.$lastWeekEndDay = localDate2;
        this.$isPatch = z;
        this.$startDate = localDate3;
        this.$endDate = localDate4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailBaseFrag$refreshStatView$1(this.this$0, this.$lastWeekStartDay, this.$lastWeekEndDay, this.$isPatch, this.$startDate, this.$endDate, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r12 == r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007c, code lost:
    
        if (r12 == r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        if (r12 == r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (r12 == r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e3, code lost:
    
        if (r3.t(r4, r5, r6, r7, r8, r9, r11) == r0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<StepStat> list;
        List<StepStat> list2;
        List<StepStat> list3;
        StepRecycleAttrHelper stepRecycleAttrHelper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.U0() == BaseItemView.CARD_MODE.YEAR) {
                StepDetailViewModel detailViewModel = this.this$0.getDetailViewModel();
                LocalDate localDate = this.$lastWeekStartDay;
                LocalDate localDate2 = this.$lastWeekEndDay;
                this.label = 1;
                obj = detailViewModel.B0(localDate, localDate2, this);
            } else {
                StepDetailViewModel detailViewModel2 = this.this$0.getDetailViewModel();
                LocalDate localDate3 = this.$lastWeekStartDay;
                LocalDate localDate4 = this.$lastWeekEndDay;
                boolean z = this.$isPatch;
                this.label = 2;
                obj = detailViewModel2.z0(localDate3, localDate4, z, this);
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            list = (List) obj;
        } else {
            if (i != 2) {
                if (i == 3) {
                    list2 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    list3 = (List) obj;
                    List<StepStat> list4 = list3;
                    List<StepStat> list5 = list2;
                    stepRecycleAttrHelper = this.this$0.getStepRecycleAttrHelper();
                    if (stepRecycleAttrHelper != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                list2 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                list3 = (List) obj;
                List<StepStat> list42 = list3;
                List<StepStat> list52 = list2;
                stepRecycleAttrHelper = this.this$0.getStepRecycleAttrHelper();
                if (stepRecycleAttrHelper != null) {
                    LocalDate localDate5 = this.$lastWeekStartDay;
                    LocalDate localDate6 = this.$lastWeekEndDay;
                    LocalDate localDate7 = this.$startDate;
                    LocalDate localDate8 = this.$endDate;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(list52);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list42);
                    this.label = 5;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            list = (List) obj;
        }
        list2 = list;
        if (this.this$0.U0() == BaseItemView.CARD_MODE.YEAR) {
            StepDetailViewModel detailViewModel3 = this.this$0.getDetailViewModel();
            LocalDate localDate9 = this.$startDate;
            LocalDate localDate10 = this.$endDate;
            this.L$0 = list2;
            this.label = 3;
            obj = detailViewModel3.B0(localDate9, localDate10, this);
        } else {
            StepDetailViewModel detailViewModel4 = this.this$0.getDetailViewModel();
            LocalDate localDate11 = this.$startDate;
            LocalDate localDate12 = this.$endDate;
            boolean z2 = this.$isPatch;
            this.L$0 = list2;
            this.label = 4;
            obj = detailViewModel4.z0(localDate11, localDate12, z2, this);
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailBaseFrag$refreshStatView$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
