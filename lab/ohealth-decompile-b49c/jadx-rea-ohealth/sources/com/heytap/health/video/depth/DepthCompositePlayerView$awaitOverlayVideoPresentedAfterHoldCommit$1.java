package com.heytap.health.video.depth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositePlayerView", f = "DepthCompositePlayerView.kt", i = {0, 1, 1, 1, 1, 1, 1, 1}, l = {1083, 1108}, m = "awaitOverlayVideoPresentedAfterHoldCommit", n = {"exos", "exos", "awaitStartMs", "baselineGen", "targetGen", "firstReady", "oesLatched", "gen"}, s = {"L$0", "L$0", "J$0", "I$0", "I$1", "I$2", "Z$0", "I$3"})
/* loaded from: classes10.dex */
public final class DepthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthCompositePlayerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1(DepthCompositePlayerView depthCompositePlayerView, Continuation<? super DepthCompositePlayerView$awaitOverlayVideoPresentedAfterHoldCommit$1> continuation) {
        super(continuation);
        this.this$0 = depthCompositePlayerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.z1(this);
    }
}
