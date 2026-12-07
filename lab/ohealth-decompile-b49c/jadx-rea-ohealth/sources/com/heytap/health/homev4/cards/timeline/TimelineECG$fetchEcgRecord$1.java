package com.heytap.health.homev4.cards.timeline;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineECG", f = "TimelineECG.kt", i = {0, 0}, l = {84}, m = "fetchEcgRecord", n = {"option", "curTime"}, s = {"L$0", "J$0"})
/* loaded from: classes10.dex */
public final class TimelineECG$fetchEcgRecord$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TimelineECG this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineECG$fetchEcgRecord$1(TimelineECG timelineECG, Continuation<? super TimelineECG$fetchEcgRecord$1> continuation) {
        super(continuation);
        this.this$0 = timelineECG;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(this);
    }
}
