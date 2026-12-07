package com.heytap.health.menstrual_period.viewmodel;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.CycleRepository", f = "CycleRepository.kt", i = {0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE}, m = "deletePeriodWithCoroutine", n = {"deviceId", "periodStartTime"}, s = {"L$0", "J$0"})
/* loaded from: classes10.dex */
public final class CycleRepository$deletePeriodWithCoroutine$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CycleRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleRepository$deletePeriodWithCoroutine$1(CycleRepository cycleRepository, Continuation<? super CycleRepository$deletePeriodWithCoroutine$1> continuation) {
        super(continuation);
        this.this$0 = cycleRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.u(0L, null, this);
    }
}
