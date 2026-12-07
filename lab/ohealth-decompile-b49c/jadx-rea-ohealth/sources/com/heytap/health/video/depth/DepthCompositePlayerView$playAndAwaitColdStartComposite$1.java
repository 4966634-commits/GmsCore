package com.heytap.health.video.depth;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositePlayerView", f = "DepthCompositePlayerView.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED, 1045, 1049}, m = "playAndAwaitColdStartComposite", n = {"exos", "alreadyFirst", "alreadyOes", "awaitStartMs", "ready", "exos", "alreadyFirst", "alreadyOes", "awaitStartMs", "exos", "alreadyFirst", "alreadyOes"}, s = {"L$0", "I$0", "Z$0", "J$0", "I$1", "L$0", "I$0", "Z$0", "J$0", "L$0", "I$0", "Z$0"})
/* loaded from: classes10.dex */
public final class DepthCompositePlayerView$playAndAwaitColdStartComposite$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthCompositePlayerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositePlayerView$playAndAwaitColdStartComposite$1(DepthCompositePlayerView depthCompositePlayerView, Continuation<? super DepthCompositePlayerView$playAndAwaitColdStartComposite$1> continuation) {
        super(continuation);
        this.this$0 = depthCompositePlayerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.N2(this);
    }
}
