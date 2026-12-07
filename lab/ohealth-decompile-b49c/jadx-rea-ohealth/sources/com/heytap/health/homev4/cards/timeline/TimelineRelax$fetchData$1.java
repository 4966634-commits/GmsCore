package com.heytap.health.homev4.cards.timeline;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineRelax", f = "TimelineRelax.kt", i = {0}, l = {31}, m = "fetchData", n = {"nodes"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class TimelineRelax$fetchData$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TimelineRelax this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineRelax$fetchData$1(TimelineRelax timelineRelax, Continuation<? super TimelineRelax$fetchData$1> continuation) {
        super(continuation);
        this.this$0 = timelineRelax;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
