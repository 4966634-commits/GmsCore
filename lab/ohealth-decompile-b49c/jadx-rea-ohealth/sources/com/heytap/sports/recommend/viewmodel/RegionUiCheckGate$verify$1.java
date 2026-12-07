package com.heytap.sports.recommend.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.viewmodel.RegionUiCheckGate", f = "RecommendDataVM.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {512, 494}, m = "verify", n = {"requestScope", "currentScope", "checkRegion", "applyState", "$this$withLock_u24default$iv", "$i$f$withLock", "requestScope", "currentScope", "checkRegion", "applyState", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-RegionUiCheckGate$verify$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
/* loaded from: classes7.dex */
public final class RegionUiCheckGate$verify$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RegionUiCheckGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegionUiCheckGate$verify$1(RegionUiCheckGate regionUiCheckGate, Continuation<? super RegionUiCheckGate$verify$1> continuation) {
        super(continuation);
        this.this$0 = regionUiCheckGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, null, null, null, this);
    }
}
