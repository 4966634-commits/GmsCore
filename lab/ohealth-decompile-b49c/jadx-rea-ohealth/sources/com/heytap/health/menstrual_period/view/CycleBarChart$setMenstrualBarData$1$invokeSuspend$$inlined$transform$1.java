package com.heytap.health.menstrual_period.view;

import com.github.mikephil.charting.data.BarEntry;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.y45;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.view.CycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1", f = "CycleBarChart.kt", i = {0}, l = {36}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1\n*L\n1#1,40:1\n*E\n"})
/* loaded from: classes10.dex */
public final class CycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1 extends SuspendLambda implements Function2<FlowCollector<? super BarEntry>, Continuation<? super Unit>, Object> {
    final /* synthetic */ List $cycleList$inlined;
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1$1\n+ 2 CycleBarChart.kt\ncom/heytap/health/menstrual_period/view/CycleBarChart$setMenstrualBarData$1\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n58#2:39\n59#2,2:43\n57#2,15:45\n774#3:40\n865#3,2:41\n*S KotlinDebug\n*F\n+ 1 CycleBarChart.kt\ncom/heytap/health/menstrual_period/view/CycleBarChart$setMenstrualBarData$1\n*L\n58#1:40\n58#1:41,2\n*E\n"})
    /* renamed from: com.heytap.health.menstrual_period.view.CycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector<BarEntry> i;
        public final /* synthetic */ List j;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.menstrual_period.view.CycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1$1", f = "CycleBarChart.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {52}, m = "emit", n = {"value", "$completion", "cycle", "$this$invokeSuspend_u24lambda_u242", "$i$a$-transform-CycleBarChart$setMenstrualBarData$1$barEntries$1", "cycleDays", "periodDays"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2"})
        /* renamed from: com.heytap.health.menstrual_period.view.CycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03631 extends ContinuationImpl {
            int I$0;
            int I$1;
            int I$2;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public C03631(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(FlowCollector flowCollector, List list) {
            this.j = list;
            this.i = flowCollector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            C03631 c03631;
            if (continuation instanceof C03631) {
                c03631 = (C03631) continuation;
                int i = c03631.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c03631.label = i - Integer.MIN_VALUE;
                } else {
                    c03631 = new C03631(continuation);
                }
            }
            Object obj = c03631.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c03631.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector<BarEntry> flowCollector = this.i;
                Cycle cycle = (Cycle) t;
                List<Period> listE = cycle.e();
                ArrayList<Period> arrayList = new ArrayList();
                for (T t2 : listE) {
                    if (((Period) t2).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                        arrayList.add(t2);
                    }
                }
                int iF = 0;
                for (Period period : arrayList) {
                    iF += y45.f(y45.A(period.getStartDate(), null, 1, null), y45.A(period.getEndDate(), null, 1, null));
                }
                int iF2 = y45.f(y45.A(cycle.getStartDate(), null, 1, null), y45.A(cycle.getEndDate(), null, 1, null));
                BarEntry barEntry = new BarEntry(this.j.indexOf(cycle), new float[]{iF, iF2 - iF}, cycle);
                c03631.L$0 = SpillingKt.nullOutSpilledVariable(t);
                c03631.L$1 = SpillingKt.nullOutSpilledVariable(c03631);
                c03631.L$2 = SpillingKt.nullOutSpilledVariable(cycle);
                c03631.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                c03631.I$0 = 0;
                c03631.I$1 = iF2;
                c03631.I$2 = iF;
                c03631.label = 1;
                if (flowCollector.emit(barEntry, c03631) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1(Flow flow, Continuation continuation, List list) {
        super(2, continuation);
        this.$this_transform = flow;
        this.$cycleList$inlined = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1 cycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1 = new CycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1(this.$this_transform, continuation, this.$cycleList$inlined);
        cycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1.L$0 = obj;
        return cycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Flow flow = this.$this_transform;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(flowCollector, this.$cycleList$inlined);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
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
    public final Object invoke(FlowCollector<? super BarEntry> flowCollector, Continuation<? super Unit> continuation) {
        return ((CycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
