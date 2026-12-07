package com.heytap.health.video.internal.editor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DefaultVideoEditor", f = "DefaultVideoEditor.kt", i = {0}, l = {314}, m = "awaitRingPreviewReady", n = {"timeoutMs"}, s = {"J$0"})
/* loaded from: classes10.dex */
public final class DefaultVideoEditor$awaitRingPreviewReady$1 extends ContinuationImpl {
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultVideoEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultVideoEditor$awaitRingPreviewReady$1(DefaultVideoEditor defaultVideoEditor, Continuation<? super DefaultVideoEditor$awaitRingPreviewReady$1> continuation) {
        super(continuation);
        this.this$0 = defaultVideoEditor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.D(0L, this);
    }
}
