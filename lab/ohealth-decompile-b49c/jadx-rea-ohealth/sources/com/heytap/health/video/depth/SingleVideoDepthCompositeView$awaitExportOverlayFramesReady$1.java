package com.heytap.health.video.depth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.SingleVideoDepthCompositeView", f = "SingleVideoDepthCompositeView.kt", i = {0}, l = {641}, m = "awaitExportOverlayFramesReady", n = {"timeoutMs"}, s = {"J$0"})
/* loaded from: classes10.dex */
public final class SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$1 extends ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SingleVideoDepthCompositeView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$1(SingleVideoDepthCompositeView singleVideoDepthCompositeView, Continuation<? super SingleVideoDepthCompositeView$awaitExportOverlayFramesReady$1> continuation) {
        super(continuation);
        this.this$0 = singleVideoDepthCompositeView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.v1(0L, this);
    }
}
