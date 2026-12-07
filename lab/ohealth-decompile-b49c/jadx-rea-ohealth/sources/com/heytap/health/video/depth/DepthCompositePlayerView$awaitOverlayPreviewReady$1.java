package com.heytap.health.video.depth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositePlayerView", f = "DepthCompositePlayerView.kt", i = {0, 1, 1, 1, 2, 2, 2}, l = {1196, 1201, 1209}, m = "awaitOverlayPreviewReady", n = {"timeoutMs", "deferred", "timeoutMs", "readyNow", "deferred", "timeoutMs", "readyNow"}, s = {"J$0", "L$0", "J$0", "Z$0", "L$0", "J$0", "Z$0"})
/* loaded from: classes10.dex */
public final class DepthCompositePlayerView$awaitOverlayPreviewReady$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthCompositePlayerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositePlayerView$awaitOverlayPreviewReady$1(DepthCompositePlayerView depthCompositePlayerView, Continuation<? super DepthCompositePlayerView$awaitOverlayPreviewReady$1> continuation) {
        super(continuation);
        this.this$0 = depthCompositePlayerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.y1(0L, this);
    }
}
