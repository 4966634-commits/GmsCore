package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import com.oplus.aiunit.vision.StepStat;
import java.time.LocalDate;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/oplus/aiunit/vision/zdl;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailSuspendRepo$queryWeekStat$2", f = "StepDetailSuspendRepo.kt", i = {0, 0}, l = {57}, m = "invokeSuspend", n = {"$this$withContext", "statList"}, s = {"L$0", "L$1"})
/* loaded from: classes11.dex */
public final class StepDetailSuspendRepo$queryWeekStat$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<StepStat>>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ StepDetailSuspendRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailSuspendRepo$queryWeekStat$2(StepDetailSuspendRepo stepDetailSuspendRepo, LocalDate localDate, LocalDate localDate2, Continuation<? super StepDetailSuspendRepo$queryWeekStat$2> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailSuspendRepo;
        this.$startDate = localDate;
        this.$endDate = localDate2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StepDetailSuspendRepo$queryWeekStat$2 stepDetailSuspendRepo$queryWeekStat$2 = new StepDetailSuspendRepo$queryWeekStat$2(this.this$0, this.$startDate, this.$endDate, continuation);
        stepDetailSuspendRepo$queryWeekStat$2.L$0 = obj;
        return stepDetailSuspendRepo$queryWeekStat$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StepDetailSuspendRepo stepDetailSuspendRepo;
        LocalDate localDate;
        LocalDate localDate2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new StepDetailSuspendRepo$queryWeekStat$2$statList$1(this.this$0, this.$startDate, this.$endDate, null), 3, null);
            StepDetailSuspendRepo stepDetailSuspendRepo2 = this.this$0;
            LocalDate localDate3 = this.$startDate;
            LocalDate localDate4 = this.$endDate;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$2 = stepDetailSuspendRepo2;
            this.L$3 = localDate3;
            this.L$4 = localDate4;
            this.label = 1;
            obj = deferredAsync$default.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            stepDetailSuspendRepo = stepDetailSuspendRepo2;
            localDate = localDate3;
            localDate2 = localDate4;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LocalDate localDate5 = (LocalDate) this.L$4;
            localDate = (LocalDate) this.L$3;
            StepDetailSuspendRepo stepDetailSuspendRepo3 = (StepDetailSuspendRepo) this.L$2;
            ResultKt.throwOnFailure(obj);
            localDate2 = localDate5;
            stepDetailSuspendRepo = stepDetailSuspendRepo3;
        }
        return stepDetailSuspendRepo.f(localDate, localDate2, (List) obj, CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<StepStat>> continuation) {
        return ((StepDetailSuspendRepo$queryWeekStat$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
