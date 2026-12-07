package com.heytap.sports.fatmax;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.fatmax.FatMaxRepository", f = "FatMaxRepository.kt", i = {0, 0}, l = {261}, m = "queryDaysWithFatMax", n = {"startTime", "endTime"}, s = {"J$0", "J$1"})
/* loaded from: classes7.dex */
public final class FatMaxRepository$queryDaysWithFatMax$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FatMaxRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FatMaxRepository$queryDaysWithFatMax$1(FatMaxRepository fatMaxRepository, Continuation<? super FatMaxRepository$queryDaysWithFatMax$1> continuation) {
        super(continuation);
        this.this$0 = fatMaxRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.i(0L, 0L, this);
    }
}
