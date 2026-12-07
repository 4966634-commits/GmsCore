package com.heytap.sports.home.frag.badminton;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.frag.badminton.BadmintonHomeRepo", f = "BadmintonHomeRepo.kt", i = {0, 0}, l = {32}, m = "queryTotalStatByTimeRange", n = {"startTime", "endTime"}, s = {"J$0", "J$1"})
/* loaded from: classes7.dex */
public final class BadmintonHomeRepo$queryTotalStatByTimeRange$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BadmintonHomeRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadmintonHomeRepo$queryTotalStatByTimeRange$1(BadmintonHomeRepo badmintonHomeRepo, Continuation<? super BadmintonHomeRepo$queryTotalStatByTimeRange$1> continuation) {
        super(continuation);
        this.this$0 = badmintonHomeRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(0L, 0L, this);
    }
}
