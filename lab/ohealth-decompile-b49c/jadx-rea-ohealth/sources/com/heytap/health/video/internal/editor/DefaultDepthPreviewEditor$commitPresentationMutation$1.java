package com.heytap.health.video.internal.editor;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DefaultDepthPreviewEditor", f = "DefaultDepthPreviewEditor.kt", i = {}, l = {272}, m = "commitPresentationMutation-IoAF18A", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DefaultDepthPreviewEditor$commitPresentationMutation$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultDepthPreviewEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDepthPreviewEditor$commitPresentationMutation$1(DefaultDepthPreviewEditor defaultDepthPreviewEditor, Continuation<? super DefaultDepthPreviewEditor$commitPresentationMutation$1> continuation) {
        super(continuation);
        this.this$0 = defaultDepthPreviewEditor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objO = this.this$0.o(this);
        return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : Result.m4888boximpl(objO);
    }
}
