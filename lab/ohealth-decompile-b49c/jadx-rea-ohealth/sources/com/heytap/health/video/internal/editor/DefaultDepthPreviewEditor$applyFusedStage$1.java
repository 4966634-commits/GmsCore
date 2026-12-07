package com.heytap.health.video.internal.editor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DefaultDepthPreviewEditor", f = "DefaultDepthPreviewEditor.kt", i = {0}, l = {103}, m = "applyFusedStage", n = {"spec"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class DefaultDepthPreviewEditor$applyFusedStage$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultDepthPreviewEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDepthPreviewEditor$applyFusedStage$1(DefaultDepthPreviewEditor defaultDepthPreviewEditor, Continuation<? super DefaultDepthPreviewEditor$applyFusedStage$1> continuation) {
        super(continuation);
        this.this$0 = defaultDepthPreviewEditor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(null, this);
    }
}
