package com.heytap.health.video.depth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.DepthCompositeTopOverlayExportCompositor", f = "DepthCompositeTopOverlayExportCompositor.kt", i = {0, 1, 1}, l = {35, 39}, m = "prepareExportSession", n = {"wasMainPlaying", "snapshot", "wasMainPlaying"}, s = {"Z$0", "L$0", "Z$0"})
/* loaded from: classes10.dex */
public final class DepthCompositeTopOverlayExportCompositor$prepareExportSession$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthCompositeTopOverlayExportCompositor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthCompositeTopOverlayExportCompositor$prepareExportSession$1(DepthCompositeTopOverlayExportCompositor depthCompositeTopOverlayExportCompositor, Continuation<? super DepthCompositeTopOverlayExportCompositor$prepareExportSession$1> continuation) {
        super(continuation);
        this.this$0 = depthCompositeTopOverlayExportCompositor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(false, this);
    }
}
