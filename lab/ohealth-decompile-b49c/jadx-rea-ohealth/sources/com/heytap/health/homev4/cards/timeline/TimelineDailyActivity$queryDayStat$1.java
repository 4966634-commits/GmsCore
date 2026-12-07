package com.heytap.health.homev4.cards.timeline;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineDailyActivity", f = "TimelineDailyActivity.kt", i = {0, 0, 0, 0}, l = {504}, m = "queryDayStat", n = {"dataReadOption", "currentTime", TtmlNode.START, TtmlNode.END}, s = {"L$0", "J$0", "J$1", "J$2"})
/* loaded from: classes10.dex */
public final class TimelineDailyActivity$queryDayStat$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TimelineDailyActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineDailyActivity$queryDayStat$1(TimelineDailyActivity timelineDailyActivity, Continuation<? super TimelineDailyActivity$queryDayStat$1> continuation) {
        super(continuation);
        this.this$0 = timelineDailyActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.x(this);
    }
}
