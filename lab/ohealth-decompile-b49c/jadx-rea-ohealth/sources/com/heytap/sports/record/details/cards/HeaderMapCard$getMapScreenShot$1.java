package com.heytap.sports.record.details.cards;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.HeaderMapCard", f = "HeaderMapCard.kt", i = {0}, l = {365}, m = "getMapScreenShot$suspendImpl", n = {"$this"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class HeaderMapCard$getMapScreenShot$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HeaderMapCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderMapCard$getMapScreenShot$1(HeaderMapCard headerMapCard, Continuation<? super HeaderMapCard$getMapScreenShot$1> continuation) {
        super(continuation);
        this.this$0 = headerMapCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return HeaderMapCard.D1(this.this$0, this);
    }
}
