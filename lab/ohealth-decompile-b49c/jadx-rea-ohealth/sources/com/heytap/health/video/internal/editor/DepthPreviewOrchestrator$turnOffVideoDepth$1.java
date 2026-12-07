package com.heytap.health.video.internal.editor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DepthPreviewOrchestrator", f = "DepthPreviewOrchestrator.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {284, 301, 302, 303}, m = "turnOffVideoDepth", n = {"originalUri", "savedWindow", "foregroundSlotMask", "backgroundSlotMask", "reapplyWindow", "recomposeAfter", "outlineFusedUri", "fusedUri", "keepOutline", "perfStartMs", "outlineOn", "originalUri", "savedWindow", "foregroundSlotMask", "backgroundSlotMask", "reapplyWindow", "recomposeAfter", "outlineFusedUri", "fusedUri", "result", "keepOutline", "perfStartMs", "outlineOn", "originalUri", "savedWindow", "foregroundSlotMask", "backgroundSlotMask", "reapplyWindow", "recomposeAfter", "outlineFusedUri", "fusedUri", "result", "keepOutline", "perfStartMs", "outlineOn", "originalUri", "savedWindow", "foregroundSlotMask", "backgroundSlotMask", "reapplyWindow", "recomposeAfter", "outlineFusedUri", "fusedUri", "result", "keepOutline", "perfStartMs", "outlineOn"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "J$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "J$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "J$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "J$0", "Z$1"})
/* loaded from: classes10.dex */
public final class DepthPreviewOrchestrator$turnOffVideoDepth$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthPreviewOrchestrator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPreviewOrchestrator$turnOffVideoDepth$1(DepthPreviewOrchestrator depthPreviewOrchestrator, Continuation<? super DepthPreviewOrchestrator$turnOffVideoDepth$1> continuation) {
        super(continuation);
        this.this$0 = depthPreviewOrchestrator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.x(null, null, null, null, null, null, false, null, this);
    }
}
