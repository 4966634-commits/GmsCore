package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoEditorHost", f = "TemplateVideoEditorHost.kt", i = {0, 0}, l = {307}, m = "awaitPreviewSurfaceReadyInternal$watchface_release", n = {"timeoutMs", "safeTimeoutMs"}, s = {"J$0", "J$1"})
/* loaded from: classes2.dex */
public final class TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVideoEditorHost this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1(TemplateVideoEditorHost templateVideoEditorHost, Continuation<? super TemplateVideoEditorHost$awaitPreviewSurfaceReadyInternal$1> continuation) {
        super(continuation);
        this.this$0 = templateVideoEditorHost;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.r(0L, this);
    }
}
