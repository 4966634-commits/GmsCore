package com.heytap.health.cardiovascular.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.util.CardiovascularUtil", f = "CardiovascularUtil.kt", i = {0}, l = {94}, m = "isJoinProject", n = {"spValue"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class CardiovascularUtil$isJoinProject$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CardiovascularUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardiovascularUtil$isJoinProject$1(CardiovascularUtil cardiovascularUtil, Continuation<? super CardiovascularUtil$isJoinProject$1> continuation) {
        super(continuation);
        this.this$0 = cardiovascularUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(this);
    }
}
