package com.heytap.health.hrv.viewmodel;

import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.oplus.aiunit.vision.gm8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.StressDataAnalyzeVM$fetchStatData$1", f = "StressDataAnalyzeVM.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {193, 194}, m = "invokeSuspend", n = {"$this$launch", "stressStatDeferred", "sleepStatDeferred", "time", "$this$launch", "stressStatDeferred", "sleepStatDeferred", "stressStats", "time"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"})
@SourceDebugExtension({"SMAP\nStressDataAnalyzeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressDataAnalyzeVM.kt\ncom/heytap/health/hrv/viewmodel/StressDataAnalyzeVM$fetchStatData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,409:1\n1869#2,2:410\n*S KotlinDebug\n*F\n+ 1 StressDataAnalyzeVM.kt\ncom/heytap/health/hrv/viewmodel/StressDataAnalyzeVM$fetchStatData$1\n*L\n216#1:410,2\n*E\n"})
/* loaded from: classes10.dex */
public final class StressDataAnalyzeVM$fetchStatData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $yesterdayStartTime;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ StressDataAnalyzeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressDataAnalyzeVM$fetchStatData$1(long j, StressDataAnalyzeVM stressDataAnalyzeVM, long j2, Continuation<? super StressDataAnalyzeVM$fetchStatData$1> continuation) {
        super(2, continuation);
        this.$endTime = j;
        this.this$0 = stressDataAnalyzeVM;
        this.$yesterdayStartTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StressDataAnalyzeVM$fetchStatData$1 stressDataAnalyzeVM$fetchStatData$1 = new StressDataAnalyzeVM$fetchStatData$1(this.$endTime, this.this$0, this.$yesterdayStartTime, continuation);
        stressDataAnalyzeVM$fetchStatData$1.L$0 = obj;
        return stressDataAnalyzeVM$fetchStatData$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        Deferred deferredAsync$default;
        Object objAwait;
        Deferred deferred;
        Object objAwait2;
        List<PhysicalMentalStat> list;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        PhysicalMentalStat physicalMentalStat = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new StressDataAnalyzeVM$fetchStatData$1$stressStatDeferred$1(this.this$0, this.$yesterdayStartTime, this.$endTime, null), 3, null);
            jCurrentTimeMillis = System.currentTimeMillis();
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new StressDataAnalyzeVM$fetchStatData$1$sleepStatDeferred$1(this.this$0, jCurrentTimeMillis, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
            this.L$2 = deferredAsync$default;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            objAwait = deferredAsync$default2.await(this);
            if (objAwait != coroutine_suspended) {
                deferred = deferredAsync$default2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$3;
            ResultKt.throwOnFailure(obj);
            objAwait2 = obj;
            List list2 = (List) objAwait2;
            StressDataAnalyzeVM stressDataAnalyzeVM = this.this$0;
            if (list.size() == 2) {
                PhysicalMentalStat physicalMentalStat2 = (PhysicalMentalStat) list.get(0);
                PhysicalMentalStat physicalMentalStat3 = (PhysicalMentalStat) list.get(1);
                if (physicalMentalStat2.getAvgStress() == 0 || physicalMentalStat3.getAvgStress() == 0) {
                    stressDataAnalyzeVM._increasePercent.postValue(Boxing.boxInt(Integer.MAX_VALUE));
                } else {
                    stressDataAnalyzeVM._increasePercent.postValue(Boxing.boxInt(((physicalMentalStat3.getAvgStress() - physicalMentalStat2.getAvgStress()) * 100) / physicalMentalStat2.getAvgStress()));
                }
                stressDataAnalyzeVM.M(physicalMentalStat3.getAvgStress());
                stressDataAnalyzeVM._todayStat.postValue(physicalMentalStat3);
            }
            SleepDayStat sleepDayStat = !list2.isEmpty() ? null : (SleepDayStat) list2.get(0);
            LocalDate localDateG = gm8.INSTANCE.g(this.$endTime);
            for (PhysicalMentalStat physicalMentalStat4 : list) {
                if (h55.a(physicalMentalStat4.getDate()) == z45.x(localDateG)) {
                    physicalMentalStat = physicalMentalStat4;
                }
            }
            if (physicalMentalStat != null) {
                this.this$0.z(this.$endTime, physicalMentalStat, sleepDayStat);
            }
            return Unit.INSTANCE;
        }
        long j = this.J$0;
        deferredAsync$default = (Deferred) this.L$2;
        deferred = (Deferred) this.L$1;
        ResultKt.throwOnFailure(obj);
        jCurrentTimeMillis = j;
        objAwait = obj;
        List list3 = (List) objAwait;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
        this.L$3 = list3;
        this.J$0 = jCurrentTimeMillis;
        this.label = 2;
        objAwait2 = deferredAsync$default.await(this);
        if (objAwait2 != coroutine_suspended) {
            list = list3;
            List list22 = (List) objAwait2;
            StressDataAnalyzeVM stressDataAnalyzeVM2 = this.this$0;
            if (list.size() == 2) {
            }
            if (!list22.isEmpty()) {
            }
            LocalDate localDateG2 = gm8.INSTANCE.g(this.$endTime);
            while (r1.hasNext()) {
            }
            if (physicalMentalStat != null) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StressDataAnalyzeVM$fetchStatData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
