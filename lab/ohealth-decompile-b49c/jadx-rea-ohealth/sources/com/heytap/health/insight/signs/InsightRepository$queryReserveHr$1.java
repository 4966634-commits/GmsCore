package com.heytap.health.insight.signs;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.signs.InsightRepository", f = "InsightRepository.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {297, 313}, m = "queryReserveHr", n = {"ssoid", "time", "defaultAge", "ssoid", "time", "defaultAge", "userAge", "maxHr"}, s = {"L$0", "J$0", "I$0", "L$0", "J$0", "I$0", "I$1", "D$0"})
/* loaded from: classes10.dex */
public final class InsightRepository$queryReserveHr$1 extends ContinuationImpl {
    double D$0;
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InsightRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsightRepository$queryReserveHr$1(InsightRepository insightRepository, Continuation<? super InsightRepository$queryReserveHr$1> continuation) {
        super(continuation);
        this.this$0 = insightRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.H(0L, this);
    }
}
