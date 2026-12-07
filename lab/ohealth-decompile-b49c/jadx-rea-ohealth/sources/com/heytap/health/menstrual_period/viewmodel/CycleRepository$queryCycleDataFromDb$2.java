package com.heytap.health.menstrual_period.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.CycleRepository", f = "CycleRepository.kt", i = {0, 0, 1, 1, 1, 1}, l = {282, 447}, m = "queryCycleDataFromDb", n = {"defaultCycleDays", "defaultPeriodDays", "ovulationData", "defaultCycleDays", "defaultPeriodDays", "$i$f$suspendCancellableCoroutine"}, s = {"I$0", "I$1", "L$0", "I$0", "I$1", "I$2"})
/* loaded from: classes10.dex */
public final class CycleRepository$queryCycleDataFromDb$2 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CycleRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleRepository$queryCycleDataFromDb$2(CycleRepository cycleRepository, Continuation<? super CycleRepository$queryCycleDataFromDb$2> continuation) {
        super(continuation);
        this.this$0 = cycleRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.D(0, 0, this);
    }
}
