package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.SportDataStat;
import com.oplus.aiunit.vision.StepStat;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/oplus/aiunit/vision/zdl;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailSuspendRepo$queryDayStat$2", f = "StepDetailSuspendRepo.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {69, 70, 71}, m = "invokeSuspend", n = {"$this$withContext", "statList", "stepFreq", "heartRateStat", "$this$withContext", "statList", "stepFreq", "heartRateStat", "$this$withContext", "statList", "stepFreq", "heartRateStat"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes11.dex */
public final class StepDetailSuspendRepo$queryDayStat$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<StepStat>>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ StepDetailSuspendRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailSuspendRepo$queryDayStat$2(StepDetailSuspendRepo stepDetailSuspendRepo, LocalDate localDate, LocalDate localDate2, Continuation<? super StepDetailSuspendRepo$queryDayStat$2> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailSuspendRepo;
        this.$startDate = localDate;
        this.$endDate = localDate2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StepDetailSuspendRepo$queryDayStat$2 stepDetailSuspendRepo$queryDayStat$2 = new StepDetailSuspendRepo$queryDayStat$2(this.this$0, this.$startDate, this.$endDate, continuation);
        stepDetailSuspendRepo$queryDayStat$2.L$0 = obj;
        return stepDetailSuspendRepo$queryDayStat$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0147  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        StepDetailSuspendRepo stepDetailSuspendRepo;
        LocalDate localDate;
        Deferred deferred;
        Deferred deferred2;
        LocalDate localDate2;
        List<? extends SportDataStat> list;
        StepDetailSuspendRepo stepDetailSuspendRepo2;
        LocalDate localDate3;
        LocalDate localDate4;
        Deferred deferred3;
        Object objAwait;
        List<? extends SportDataStat> list2;
        LocalDate localDate5;
        LocalDate localDate6;
        StepDetailSuspendRepo stepDetailSuspendRepo3;
        List<? extends HeartRateDataStat> list3;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new StepDetailSuspendRepo$queryDayStat$2$statList$1(this.this$0, this.$startDate, this.$endDate, null), 3, null);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new StepDetailSuspendRepo$queryDayStat$2$stepFreq$1(this.this$0, this.$startDate, this.$endDate, null), 3, null);
            Deferred deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new StepDetailSuspendRepo$queryDayStat$2$heartRateStat$1(this.this$0, this.$startDate, this.$endDate, null), 3, null);
            stepDetailSuspendRepo = this.this$0;
            localDate = this.$startDate;
            LocalDate localDate7 = this.$endDate;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
            this.L$2 = deferredAsync$default;
            this.L$3 = deferredAsync$default3;
            this.L$4 = stepDetailSuspendRepo;
            this.L$5 = localDate;
            this.L$6 = localDate7;
            this.label = 1;
            Object objAwait2 = deferredAsync$default2.await(this);
            if (objAwait2 != coroutine_suspended) {
                deferred = deferredAsync$default2;
                obj = objAwait2;
                deferred2 = deferredAsync$default3;
                localDate2 = localDate7;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List<? extends HeartRateDataStat> list4 = (List) this.L$8;
                List<? extends SportDataStat> list5 = (List) this.L$7;
                localDate5 = (LocalDate) this.L$6;
                LocalDate localDate8 = (LocalDate) this.L$5;
                StepDetailSuspendRepo stepDetailSuspendRepo4 = (StepDetailSuspendRepo) this.L$4;
                ResultKt.throwOnFailure(obj);
                list3 = list4;
                stepDetailSuspendRepo3 = stepDetailSuspendRepo4;
                list2 = list5;
                localDate6 = localDate8;
                return stepDetailSuspendRepo3.f(localDate6, localDate5, list2, list3, (List) obj);
            }
            list = (List) this.L$7;
            localDate4 = (LocalDate) this.L$6;
            localDate3 = (LocalDate) this.L$5;
            stepDetailSuspendRepo2 = (StepDetailSuspendRepo) this.L$4;
            deferred2 = (Deferred) this.L$3;
            deferred3 = (Deferred) this.L$2;
            deferred = (Deferred) this.L$1;
            ResultKt.throwOnFailure(obj);
            List<? extends HeartRateDataStat> list6 = (List) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred3);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$4 = stepDetailSuspendRepo2;
            this.L$5 = localDate3;
            this.L$6 = localDate4;
            this.L$7 = list;
            this.L$8 = list6;
            this.label = 3;
            objAwait = deferred3.await(this);
            if (objAwait != coroutine_suspended) {
                LocalDate localDate9 = localDate4;
                list2 = list;
                localDate5 = localDate9;
                localDate6 = localDate3;
                stepDetailSuspendRepo3 = stepDetailSuspendRepo2;
                list3 = list6;
                obj = objAwait;
                return stepDetailSuspendRepo3.f(localDate6, localDate5, list2, list3, (List) obj);
            }
            return coroutine_suspended;
        }
        localDate2 = (LocalDate) this.L$6;
        localDate = (LocalDate) this.L$5;
        stepDetailSuspendRepo = (StepDetailSuspendRepo) this.L$4;
        Deferred deferred4 = (Deferred) this.L$3;
        Deferred deferred5 = (Deferred) this.L$2;
        deferred = (Deferred) this.L$1;
        ResultKt.throwOnFailure(obj);
        deferredAsync$default = deferred5;
        deferred2 = deferred4;
        List<? extends SportDataStat> list7 = (List) obj;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$2 = deferredAsync$default;
        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred2);
        this.L$4 = stepDetailSuspendRepo;
        this.L$5 = localDate;
        this.L$6 = localDate2;
        this.L$7 = list7;
        this.label = 2;
        Object objAwait3 = deferred2.await(this);
        if (objAwait3 != coroutine_suspended) {
            LocalDate localDate10 = localDate2;
            list = list7;
            obj = objAwait3;
            stepDetailSuspendRepo2 = stepDetailSuspendRepo;
            localDate3 = localDate;
            localDate4 = localDate10;
            deferred3 = deferredAsync$default;
            List<? extends HeartRateDataStat> list62 = (List) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred3);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$4 = stepDetailSuspendRepo2;
            this.L$5 = localDate3;
            this.L$6 = localDate4;
            this.L$7 = list;
            this.L$8 = list62;
            this.label = 3;
            objAwait = deferred3.await(this);
            if (objAwait != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<StepStat>> continuation) {
        return ((StepDetailSuspendRepo$queryDayStat$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
