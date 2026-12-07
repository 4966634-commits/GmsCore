package com.heytap.health.devicepair.manager;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.PairManager", f = "PairManager.kt", i = {0, 0, 1, 1, 1}, l = {93, 98}, m = "executeTask", n = {"resultData", "pairTask", "resultData", "pairTask", "executeResult"}, s = {"L$0", "L$2", "L$0", "L$2", "L$3"})
/* loaded from: classes10.dex */
public final class PairManager$executeTask$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PairManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PairManager$executeTask$1(PairManager pairManager, Continuation<? super PairManager$executeTask$1> continuation) {
        super(continuation);
        this.this$0 = pairManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h(this);
    }
}
