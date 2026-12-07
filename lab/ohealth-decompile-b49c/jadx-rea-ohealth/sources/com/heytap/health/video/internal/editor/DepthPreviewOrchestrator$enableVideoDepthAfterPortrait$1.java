package com.heytap.health.video.internal.editor;

import com.oplus.aiunit.vision.y6a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DepthPreviewOrchestrator", f = "DepthPreviewOrchestrator.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4}, l = {319, 329, y6a.PRIORITY_HIGH_30, 331, 332}, m = "enableVideoDepthAfterPortrait", n = {"portraitUri", "savedWindow", "reapplyWindow", "original", "outlineEnabled", "portraitUri", "savedWindow", "reapplyWindow", "original", "result", "outlineEnabled", "portraitUri", "savedWindow", "reapplyWindow", "original", "result", "outlineEnabled", "portraitUri", "savedWindow", "reapplyWindow", "original", "result", "outlineEnabled", "portraitUri", "savedWindow", "reapplyWindow", "original", "result", "outlineEnabled"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0"})
/* loaded from: classes10.dex */
public final class DepthPreviewOrchestrator$enableVideoDepthAfterPortrait$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthPreviewOrchestrator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPreviewOrchestrator$enableVideoDepthAfterPortrait$1(DepthPreviewOrchestrator depthPreviewOrchestrator, Continuation<? super DepthPreviewOrchestrator$enableVideoDepthAfterPortrait$1> continuation) {
        super(continuation);
        this.this$0 = depthPreviewOrchestrator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.o(null, null, null, this);
    }
}
