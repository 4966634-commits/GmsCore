package com.heytap.health.video.internal.editor;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DefaultDepthPreviewEditor", f = "DefaultDepthPreviewEditor.kt", i = {0, 0, 0, 0, 0, 0}, l = {91}, m = "prepareEmptyStage", n = {"transparentBg", "transparentFg", "contentWidthPx", "contentHeightPx", "w", CmcdData.STREAMING_FORMAT_HLS}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class DefaultDepthPreviewEditor$prepareEmptyStage$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultDepthPreviewEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultDepthPreviewEditor$prepareEmptyStage$1(DefaultDepthPreviewEditor defaultDepthPreviewEditor, Continuation<? super DefaultDepthPreviewEditor$prepareEmptyStage$1> continuation) {
        super(continuation);
        this.this$0 = defaultDepthPreviewEditor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.p(0, 0, this);
    }
}
