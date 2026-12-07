package com.heytap.health.devicelog.all;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicelog.all.LogsViewModel", f = "LogsViewModel.kt", i = {0, 1, 1, 1}, l = {25, 31}, m = "loadData", n = {"stateHandle", "stateHandle", "fileNameList", "single"}, s = {"L$0", "L$0", "L$1", "Z$0"})
/* loaded from: classes10.dex */
public final class LogsViewModel$loadData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LogsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogsViewModel$loadData$1(LogsViewModel logsViewModel, Continuation<? super LogsViewModel$loadData$1> continuation) {
        super(continuation);
        this.this$0 = logsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.I(null, this);
    }
}
