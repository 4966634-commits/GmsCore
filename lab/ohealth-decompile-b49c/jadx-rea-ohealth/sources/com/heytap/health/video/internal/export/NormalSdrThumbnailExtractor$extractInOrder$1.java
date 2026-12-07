package com.heytap.health.video.internal.export;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.NormalSdrThumbnailExtractor", f = "NormalSdrThumbnailExtractor.kt", i = {0, 0, 0, 0, 0, 0}, l = {105}, m = "extractInOrder", n = {"timesUs", "onFrame", "runHandle", "startUs", "endUs", "frameIntervalUs"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1", "J$2"})
/* loaded from: classes10.dex */
public final class NormalSdrThumbnailExtractor$extractInOrder$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NormalSdrThumbnailExtractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalSdrThumbnailExtractor$extractInOrder$1(NormalSdrThumbnailExtractor normalSdrThumbnailExtractor, Continuation<? super NormalSdrThumbnailExtractor$extractInOrder$1> continuation) {
        super(continuation);
        this.this$0 = normalSdrThumbnailExtractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.T(null, null, this);
    }
}
