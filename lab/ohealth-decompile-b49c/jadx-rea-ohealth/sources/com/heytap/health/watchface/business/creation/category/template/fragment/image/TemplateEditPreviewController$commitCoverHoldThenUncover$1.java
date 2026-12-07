package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController", f = "TemplateEditPreviewController.kt", i = {0, 0, 1, 1, 2, 2, 3, 3}, l = {417, 418, 427, 429}, m = "commitCoverHoldThenUncover", n = {"session", "gen", "session", "gen", "session", "gen", "session", "gen"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$commitCoverHoldThenUncover$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPreviewController$commitCoverHoldThenUncover$1(TemplateEditPreviewController templateEditPreviewController, Continuation<? super TemplateEditPreviewController$commitCoverHoldThenUncover$1> continuation) {
        super(continuation);
        this.this$0 = templateEditPreviewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.v0(null, 0, this);
    }
}
