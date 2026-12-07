package com.heytap.health.menstrual_period.view;

import com.github.mikephil.charting.data.PieEntry;
import com.heytap.health.menstrual.data.DateType;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.view.MenstrualPieChart;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.view.MenstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1", f = "MenstrualPieChart.kt", i = {0}, l = {36}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1\n*L\n1#1,40:1\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1 extends SuspendLambda implements Function2<FlowCollector<? super PieEntry>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Cycle $cycle$inlined;
    final /* synthetic */ CycleDataHandler $cycleDataHandler$inlined;
    final /* synthetic */ Period $predictPeriod$inlined;
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MenstrualPieChart this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1$1\n+ 2 MenstrualPieChart.kt\ncom/heytap/health/menstrual_period/view/MenstrualPieChart$setMenstrualPieData$1\n*L\n1#1,38:1\n77#2,7:39\n*E\n"})
    /* renamed from: com.heytap.health.menstrual_period.view.MenstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector<PieEntry> i;
        public final /* synthetic */ Cycle j;
        public final /* synthetic */ CycleDataHandler k;
        public final /* synthetic */ MenstrualPieChart l;
        public final /* synthetic */ Period m;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.heytap.health.menstrual_period.view.MenstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1$1", f = "MenstrualPieChart.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {44}, m = "emit", n = {"value", "$completion", "$this$invokeSuspend_u24lambda_u240", "tempDate", "type", "entryData", ResourcesUtil.ResourceType.DRAWABLE, "range", "$i$a$-transform-MenstrualPieChart$setMenstrualPieData$1$pieEntries$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"})
        /* renamed from: com.heytap.health.menstrual_period.view.MenstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03651 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            int label;
            /* synthetic */ Object result;

            public C03651(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        public AnonymousClass1(FlowCollector flowCollector, Cycle cycle, CycleDataHandler cycleDataHandler, MenstrualPieChart menstrualPieChart, Period period) {
            this.j = cycle;
            this.k = cycleDataHandler;
            this.l = menstrualPieChart;
            this.m = period;
            this.i = flowCollector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            C03651 c03651;
            if (continuation instanceof C03651) {
                c03651 = (C03651) continuation;
                int i = c03651.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c03651.label = i - Integer.MIN_VALUE;
                } else {
                    c03651 = new C03651(continuation);
                }
            }
            Object obj = c03651.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c03651.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector<PieEntry> flowCollector = this.i;
                int iIntValue = ((Number) t).intValue();
                LocalDate localDatePlusDays = y45.A(this.j.getStartDate(), null, 1, null).plusDays(iIntValue);
                CycleDataHandler cycleDataHandler = this.k;
                Cycle cycle = this.j;
                Intrinsics.checkNotNull(localDatePlusDays);
                List<DateType> listV = cycleDataHandler.v(cycle, localDatePlusDays);
                MenstrualPieChart.EntryData entryDataH = this.l.h(localDatePlusDays, listV, this.m);
                MenstrualDrawable menstrualDrawableI = Intrinsics.areEqual(localDatePlusDays, y45.A(this.j.getStartDate(), null, 1, null)) ? this.l.i(listV, localDatePlusDays) : this.l.g(listV);
                PieEntry pieEntry = new PieEntry(1.0f, menstrualDrawableI, entryDataH);
                c03651.L$0 = SpillingKt.nullOutSpilledVariable(t);
                c03651.L$1 = SpillingKt.nullOutSpilledVariable(c03651);
                c03651.L$2 = SpillingKt.nullOutSpilledVariable(flowCollector);
                c03651.L$3 = SpillingKt.nullOutSpilledVariable(localDatePlusDays);
                c03651.L$4 = SpillingKt.nullOutSpilledVariable(listV);
                c03651.L$5 = SpillingKt.nullOutSpilledVariable(entryDataH);
                c03651.L$6 = SpillingKt.nullOutSpilledVariable(menstrualDrawableI);
                c03651.I$0 = iIntValue;
                c03651.I$1 = 0;
                c03651.label = 1;
                if (flowCollector.emit(pieEntry, c03651) == coroutine_suspended) {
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
    public MenstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1(Flow flow, Continuation continuation, Cycle cycle, CycleDataHandler cycleDataHandler, MenstrualPieChart menstrualPieChart, Period period) {
        super(2, continuation);
        this.$this_transform = flow;
        this.$cycle$inlined = cycle;
        this.$cycleDataHandler$inlined = cycleDataHandler;
        this.this$0 = menstrualPieChart;
        this.$predictPeriod$inlined = period;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MenstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1 menstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1 = new MenstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1(this.$this_transform, continuation, this.$cycle$inlined, this.$cycleDataHandler$inlined, this.this$0, this.$predictPeriod$inlined);
        menstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1.L$0 = obj;
        return menstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Flow flow = this.$this_transform;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(flowCollector, this.$cycle$inlined, this.$cycleDataHandler$inlined, this.this$0, this.$predictPeriod$inlined);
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
    public final Object invoke(FlowCollector<? super PieEntry> flowCollector, Continuation<? super Unit> continuation) {
        return ((MenstrualPieChart$setMenstrualPieData$1$invokeSuspend$$inlined$transform$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
