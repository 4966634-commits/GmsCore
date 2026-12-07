package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(c = "com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor", f = "SingleThreadTaskExecutor.kt", i = {0}, l = {87}, m = "pollTask", n = {"this"}, s = {"L$0"})
/* loaded from: classes7.dex */
final class SingleThreadTaskExecutor$pollTask$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleThreadTaskExecutor$pollTask$1(b bVar, Continuation<? super SingleThreadTaskExecutor$pollTask$1> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.T(this);
    }
}
