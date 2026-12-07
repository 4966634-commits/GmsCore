package com.heytap.health.homev4.cards.timeline;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineDailyActivity", f = "TimelineDailyActivity.kt", i = {0, 0, 0}, l = {564}, m = "fetchSportRecords", n = {"readOption", "curTime", "startTime"}, s = {"L$0", "J$0", "J$1"})
/* loaded from: classes10.dex */
public final class TimelineDailyActivity$fetchSportRecords$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TimelineDailyActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineDailyActivity$fetchSportRecords$1(TimelineDailyActivity timelineDailyActivity, Continuation<? super TimelineDailyActivity$fetchSportRecords$1> continuation) {
        super(continuation);
        this.this$0 = timelineDailyActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.n(this);
    }
}
