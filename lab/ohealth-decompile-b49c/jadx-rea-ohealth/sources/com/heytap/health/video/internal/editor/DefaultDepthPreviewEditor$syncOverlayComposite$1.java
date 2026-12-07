package com.heytap.health.video.internal.editor;

import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DefaultDepthPreviewEditor", f = "DefaultDepthPreviewEditor.kt", i = {}, l = {Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER, 253}, m = "syncOverlayComposite", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DefaultDepthPreviewEditor$syncOverlayComposite$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultDepthPreviewEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDepthPreviewEditor$syncOverlayComposite$1(DefaultDepthPreviewEditor defaultDepthPreviewEditor, Continuation<? super DefaultDepthPreviewEditor$syncOverlayComposite$1> continuation) {
        super(continuation);
        this.this$0 = defaultDepthPreviewEditor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.K(this);
    }
}
