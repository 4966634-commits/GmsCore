package com.heytap.health.hrv.viewmodel;

import androidx.core.app.NotificationCompat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.oplus.aiunit.vision.MenstrualCycleData;
import com.oplus.aiunit.vision.PhaseDaysResult;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.StressStatAnalyzeVM$analyzeMenstrualCycle$1", f = "StressStatAnalyzeVM.kt", i = {0, 0, 1, 1, 1}, l = {280, 281}, m = "invokeSuspend", n = {"$this$launch", NotificationCompat.CATEGORY_SERVICE, "$this$launch", NotificationCompat.CATEGORY_SERVICE, "userInfo"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
@SourceDebugExtension({"SMAP\nStressStatAnalyzeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressStatAnalyzeVM.kt\ncom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM$analyzeMenstrualCycle$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,353:1\n1869#2:354\n1869#2,2:355\n1869#2,2:357\n1869#2,2:359\n1869#2,2:361\n1870#2:363\n*S KotlinDebug\n*F\n+ 1 StressStatAnalyzeVM.kt\ncom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM$analyzeMenstrualCycle$1\n*L\n310#1:354\n314#1:355,2\n319#1:357,2\n324#1:359,2\n329#1:361,2\n310#1:363\n*E\n"})
/* loaded from: classes10.dex */
public final class StressStatAnalyzeVM$analyzeMenstrualCycle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<PhysicalMentalStat> $dayStatList;
    final /* synthetic */ int $endDate;
    final /* synthetic */ long $endTime;
    final /* synthetic */ int $startDate;
    final /* synthetic */ long $startTime;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StressStatAnalyzeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressStatAnalyzeVM$analyzeMenstrualCycle$1(StressStatAnalyzeVM stressStatAnalyzeVM, long j, long j2, List<PhysicalMentalStat> list, int i, int i2, Continuation<? super StressStatAnalyzeVM$analyzeMenstrualCycle$1> continuation) {
        super(2, continuation);
        this.this$0 = stressStatAnalyzeVM;
        this.$startTime = j;
        this.$endTime = j2;
        this.$dayStatList = list;
        this.$startDate = i;
        this.$endDate = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StressStatAnalyzeVM$analyzeMenstrualCycle$1 stressStatAnalyzeVM$analyzeMenstrualCycle$1 = new StressStatAnalyzeVM$analyzeMenstrualCycle$1(this.this$0, this.$startTime, this.$endTime, this.$dayStatList, this.$startDate, this.$endDate, continuation);
        stressStatAnalyzeVM$analyzeMenstrualCycle$1.L$0 = obj;
        return stressStatAnalyzeVM$analyzeMenstrualCycle$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0168  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objAwait;
        MenstrualService menstrualService;
        Object objAwait2;
        UserInfo userInfo;
        boolean zEquals$default;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MenstrualService menstrualService2 = (MenstrualService) u1.c().g(MenstrualService.class);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new StressStatAnalyzeVM$analyzeMenstrualCycle$1$userInfo$1(this.this$0, null), 3, null);
            this.L$0 = coroutineScope;
            this.L$1 = menstrualService2;
            this.label = 1;
            objAwait = deferredAsync$default.await(this);
            if (objAwait != coroutine_suspended) {
                menstrualService = menstrualService2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            userInfo = (UserInfo) this.L$2;
            ResultKt.throwOnFailure(obj);
            objAwait2 = obj;
            PhaseDaysResult phaseDaysResult = (PhaseDaysResult) objAwait2;
            zEquals$default = StringsKt.equals$default(userInfo == null ? userInfo.getSex() : null, "M", false, 2, null);
            StressStatAnalyzeVM stressStatAnalyzeVM = this.this$0;
            List<PhysicalMentalStat> list = this.$dayStatList;
            int i2 = this.$startDate;
            int i3 = this.$endDate;
            f2b.c("StressStatAnalyzeVM", "isMan:" + zEquals$default);
            f2b.c("StressStatAnalyzeVM", "periodDays:" + CollectionsKt.joinToString$default(phaseDaysResult.d(), null, null, null, 0, null, null, 63, null));
            f2b.c("StressStatAnalyzeVM", "follicularDays:" + CollectionsKt.joinToString$default(phaseDaysResult.a(), null, null, null, 0, null, null, 63, null));
            f2b.c("StressStatAnalyzeVM", "ovulationDays:" + CollectionsKt.joinToString$default(phaseDaysResult.c(), null, null, null, 0, null, null, 63, null));
            f2b.c("StressStatAnalyzeVM", "lutealDays:" + CollectionsKt.joinToString$default(phaseDaysResult.b(), null, null, null, 0, null, null, 63, null));
            if (!zEquals$default) {
                f2b.o("StressStatAnalyzeVM", "use is man");
                stressStatAnalyzeVM.D().postValue(new MenstrualCycleData(false, 0, 0, 0, 0));
                return Unit.INSTANCE;
            }
            if (phaseDaysResult.d().isEmpty() && phaseDaysResult.a().isEmpty() && phaseDaysResult.c().isEmpty() && phaseDaysResult.b().isEmpty()) {
                f2b.o("StressStatAnalyzeVM", "analyzeMenstrualCycle all data is null");
                stressStatAnalyzeVM.D().postValue(new MenstrualCycleData(false, 0, 0, 0, 0));
                return Unit.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (PhysicalMentalStat physicalMentalStat : list) {
                int date = physicalMentalStat.getDate();
                if (i2 <= date && date <= i3) {
                    Iterator<T> it = phaseDaysResult.d().iterator();
                    while (it.hasNext()) {
                        if (((Number) it.next()).intValue() == physicalMentalStat.getDate()) {
                            arrayList.add(physicalMentalStat);
                        }
                    }
                    Iterator<T> it2 = phaseDaysResult.a().iterator();
                    while (it2.hasNext()) {
                        if (((Number) it2.next()).intValue() == physicalMentalStat.getDate()) {
                            arrayList2.add(physicalMentalStat);
                        }
                    }
                    Iterator<T> it3 = phaseDaysResult.c().iterator();
                    while (it3.hasNext()) {
                        if (((Number) it3.next()).intValue() == physicalMentalStat.getDate()) {
                            arrayList3.add(physicalMentalStat);
                        }
                    }
                    Iterator<T> it4 = phaseDaysResult.b().iterator();
                    while (it4.hasNext()) {
                        if (((Number) it4.next()).intValue() == physicalMentalStat.getDate()) {
                            arrayList4.add(physicalMentalStat);
                        }
                    }
                }
            }
            MenstrualCycleData menstrualCycleData = new MenstrualCycleData(true, stressStatAnalyzeVM.x(arrayList), stressStatAnalyzeVM.x(arrayList2), stressStatAnalyzeVM.x(arrayList3), stressStatAnalyzeVM.x(arrayList4));
            f2b.o("StressStatAnalyzeVM", "analyzeMenstrualCycle menstrualCycleData:" + menstrualCycleData);
            stressStatAnalyzeVM.D().postValue(menstrualCycleData);
            return Unit.INSTANCE;
        }
        MenstrualService menstrualService3 = (MenstrualService) this.L$1;
        ResultKt.throwOnFailure(obj);
        menstrualService = menstrualService3;
        objAwait = obj;
        UserInfo userInfo2 = (UserInfo) objAwait;
        Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new StressStatAnalyzeVM$analyzeMenstrualCycle$1$phaseDaysResult$1(menstrualService, this.$startTime, this.$endTime, null), 3, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(menstrualService);
        this.L$2 = userInfo2;
        this.label = 2;
        objAwait2 = deferredAsync$default2.await(this);
        if (objAwait2 != coroutine_suspended) {
            userInfo = userInfo2;
            PhaseDaysResult phaseDaysResult2 = (PhaseDaysResult) objAwait2;
            zEquals$default = StringsKt.equals$default(userInfo == null ? userInfo.getSex() : null, "M", false, 2, null);
            StressStatAnalyzeVM stressStatAnalyzeVM2 = this.this$0;
            List<PhysicalMentalStat> list2 = this.$dayStatList;
            int i22 = this.$startDate;
            int i32 = this.$endDate;
            f2b.c("StressStatAnalyzeVM", "isMan:" + zEquals$default);
            f2b.c("StressStatAnalyzeVM", "periodDays:" + CollectionsKt.joinToString$default(phaseDaysResult2.d(), null, null, null, 0, null, null, 63, null));
            f2b.c("StressStatAnalyzeVM", "follicularDays:" + CollectionsKt.joinToString$default(phaseDaysResult2.a(), null, null, null, 0, null, null, 63, null));
            f2b.c("StressStatAnalyzeVM", "ovulationDays:" + CollectionsKt.joinToString$default(phaseDaysResult2.c(), null, null, null, 0, null, null, 63, null));
            f2b.c("StressStatAnalyzeVM", "lutealDays:" + CollectionsKt.joinToString$default(phaseDaysResult2.b(), null, null, null, 0, null, null, 63, null));
            if (!zEquals$default) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StressStatAnalyzeVM$analyzeMenstrualCycle$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
