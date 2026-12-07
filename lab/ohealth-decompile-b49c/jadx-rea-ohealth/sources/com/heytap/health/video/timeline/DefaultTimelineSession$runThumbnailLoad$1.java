package com.heytap.health.video.timeline;

import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.timeline.DefaultTimelineSession", f = "DefaultTimelineSession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {293}, m = "runThumbnailLoad", n = {"squareSpec", "existingFrames", "frames", "timesUs", "requestId", "durationMs", "startIndex", DataCollection.COUNT, "remaining", "loadT0", "thumbSidePx"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "I$1", "I$2", "I$3", "J$1", "I$4"})
/* loaded from: classes10.dex */
public final class DefaultTimelineSession$runThumbnailLoad$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultTimelineSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTimelineSession$runThumbnailLoad$1(DefaultTimelineSession defaultTimelineSession, Continuation<? super DefaultTimelineSession$runThumbnailLoad$1> continuation) {
        super(continuation);
        this.this$0 = defaultTimelineSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.x(0, null, 0L, 0, null, this);
    }
}
