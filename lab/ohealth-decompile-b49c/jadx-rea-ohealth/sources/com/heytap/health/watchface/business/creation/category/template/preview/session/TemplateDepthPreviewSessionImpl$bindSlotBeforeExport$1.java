package com.heytap.health.watchface.business.creation.category.template.preview.session;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateDepthPreviewSessionImpl", f = "TemplateDepthPreviewSessionImpl.kt", i = {0, 0, 0, 0}, l = {616}, m = "bindSlotBeforeExport", n = {"previewHost", "template", "screenW", "screenH"}, s = {"L$0", "L$1", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class TemplateDepthPreviewSessionImpl$bindSlotBeforeExport$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateDepthPreviewSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDepthPreviewSessionImpl$bindSlotBeforeExport$1(TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl, Continuation<? super TemplateDepthPreviewSessionImpl$bindSlotBeforeExport$1> continuation) {
        super(continuation);
        this.this$0 = templateDepthPreviewSessionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.y1(null, null, 0, 0, this);
    }
}
