package com.heytap.health.devicelog.feedback;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicelog.feedback.TayCanFeedback", f = "FeedbackStrategy.kt", i = {0}, l = {TsExtractor.TS_STREAM_TYPE_DTS_HD}, m = "doSubmit", n = {"feedbackOption"}, s = {"L$0"})
/* loaded from: classes10.dex */
final class TayCanFeedback$doSubmit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ c this$0;

    public TayCanFeedback$doSubmit$1(c cVar, Continuation<? super TayCanFeedback$doSubmit$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
