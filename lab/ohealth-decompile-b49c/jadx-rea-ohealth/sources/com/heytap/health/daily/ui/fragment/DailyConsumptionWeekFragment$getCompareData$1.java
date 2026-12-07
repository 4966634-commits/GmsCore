package com.heytap.health.daily.ui.fragment;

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
@DebugMetadata(c = "com.heytap.health.daily.ui.fragment.DailyConsumptionWeekFragment$getCompareData$1", f = "DailyConsumptionWeekFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {263}, m = "invokeSuspend", n = {"startDate", "endDate", "lastWeekStartDay", "lastWeekEndDay", "beforeStatList", "afterStatList"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes10.dex */
public final class DailyConsumptionWeekFragment$getCompareData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ DailyConsumptionWeekFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.daily.ui.fragment.DailyConsumptionWeekFragment$getCompareData$1$1", f = "DailyConsumptionWeekFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.daily.ui.fragment.DailyConsumptionWeekFragment$getCompareData$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocalDate $endDate;
        final /* synthetic */ LocalDate $lastWeekEndDay;
        final /* synthetic */ LocalDate $lastWeekStartDay;
        final /* synthetic */ LocalDate $startDate;
        int label;
        final /* synthetic */ DailyConsumptionWeekFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DailyConsumptionWeekFragment dailyConsumptionWeekFragment, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = dailyConsumptionWeekFragment;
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
            t14 t14VarB2;
            v14 v14VarC2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper != null && (v14VarC2 = consumptionRecycleAttrHelper.c()) != null) {
                LocalDate localDate = this.$lastWeekStartDay;
                Intrinsics.checkNotNull(localDate);
                LocalDate localDate2 = this.$lastWeekEndDay;
                Intrinsics.checkNotNull(localDate2);
                LocalDate localDate3 = this.$startDate;
                LocalDate localDate4 = this.$endDate;
                Intrinsics.checkNotNull(localDate4);
                v14VarC2.v(localDate, localDate2, localDate3, localDate4);
            }
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper2 = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper2 != null && (t14VarB2 = consumptionRecycleAttrHelper2.b()) != null) {
                LocalDate localDate5 = this.$lastWeekStartDay;
                Intrinsics.checkNotNull(localDate5);
                LocalDate localDate6 = this.$lastWeekEndDay;
                Intrinsics.checkNotNull(localDate6);
                LocalDate localDate7 = this.$startDate;
                LocalDate localDate8 = this.$endDate;
                Intrinsics.checkNotNull(localDate8);
                t14VarB2.G(localDate5, localDate6, localDate7, localDate8);
            }
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper3 = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper3 != null && (v14VarC = consumptionRecycleAttrHelper3.c()) != null) {
                v14VarC.c();
            }
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper4 = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper4 != null && (t14VarB = consumptionRecycleAttrHelper4.b()) != null) {
                t14VarB.c();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyConsumptionWeekFragment$getCompareData$1(DailyConsumptionWeekFragment dailyConsumptionWeekFragment, Continuation<? super DailyConsumptionWeekFragment$getCompareData$1> continuation) {
        super(2, continuation);
        this.this$0 = dailyConsumptionWeekFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DailyConsumptionWeekFragment$getCompareData$1(this.this$0, continuation);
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
            LocalDate localDatePlusDays = localDateJ.plusDays(6L);
            LocalDate localDateMinusDays = localDateJ.minusDays(7L);
            LocalDate localDateMinusDays2 = localDateJ.minusDays(1L);
            f2b.o("DailyConsumptionWeekFragment", "getCompareData lastWeekStartDay " + localDateMinusDays + " lastWeekEndDay " + localDateMinusDays2 + " startDate" + localDateJ + " endDate" + localDatePlusDays);
            DailyConsumptionWeekFragment dailyConsumptionWeekFragment = this.this$0;
            Intrinsics.checkNotNull(localDateMinusDays);
            Intrinsics.checkNotNull(localDateMinusDays2);
            List<ConsumptionCompareData> listB3 = dailyConsumptionWeekFragment.b3(localDateMinusDays, localDateMinusDays2, this.this$0.L0());
            DailyConsumptionWeekFragment dailyConsumptionWeekFragment2 = this.this$0;
            Intrinsics.checkNotNull(localDatePlusDays);
            List<ConsumptionCompareData> listB32 = dailyConsumptionWeekFragment2.b3(localDateJ, localDatePlusDays, this.this$0.L0());
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper != null && (v14VarC = consumptionRecycleAttrHelper.c()) != null) {
                v14VarC.s(localDateMinusDays, localDateMinusDays2, localDateJ, localDatePlusDays, listB3, listB32);
            }
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper2 = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper2 != null && (t14VarB = consumptionRecycleAttrHelper2.b()) != null) {
                t14VarB.D(localDateMinusDays, localDateMinusDays2, localDateJ, localDatePlusDays, listB3, listB32);
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, localDateMinusDays, localDateMinusDays2, localDateJ, localDatePlusDays, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(localDateJ);
            this.L$1 = SpillingKt.nullOutSpilledVariable(localDatePlusDays);
            this.L$2 = SpillingKt.nullOutSpilledVariable(localDateMinusDays);
            this.L$3 = SpillingKt.nullOutSpilledVariable(localDateMinusDays2);
            this.L$4 = SpillingKt.nullOutSpilledVariable(listB3);
            this.L$5 = SpillingKt.nullOutSpilledVariable(listB32);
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
        return ((DailyConsumptionWeekFragment$getCompareData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
