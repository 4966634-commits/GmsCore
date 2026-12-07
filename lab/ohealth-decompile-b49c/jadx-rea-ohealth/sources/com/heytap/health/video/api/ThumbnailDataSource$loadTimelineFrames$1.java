package com.heytap.health.video.api;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.api.ThumbnailDataSource", f = "ThumbnailDataSource.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {46}, m = "loadTimelineFrames$suspendImpl", n = {"$this", "uri", "timesUs", "onFrame", "bitmap", "targetWidth", "targetHeight", "precise", CmcdData.OBJECT_TYPE_INIT_SEGMENT}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "Z$0", "I$2"})
/* loaded from: classes10.dex */
public final class ThumbnailDataSource$loadTimelineFrames$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ThumbnailDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbnailDataSource$loadTimelineFrames$1(ThumbnailDataSource thumbnailDataSource, Continuation<? super ThumbnailDataSource$loadTimelineFrames$1> continuation) {
        super(continuation);
        this.this$0 = thumbnailDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ThumbnailDataSource.d(this.this$0, null, null, 0, 0, false, null, this);
    }
}
