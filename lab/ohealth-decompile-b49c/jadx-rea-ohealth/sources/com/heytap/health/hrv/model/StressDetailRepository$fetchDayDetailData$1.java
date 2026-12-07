package com.heytap.health.hrv.model;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.model.StressDetailRepository", f = "StressDetailRepository.kt", i = {0, 0, 0, 0, 0, 0}, l = {71}, m = "fetchDayDetailData", n = {"ssoid", "details", "dataReadOption", "groupUnitType", "startTime", "endTime"}, s = {"L$0", "L$1", "L$2", "I$0", "J$0", "J$1"})
/* loaded from: classes10.dex */
public final class StressDetailRepository$fetchDayDetailData$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StressDetailRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressDetailRepository$fetchDayDetailData$1(StressDetailRepository stressDetailRepository, Continuation<? super StressDetailRepository$fetchDayDetailData$1> continuation) {
        super(continuation);
        this.this$0 = stressDetailRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(null, 0, 0L, 0L, this);
    }
}
