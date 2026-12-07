package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.cloud.sdk.cloudstorage.http.ServerException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController", f = "TemplateEditPreviewController.kt", i = {0, 0, 1, 1}, l = {597, ServerException.SERVICE_BLOCK_PUT_FAILED}, m = "commitEditVideoOverlays", n = {"session", "template", "session", "template"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$commitEditVideoOverlays$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$commitEditVideoOverlays$1(TemplateEditPreviewController templateEditPreviewController, Continuation<? super TemplateEditPreviewController$commitEditVideoOverlays$1> continuation) {
        super(continuation);
        this.this$0 = templateEditPreviewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.w0(null, null, this);
    }
}
