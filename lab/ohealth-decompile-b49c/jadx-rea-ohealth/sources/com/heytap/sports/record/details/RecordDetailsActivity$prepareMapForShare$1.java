package com.heytap.sports.record.details;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.RecordDetailsActivity", f = "RecordDetailsActivity.kt", i = {3, 3}, l = {623, 626, 628, 631, 636}, m = "prepareMapForShare", n = {"it", "$i$a$-let-RecordDetailsActivity$prepareMapForShare$3"}, s = {"L$0", "I$0"})
/* loaded from: classes7.dex */
public final class RecordDetailsActivity$prepareMapForShare$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecordDetailsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDetailsActivity$prepareMapForShare$1(RecordDetailsActivity recordDetailsActivity, Continuation<? super RecordDetailsActivity$prepareMapForShare$1> continuation) {
        super(continuation);
        this.this$0 = recordDetailsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.eb(this);
    }
}
