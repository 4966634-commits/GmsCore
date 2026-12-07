package com.heytap.health.insight.signs;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.signs.InsightRepository", f = "InsightRepository.kt", i = {0, 0, 0, 0}, l = {361}, m = "queryRestHr", n = {"ssoid", "dataReadOption", "time", "defaultQuietHr"}, s = {"L$0", "L$1", "J$0", "I$0"})
/* loaded from: classes10.dex */
public final class InsightRepository$queryRestHr$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InsightRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsightRepository$queryRestHr$1(InsightRepository insightRepository, Continuation<? super InsightRepository$queryRestHr$1> continuation) {
        super(continuation);
        this.this$0 = insightRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.I(null, 0L, this);
    }
}
