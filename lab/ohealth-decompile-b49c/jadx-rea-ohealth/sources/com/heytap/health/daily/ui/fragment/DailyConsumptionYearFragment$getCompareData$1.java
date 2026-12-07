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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.daily.ui.fragment.DailyConsumptionYearFragment$getCompareData$1", f = "DailyConsumptionYearFragment.kt", i = {0, 0, 0, 0, 0, 0}, l = {167}, m = "invokeSuspend", n = {"lastMonthStartDay", "lastMonthEndDay", "startDate", "endDate", "beforeYearStats", "afterYearStats"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes10.dex */
public final class DailyConsumptionYearFragment$getCompareData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ DailyConsumptionYearFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.daily.ui.fragment.DailyConsumptionYearFragment$getCompareData$1$2", f = "DailyConsumptionYearFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.daily.ui.fragment.DailyConsumptionYearFragment$getCompareData$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocalDate $endDate;
        final /* synthetic */ LocalDate $lastMonthEndDay;
        final /* synthetic */ LocalDate $lastMonthStartDay;
        final /* synthetic */ LocalDate $startDate;
        int label;
        final /* synthetic */ DailyConsumptionYearFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DailyConsumptionYearFragment dailyConsumptionYearFragment, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, LocalDate localDate4, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = dailyConsumptionYearFragment;
            this.$lastMonthStartDay = localDate;
            this.$lastMonthEndDay = localDate2;
            this.$startDate = localDate3;
            this.$endDate = localDate4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$lastMonthStartDay, this.$lastMonthEndDay, this.$startDate, this.$endDate, continuation);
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
                v14VarC2.v(this.$lastMonthStartDay, this.$lastMonthEndDay, this.$startDate, this.$endDate);
            }
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper2 = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper2 != null && (t14VarB2 = consumptionRecycleAttrHelper2.b()) != null) {
                t14VarB2.G(this.$lastMonthStartDay, this.$lastMonthEndDay, this.$startDate, this.$endDate);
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
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyConsumptionYearFragment$getCompareData$1(DailyConsumptionYearFragment dailyConsumptionYearFragment, Continuation<? super DailyConsumptionYearFragment$getCompareData$1> continuation) {
        super(2, continuation);
        this.this$0 = dailyConsumptionYearFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DailyConsumptionYearFragment$getCompareData$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        t14 t14VarB;
        v14 v14VarC;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            u45.Companion companion = u45.INSTANCE;
            u45.Companion.WeekPair weekPairS = companion.s(companion.j(companion.f(this.this$0.getLastStartTime())), companion.j(companion.h(this.this$0.getLastEndTime())));
            f2b.o("DailyConsumptionYearFragment", "getCompareData " + weekPairS);
            LocalDate beforeStartDate = weekPairS.getBeforeStartDate();
            LocalDate beforeEndDate = weekPairS.getBeforeEndDate();
            LocalDate startDate = weekPairS.getStartDate();
            LocalDate endDate = weekPairS.getEndDate();
            DailyConsumptionYearFragment dailyConsumptionYearFragment = this.this$0;
            List<ConsumptionCompareData> listJ3 = dailyConsumptionYearFragment.j3(beforeStartDate, beforeEndDate, dailyConsumptionYearFragment.L0());
            DailyConsumptionYearFragment dailyConsumptionYearFragment2 = this.this$0;
            List<ConsumptionCompareData> listJ32 = dailyConsumptionYearFragment2.j3(startDate, endDate, dailyConsumptionYearFragment2.L0());
            f2b.o("DailyConsumptionYearFragment", "getCompareData map data " + listJ3 + " \n " + listJ32);
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper != null && (v14VarC = consumptionRecycleAttrHelper.c()) != null) {
                v14VarC.s(beforeStartDate, beforeEndDate, startDate, endDate, listJ3, listJ32);
            }
            ConsumptionRecycleAttrHelper consumptionRecycleAttrHelper2 = this.this$0.getConsumptionRecycleAttrHelper();
            if (consumptionRecycleAttrHelper2 != null && (t14VarB = consumptionRecycleAttrHelper2.b()) != null) {
                t14VarB.D(beforeStartDate, beforeEndDate, startDate, endDate, listJ3, listJ32);
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, beforeStartDate, beforeEndDate, startDate, endDate, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(beforeStartDate);
            this.L$1 = SpillingKt.nullOutSpilledVariable(beforeEndDate);
            this.L$2 = SpillingKt.nullOutSpilledVariable(startDate);
            this.L$3 = SpillingKt.nullOutSpilledVariable(endDate);
            this.L$4 = SpillingKt.nullOutSpilledVariable(listJ3);
            this.L$5 = SpillingKt.nullOutSpilledVariable(listJ32);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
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
        return ((DailyConsumptionYearFragment$getCompareData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
