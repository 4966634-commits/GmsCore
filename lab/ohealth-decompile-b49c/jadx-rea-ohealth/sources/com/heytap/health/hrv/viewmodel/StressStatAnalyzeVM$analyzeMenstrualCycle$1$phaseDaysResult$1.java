package com.heytap.health.hrv.viewmodel;

import com.heytap.health.menstrual.inter.MenstrualService;
import com.oplus.aiunit.vision.PhaseDaysResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/see;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/see;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.StressStatAnalyzeVM$analyzeMenstrualCycle$1$phaseDaysResult$1", f = "StressStatAnalyzeVM.kt", i = {}, l = {281}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StressStatAnalyzeVM$analyzeMenstrualCycle$1$phaseDaysResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PhaseDaysResult>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ MenstrualService $service;
    final /* synthetic */ long $startTime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressStatAnalyzeVM$analyzeMenstrualCycle$1$phaseDaysResult$1(MenstrualService menstrualService, long j, long j2, Continuation<? super StressStatAnalyzeVM$analyzeMenstrualCycle$1$phaseDaysResult$1> continuation) {
        super(2, continuation);
        this.$service = menstrualService;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StressStatAnalyzeVM$analyzeMenstrualCycle$1$phaseDaysResult$1(this.$service, this.$startTime, this.$endTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        MenstrualService menstrualService = this.$service;
        long j = this.$startTime;
        long j2 = this.$endTime;
        this.label = 1;
        Object objG0 = menstrualService.G0(j, j2, this);
        return objG0 == coroutine_suspended ? coroutine_suspended : objG0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PhaseDaysResult> continuation) {
        return ((StressStatAnalyzeVM$analyzeMenstrualCycle$1$phaseDaysResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
