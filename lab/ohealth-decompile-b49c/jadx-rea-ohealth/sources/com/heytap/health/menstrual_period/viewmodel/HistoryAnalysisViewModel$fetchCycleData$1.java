package com.heytap.health.menstrual_period.viewmodel;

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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel$fetchCycleData$1", f = "HistoryAnalysisViewModel.kt", i = {0}, l = {116}, m = "invokeSuspend", n = {"allCycleList"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nHistoryAnalysisViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryAnalysisViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel$fetchCycleData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n774#2:251\n865#2,2:252\n774#2:254\n865#2,2:255\n1869#2:257\n1870#2:259\n1#3:258\n*S KotlinDebug\n*F\n+ 1 HistoryAnalysisViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel$fetchCycleData$1\n*L\n120#1:251\n120#1:252,2\n124#1:254\n124#1:255,2\n132#1:257\n132#1:259\n*E\n"})
/* loaded from: classes10.dex */
public final class HistoryAnalysisViewModel$fetchCycleData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Cycle> $cycleList;
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    Object L$0;
    int label;
    final /* synthetic */ HistoryAnalysisViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryAnalysisViewModel$fetchCycleData$1(List<Cycle> list, HistoryAnalysisViewModel historyAnalysisViewModel, long j, long j2, Continuation<? super HistoryAnalysisViewModel$fetchCycleData$1> continuation) {
        super(2, continuation);
        this.$cycleList = list;
        this.this$0 = historyAnalysisViewModel;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HistoryAnalysisViewModel$fetchCycleData$1(this.$cycleList, this.this$0, this.$startTime, this.$endTime, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List listF;
        ArrayList<Cycle> arrayList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<Cycle> list = this.$cycleList;
            listF = list != null ? this.this$0.F(list) : null;
            List list2 = listF;
            if (list2 == null || list2.isEmpty()) {
                HistoryAnalysisViewModel historyAnalysisViewModel = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable(listF);
                this.label = 1;
                obj = historyAnalysisViewModel.S(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List list3 = listF;
            long j = this.$startTime;
            long j2 = this.$endTime;
            arrayList = new ArrayList();
            for (Object obj2 : list3) {
                Cycle cycle = (Cycle) obj2;
                if (j <= cycle.getStartDate() && cycle.getEndDate() <= j2) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.isEmpty()) {
                long j3 = this.$startTime;
                long j4 = this.$endTime;
                arrayList = new ArrayList();
                for (Object obj3 : list3) {
                    Cycle cycle2 = (Cycle) obj3;
                    long startDate = cycle2.getStartDate();
                    if (j3 > startDate || startDate > j4) {
                        long endDate = cycle2.getEndDate();
                        if (j3 > endDate || endDate > j4) {
                        }
                    }
                    arrayList.add(obj3);
                }
            }
            if (arrayList.isEmpty()) {
                int i2 = 0;
                int iE = 0;
                for (Cycle cycle3 : arrayList) {
                    iE += y45.e(cycle3.getStartDate(), cycle3.getEndDate());
                    int iE2 = 0;
                    for (Period period : cycle3.e()) {
                        iE2 += y45.e(period.getStartDate(), period.getEndDate());
                    }
                    i2 += iE2;
                }
                this.this$0._avgPeriodDays.postValue(Boxing.boxInt((int) Math.round(i2 / arrayList.size())));
                if (i2 == 0) {
                    this.this$0._avgCycleDays.postValue(Boxing.boxInt(0));
                } else {
                    this.this$0._avgCycleDays.postValue(Boxing.boxInt((int) Math.round(iE / arrayList.size())));
                }
            } else {
                this.this$0._avgCycleDays.postValue(Boxing.boxInt(0));
                this.this$0._avgPeriodDays.postValue(Boxing.boxInt(0));
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        listF = (List) obj;
        List list32 = listF;
        long j5 = this.$startTime;
        long j22 = this.$endTime;
        arrayList = new ArrayList();
        while (r5.hasNext()) {
        }
        if (arrayList.isEmpty()) {
        }
        if (arrayList.isEmpty()) {
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HistoryAnalysisViewModel$fetchCycleData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
