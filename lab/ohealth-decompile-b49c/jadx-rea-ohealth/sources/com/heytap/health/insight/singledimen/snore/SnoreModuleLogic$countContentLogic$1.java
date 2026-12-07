package com.heytap.health.insight.singledimen.snore;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.singledimen.snore.SnoreModuleLogic", f = "SnoreModuleLogic.kt", i = {0, 0, 0}, l = {56}, m = "countContentLogic", n = {"weekDateRange", "context", "queryStartTime"}, s = {"L$0", "L$1", "J$0"})
/* loaded from: classes10.dex */
public final class SnoreModuleLogic$countContentLogic$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnoreModuleLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoreModuleLogic$countContentLogic$1(SnoreModuleLogic snoreModuleLogic, Continuation<? super SnoreModuleLogic$countContentLogic$1> continuation) {
        super(continuation);
        this.this$0 = snoreModuleLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(this);
    }
}
