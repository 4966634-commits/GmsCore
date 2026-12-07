package com.heytap.sports.record.details;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.RecordDetailsActivity", f = "RecordDetailsActivity.kt", i = {0}, l = {667}, m = "screenShotAndShare", n = {"hasRoute"}, s = {"Z$0"})
/* loaded from: classes7.dex */
public final class RecordDetailsActivity$screenShotAndShare$1 extends ContinuationImpl {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecordDetailsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDetailsActivity$screenShotAndShare$1(RecordDetailsActivity recordDetailsActivity, Continuation<? super RecordDetailsActivity$screenShotAndShare$1> continuation) {
        super(continuation);
        this.this$0 = recordDetailsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.gb(false, this);
    }
}
