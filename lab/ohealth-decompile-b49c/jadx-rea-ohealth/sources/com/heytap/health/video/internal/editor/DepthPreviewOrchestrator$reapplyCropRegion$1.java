package com.heytap.health.video.internal.editor;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DepthPreviewOrchestrator", f = "DepthPreviewOrchestrator.kt", i = {0, 0}, l = {341}, m = "reapplyCropRegion", n = {TypedValues.AttributesType.S_TARGET, "isVideoSlot"}, s = {"L$0", "Z$0"})
/* loaded from: classes10.dex */
public final class DepthPreviewOrchestrator$reapplyCropRegion$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthPreviewOrchestrator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPreviewOrchestrator$reapplyCropRegion$1(DepthPreviewOrchestrator depthPreviewOrchestrator, Continuation<? super DepthPreviewOrchestrator$reapplyCropRegion$1> continuation) {
        super(continuation);
        this.this$0 = depthPreviewOrchestrator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.r(false, null, this);
    }
}
