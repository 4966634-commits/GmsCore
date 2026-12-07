package com.heytap.health.devicelog.feedback;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicelog.feedback.RTOSFeedback", f = "FeedbackStrategy.kt", i = {0, 0}, l = {74}, m = "doSync$suspendImpl", n = {"$this", "fbOption"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class RTOSFeedback$doSync$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RTOSFeedback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RTOSFeedback$doSync$1(RTOSFeedback rTOSFeedback, Continuation<? super RTOSFeedback$doSync$1> continuation) {
        super(continuation);
        this.this$0 = rTOSFeedback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return RTOSFeedback.y(this.this$0, null, this);
    }
}
