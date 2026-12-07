package com.heytap.health.watchface.business.creation.category.template.preview;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotLivePreviewRenderer", f = "TemplateSlotLivePreviewRenderer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {59}, m = "restoreEditVideoWindow", n = {"session", "previewHost", "template", "portraitSize", "targetTw", "targetRegion", "currentTw", "w", CmcdData.STREAMING_FORMAT_HLS, "cropW", "cropH"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes2.dex */
public final class TemplateSlotLivePreviewRenderer$restoreEditVideoWindow$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateSlotLivePreviewRenderer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateSlotLivePreviewRenderer$restoreEditVideoWindow$1(TemplateSlotLivePreviewRenderer templateSlotLivePreviewRenderer, Continuation<? super TemplateSlotLivePreviewRenderer$restoreEditVideoWindow$1> continuation) {
        super(continuation);
        this.this$0 = templateSlotLivePreviewRenderer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, null, null, this);
    }
}
