package com.heytap.sports.fatmax;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.fatmax.FatMaxRepository", f = "FatMaxRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {142}, m = "queryMonthTrendPageData", n = {"anchor", "today", "month", "thisMonth", "monthStart", "monthEnd", "prevMonth", "prevStart", "currentEnd"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
/* loaded from: classes7.dex */
public final class FatMaxRepository$queryMonthTrendPageData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FatMaxRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FatMaxRepository$queryMonthTrendPageData$1(FatMaxRepository fatMaxRepository, Continuation<? super FatMaxRepository$queryMonthTrendPageData$1> continuation) {
        super(continuation);
        this.this$0 = fatMaxRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.n(null, this);
    }
}
