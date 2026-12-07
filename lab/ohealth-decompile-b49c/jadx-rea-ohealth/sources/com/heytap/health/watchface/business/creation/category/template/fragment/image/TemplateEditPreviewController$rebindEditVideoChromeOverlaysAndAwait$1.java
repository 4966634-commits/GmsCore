package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController", f = "TemplateEditPreviewController.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {462, 464}, m = "rebindEditVideoChromeOverlaysAndAwait", n = {"template", "session", "hostW", "hostH", "template", "session", "hostW", "hostH"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1(TemplateEditPreviewController templateEditPreviewController, Continuation<? super TemplateEditPreviewController$rebindEditVideoChromeOverlaysAndAwait$1> continuation) {
        super(continuation);
        this.this$0 = templateEditPreviewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.j1(this);
    }
}
