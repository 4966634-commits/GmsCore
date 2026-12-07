package com.heytap.health.hrv.viewmodel;

import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.health.hrv.model.StressDetailRepository;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.StressDataAnalyzeVM$fetchStatData$1$sleepStatDeferred$1", f = "StressDataAnalyzeVM.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_MCU_AUTO_PAUSE_SPORT_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StressDataAnalyzeVM$fetchStatData$1$sleepStatDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends SleepDayStat>>, Object> {
    final /* synthetic */ long $time;
    int label;
    final /* synthetic */ StressDataAnalyzeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressDataAnalyzeVM$fetchStatData$1$sleepStatDeferred$1(StressDataAnalyzeVM stressDataAnalyzeVM, long j, Continuation<? super StressDataAnalyzeVM$fetchStatData$1$sleepStatDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = stressDataAnalyzeVM;
        this.$time = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StressDataAnalyzeVM$fetchStatData$1$sleepStatDeferred$1(this.this$0, this.$time, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends SleepDayStat>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<SleepDayStat>>) continuation);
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
        StressDetailRepository stressDetailRepository = this.this$0.mRepository;
        String str = this.this$0.ssoid;
        long j = this.$time;
        this.label = 1;
        Object objG = stressDetailRepository.g(str, j, j, this);
        return objG == coroutine_suspended ? coroutine_suspended : objG;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<SleepDayStat>> continuation) {
        return ((StressDataAnalyzeVM$fetchStatData$1$sleepStatDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
