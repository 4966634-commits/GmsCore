package com.heytap.health.step.detail.ui.stephistory2.fragment;

import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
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
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag$fetchRangeStat$2", f = "StepDetailBaseFrag.kt", i = {}, l = {365, 366, 368, 369, 371, 372}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepDetailBaseFrag$fetchRangeStat$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Triple<? extends StepStat, ? extends List<? extends StepStat>, ? extends List<? extends StepStat>>>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $lastWeekEndDay;
    final /* synthetic */ LocalDate $lastWeekStartDay;
    final /* synthetic */ LocalDate $startDate;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StepDetailBaseFrag this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailBaseFrag$fetchRangeStat$2(StepDetailBaseFrag stepDetailBaseFrag, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, Continuation<? super StepDetailBaseFrag$fetchRangeStat$2> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailBaseFrag;
        this.$startDate = localDate;
        this.$endDate = localDate2;
        this.$lastWeekStartDay = localDate3;
        this.$lastWeekEndDay = localDate4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailBaseFrag$fetchRangeStat$2(this.this$0, this.$startDate, this.$endDate, this.$lastWeekStartDay, this.$lastWeekEndDay, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Triple<? extends StepStat, ? extends List<? extends StepStat>, ? extends List<? extends StepStat>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Triple<StepStat, ? extends List<StepStat>, ? extends List<StepStat>>>) continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0084, code lost:
    
        if (r9 == r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a1, code lost:
    
        if (r9 == r0) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0113  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        StepDetailBaseFrag$fetchRangeStat$2 stepDetailBaseFrag$fetchRangeStat$2;
        StepStat stepStat;
        StepStat stepStat2;
        List list;
        StepStat stepStat3;
        List list2;
        List list3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                f2b.o("StepDetailWeekFrag", "fetchRangeStat now thread:" + Thread.currentThread().getName());
                if (this.this$0.U0() != BaseItemView.CARD_MODE.YEAR) {
                    StepDetailViewModel detailViewModel = this.this$0.getDetailViewModel();
                    LocalDate localDate = this.$startDate;
                    LocalDate localDate2 = this.$endDate;
                    this.label = 2;
                    stepDetailBaseFrag$fetchRangeStat$2 = this;
                    obj = StepDetailViewModel.y0(detailViewModel, localDate, localDate2, false, stepDetailBaseFrag$fetchRangeStat$2, 4, null);
                    break;
                } else {
                    StepDetailViewModel detailViewModel2 = this.this$0.getDetailViewModel();
                    LocalDate localDate3 = this.$startDate;
                    LocalDate localDate4 = this.$endDate;
                    this.label = 1;
                    obj = detailViewModel2.D0(localDate3, localDate4, this);
                    break;
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(obj);
                stepStat = (StepStat) obj;
                stepDetailBaseFrag$fetchRangeStat$2 = this;
                if (stepDetailBaseFrag$fetchRangeStat$2.this$0.U0() != BaseItemView.CARD_MODE.YEAR) {
                    StepDetailViewModel detailViewModel3 = stepDetailBaseFrag$fetchRangeStat$2.this$0.getDetailViewModel();
                    LocalDate localDate5 = stepDetailBaseFrag$fetchRangeStat$2.$lastWeekStartDay;
                    LocalDate localDate6 = stepDetailBaseFrag$fetchRangeStat$2.$lastWeekEndDay;
                    stepDetailBaseFrag$fetchRangeStat$2.L$0 = stepStat;
                    stepDetailBaseFrag$fetchRangeStat$2.label = 3;
                    Object objB0 = detailViewModel3.B0(localDate5, localDate6, stepDetailBaseFrag$fetchRangeStat$2);
                    if (objB0 != coroutine_suspended) {
                        stepStat2 = stepStat;
                        obj = objB0;
                        list = (List) obj;
                        stepStat3 = stepStat2;
                        if (stepDetailBaseFrag$fetchRangeStat$2.this$0.U0() != BaseItemView.CARD_MODE.YEAR) {
                            StepDetailViewModel detailViewModel4 = stepDetailBaseFrag$fetchRangeStat$2.this$0.getDetailViewModel();
                            LocalDate localDate7 = stepDetailBaseFrag$fetchRangeStat$2.$startDate;
                            LocalDate localDate8 = stepDetailBaseFrag$fetchRangeStat$2.$endDate;
                            stepDetailBaseFrag$fetchRangeStat$2.L$0 = stepStat3;
                            stepDetailBaseFrag$fetchRangeStat$2.L$1 = list;
                            stepDetailBaseFrag$fetchRangeStat$2.label = 5;
                            Object objB02 = detailViewModel4.B0(localDate7, localDate8, stepDetailBaseFrag$fetchRangeStat$2);
                            if (objB02 != coroutine_suspended) {
                                list2 = list;
                                obj = objB02;
                                list3 = (List) obj;
                                return new Triple(stepStat3, list2, list3);
                            }
                        } else {
                            StepDetailViewModel detailViewModel5 = stepDetailBaseFrag$fetchRangeStat$2.this$0.getDetailViewModel();
                            LocalDate localDate9 = stepDetailBaseFrag$fetchRangeStat$2.$startDate;
                            LocalDate localDate10 = stepDetailBaseFrag$fetchRangeStat$2.$endDate;
                            stepDetailBaseFrag$fetchRangeStat$2.L$0 = stepStat3;
                            stepDetailBaseFrag$fetchRangeStat$2.L$1 = list;
                            stepDetailBaseFrag$fetchRangeStat$2.label = 6;
                            Object objA0 = StepDetailViewModel.A0(detailViewModel5, localDate9, localDate10, false, stepDetailBaseFrag$fetchRangeStat$2, 4, null);
                            if (objA0 != coroutine_suspended) {
                                list2 = list;
                                obj = objA0;
                                list3 = (List) obj;
                                return new Triple(stepStat3, list2, list3);
                            }
                        }
                    }
                } else {
                    StepDetailViewModel detailViewModel6 = stepDetailBaseFrag$fetchRangeStat$2.this$0.getDetailViewModel();
                    LocalDate localDate11 = stepDetailBaseFrag$fetchRangeStat$2.$lastWeekStartDay;
                    LocalDate localDate12 = stepDetailBaseFrag$fetchRangeStat$2.$lastWeekEndDay;
                    stepDetailBaseFrag$fetchRangeStat$2.L$0 = stepStat;
                    stepDetailBaseFrag$fetchRangeStat$2.label = 4;
                    Object objA02 = StepDetailViewModel.A0(detailViewModel6, localDate11, localDate12, false, stepDetailBaseFrag$fetchRangeStat$2, 4, null);
                    if (objA02 != coroutine_suspended) {
                        stepStat2 = stepStat;
                        obj = objA02;
                        list = (List) obj;
                        stepStat3 = stepStat2;
                        if (stepDetailBaseFrag$fetchRangeStat$2.this$0.U0() != BaseItemView.CARD_MODE.YEAR) {
                        }
                    }
                }
                return coroutine_suspended;
            case 2:
                ResultKt.throwOnFailure(obj);
                stepDetailBaseFrag$fetchRangeStat$2 = this;
                stepStat = (StepStat) obj;
                if (stepDetailBaseFrag$fetchRangeStat$2.this$0.U0() != BaseItemView.CARD_MODE.YEAR) {
                }
                return coroutine_suspended;
            case 3:
                stepStat2 = (StepStat) this.L$0;
                ResultKt.throwOnFailure(obj);
                stepDetailBaseFrag$fetchRangeStat$2 = this;
                list = (List) obj;
                stepStat3 = stepStat2;
                if (stepDetailBaseFrag$fetchRangeStat$2.this$0.U0() != BaseItemView.CARD_MODE.YEAR) {
                }
                return coroutine_suspended;
            case 4:
                stepStat2 = (StepStat) this.L$0;
                ResultKt.throwOnFailure(obj);
                stepDetailBaseFrag$fetchRangeStat$2 = this;
                list = (List) obj;
                stepStat3 = stepStat2;
                if (stepDetailBaseFrag$fetchRangeStat$2.this$0.U0() != BaseItemView.CARD_MODE.YEAR) {
                }
                return coroutine_suspended;
            case 5:
                list2 = (List) this.L$1;
                stepStat3 = (StepStat) this.L$0;
                ResultKt.throwOnFailure(obj);
                list3 = (List) obj;
                return new Triple(stepStat3, list2, list3);
            case 6:
                list2 = (List) this.L$1;
                stepStat3 = (StepStat) this.L$0;
                ResultKt.throwOnFailure(obj);
                list3 = (List) obj;
                return new Triple(stepStat3, list2, list3);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Triple<StepStat, ? extends List<StepStat>, ? extends List<StepStat>>> continuation) {
        return ((StepDetailBaseFrag$fetchRangeStat$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
