package com.heytap.health.step.detail.ui.stephistory2.fragment;

import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.oplus.aiunit.vision.StepStat;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Triple;", "Lcom/oplus/aiunit/vision/zdl;", "", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lkotlin/Triple;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag$fetchYearRangeStat$2", f = "StepDetailBaseFrag.kt", i = {}, l = {387, 388, 389}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class StepDetailBaseFrag$fetchYearRangeStat$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends StepStat, ? extends List<? extends StepStat>, ? extends List<? extends StepStat>>>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $lastWeekEndDay;
    final /* synthetic */ LocalDate $lastWeekStartDay;
    final /* synthetic */ LocalDate $startDate;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StepDetailBaseFrag this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailBaseFrag$fetchYearRangeStat$2(StepDetailBaseFrag stepDetailBaseFrag, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, Continuation<? super StepDetailBaseFrag$fetchYearRangeStat$2> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailBaseFrag;
        this.$startDate = localDate;
        this.$endDate = localDate2;
        this.$lastWeekStartDay = localDate3;
        this.$lastWeekEndDay = localDate4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailBaseFrag$fetchYearRangeStat$2(this.this$0, this.$startDate, this.$endDate, this.$lastWeekStartDay, this.$lastWeekEndDay, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends StepStat, ? extends List<? extends StepStat>, ? extends List<? extends StepStat>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Triple<StepStat, ? extends List<StepStat>, ? extends List<StepStat>>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        StepDetailBaseFrag$fetchYearRangeStat$2 stepDetailBaseFrag$fetchYearRangeStat$2;
        Object obj2;
        Object objB0;
        Object obj3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("StepDetailWeekFrag", "fetchRangeStat now thread:" + Thread.currentThread().getName());
            StepDetailViewModel detailViewModel = this.this$0.getDetailViewModel();
            LocalDate localDate = this.$startDate;
            LocalDate localDate2 = this.$endDate;
            this.label = 1;
            stepDetailBaseFrag$fetchYearRangeStat$2 = this;
            obj = StepDetailViewModel.y0(detailViewModel, localDate, localDate2, false, stepDetailBaseFrag$fetchYearRangeStat$2, 4, null);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj3 = this.L$1;
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
                return new Triple(obj2, obj3, obj);
            }
            Object obj4 = this.L$0;
            ResultKt.throwOnFailure(obj);
            stepDetailBaseFrag$fetchYearRangeStat$2 = this;
            obj2 = obj4;
            StepDetailViewModel detailViewModel2 = stepDetailBaseFrag$fetchYearRangeStat$2.this$0.getDetailViewModel();
            LocalDate localDate3 = stepDetailBaseFrag$fetchYearRangeStat$2.$startDate;
            LocalDate localDate4 = stepDetailBaseFrag$fetchYearRangeStat$2.$endDate;
            stepDetailBaseFrag$fetchYearRangeStat$2.L$0 = obj2;
            stepDetailBaseFrag$fetchYearRangeStat$2.L$1 = obj;
            stepDetailBaseFrag$fetchYearRangeStat$2.label = 3;
            objB0 = detailViewModel2.B0(localDate3, localDate4, stepDetailBaseFrag$fetchYearRangeStat$2);
            if (objB0 != coroutine_suspended) {
                obj3 = obj;
                obj = objB0;
                return new Triple(obj2, obj3, obj);
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        stepDetailBaseFrag$fetchYearRangeStat$2 = this;
        StepDetailViewModel detailViewModel3 = stepDetailBaseFrag$fetchYearRangeStat$2.this$0.getDetailViewModel();
        LocalDate localDate5 = stepDetailBaseFrag$fetchYearRangeStat$2.$lastWeekStartDay;
        LocalDate localDate6 = stepDetailBaseFrag$fetchYearRangeStat$2.$lastWeekEndDay;
        stepDetailBaseFrag$fetchYearRangeStat$2.L$0 = obj;
        stepDetailBaseFrag$fetchYearRangeStat$2.label = 2;
        Object objB02 = detailViewModel3.B0(localDate5, localDate6, stepDetailBaseFrag$fetchYearRangeStat$2);
        if (objB02 != coroutine_suspended) {
            Object obj5 = obj;
            obj = objB02;
            obj2 = obj5;
            StepDetailViewModel detailViewModel22 = stepDetailBaseFrag$fetchYearRangeStat$2.this$0.getDetailViewModel();
            LocalDate localDate32 = stepDetailBaseFrag$fetchYearRangeStat$2.$startDate;
            LocalDate localDate42 = stepDetailBaseFrag$fetchYearRangeStat$2.$endDate;
            stepDetailBaseFrag$fetchYearRangeStat$2.L$0 = obj2;
            stepDetailBaseFrag$fetchYearRangeStat$2.L$1 = obj;
            stepDetailBaseFrag$fetchYearRangeStat$2.label = 3;
            objB0 = detailViewModel22.B0(localDate32, localDate42, stepDetailBaseFrag$fetchYearRangeStat$2);
            if (objB0 != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Triple<StepStat, ? extends List<StepStat>, ? extends List<StepStat>>> continuation) {
        return ((StepDetailBaseFrag$fetchYearRangeStat$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
