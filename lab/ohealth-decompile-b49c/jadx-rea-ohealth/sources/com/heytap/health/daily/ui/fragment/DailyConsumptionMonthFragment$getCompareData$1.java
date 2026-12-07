package com.heytap.health.daily.ui.fragment;

import androidx.media3.extractor.ts.TsExtractor;
import com.heytap.health.daily.bean.ConsumptionCompareData;
import com.heytap.health.daily.utils.ConsumptionRecycleAttrHelper;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.t14;
import com.oplus.aiunit.vision.u45;
import com.oplus.aiunit.vision.v14;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.daily.ui.fragment.DailyConsumptionMonthFragment$getCompareData$1", f = "DailyConsumptionMonthFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {TsExtractor.TS_STREAM_TYPE_DTS}, m = "invokeSuspend", n = {"startDate", "endDate", "lastWeekStartDay", "lastWeekEndDay", "beforeStatList", "afterStatList"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes10.dex */
public final class DailyConsumptionMonthFragment$getCompareData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ DailyConsumptionMonthFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.daily.ui.fragment.DailyConsumptionMonthFragment$getCompareData$1$1", f = "DailyConsumptionMonthFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.daily.ui.fragment.DailyConsumptionMonthFragment$getCompareData$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocalDate $endDate;
        final /* synthetic */ LocalDate $lastWeekEndDay;
        final /* synthetic */ LocalDate $lastWeekStartDay;
        final /* synthetic */ LocalDate $startDate;
        int label;
        final /* synthetic */ DailyConsumptionMonthFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DailyConsumptionMonthFragment dailyConsumptionMonthFragment, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = dailyConsumptionMonthFragment;
            this.$lastWeekStartDay = localDate;
            this.$lastWeekEndDay = localDate2;
            this.$startDate = localDate3;
            this.$endDate = localDate4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$lastWeekStartDay, this.$lastWeekEndDay, this.$startDate, this.$endDate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            t14 t14VarB;
            v14 v14VarC;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper != null && (v14VarC = consumptionRecycleAttrHelper.c()) != null) {
                LocalDate localDate = this.$lastWeekStartDay;
                Intrinsics.checkNotNull(localDate);
                LocalDate localDate2 = this.$lastWeekEndDay;
                Intrinsics.checkNotNull(localDate2);
                LocalDate localDate3 = this.$startDate;
                LocalDate localDate4 = this.$endDate;
                Intrinsics.checkNotNull(localDate4);
                v14VarC.v(localDate, localDate2, localDate3, localDate4);
            }
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper2 = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper2 != null && (t14VarB = consumptionRecycleAttrHelper2.b()) != null) {
                LocalDate localDate5 = this.$lastWeekStartDay;
                Intrinsics.checkNotNull(localDate5);
                LocalDate localDate6 = this.$lastWeekEndDay;
                Intrinsics.checkNotNull(localDate6);
                LocalDate localDate7 = this.$startDate;
                LocalDate localDate8 = this.$endDate;
                Intrinsics.checkNotNull(localDate8);
                t14VarB.G(localDate5, localDate6, localDate7, localDate8);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyConsumptionMonthFragment$getCompareData$1(DailyConsumptionMonthFragment dailyConsumptionMonthFragment, Continuation<? super DailyConsumptionMonthFragment$getCompareData$1> continuation) {
        super(2, continuation);
        this.this$0 = dailyConsumptionMonthFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DailyConsumptionMonthFragment$getCompareData$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        t14 t14VarB;
        v14 v14VarC;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LocalDate localDateJ = u45.INSTANCE.j(this.this$0.getLastStartTime());
            LocalDate localDatePlusDays = localDateJ.plusDays(30L);
            LocalDate localDateMinusMonths = localDateJ.minusMonths(1L);
            LocalDate localDateMinusDays = localDateJ.minusDays(1L);
            f2b.o("DailyConsumptionMonthFragment", "getCompareData lastWeekStartDay " + localDateMinusMonths + " lastWeekEndDay " + localDateMinusDays + " startDate" + localDateJ + " endDate" + localDatePlusDays);
            DailyConsumptionMonthFragment dailyConsumptionMonthFragment = this.this$0;
            Intrinsics.checkNotNull(localDateMinusMonths);
            Intrinsics.checkNotNull(localDateMinusDays);
            List<ConsumptionCompareData> listD3 = dailyConsumptionMonthFragment.d3(localDateMinusMonths, localDateMinusDays, this.this$0.L0());
            DailyConsumptionMonthFragment dailyConsumptionMonthFragment2 = this.this$0;
            Intrinsics.checkNotNull(localDatePlusDays);
            List<ConsumptionCompareData> listD32 = dailyConsumptionMonthFragment2.d3(localDateJ, localDatePlusDays, this.this$0.L0());
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper != null && (v14VarC = consumptionRecycleAttrHelper.c()) != null) {
                v14VarC.s(localDateMinusMonths, localDateMinusDays, localDateJ, localDatePlusDays, listD3, listD32);
            }
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper2 = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper2 != null && (t14VarB = consumptionRecycleAttrHelper2.b()) != null) {
                t14VarB.D(localDateMinusMonths, localDateMinusDays, localDateJ, localDatePlusDays, listD3, listD32);
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, localDateMinusMonths, localDateMinusDays, localDateJ, localDatePlusDays, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(localDateJ);
            this.L$1 = SpillingKt.nullOutSpilledVariable(localDatePlusDays);
            this.L$2 = SpillingKt.nullOutSpilledVariable(localDateMinusMonths);
            this.L$3 = SpillingKt.nullOutSpilledVariable(localDateMinusDays);
            this.L$4 = SpillingKt.nullOutSpilledVariable(listD3);
            this.L$5 = SpillingKt.nullOutSpilledVariable(listD32);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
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
        return ((DailyConsumptionMonthFragment$getCompareData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
