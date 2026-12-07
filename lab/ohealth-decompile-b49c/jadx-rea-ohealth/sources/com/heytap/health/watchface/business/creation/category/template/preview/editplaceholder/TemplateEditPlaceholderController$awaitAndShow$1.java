package com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController", f = "TemplateEditPlaceholderController.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {63, 71, 72}, m = "awaitAndShow", n = {"request", "key", "request", "key", "pending", "request", "key", "pending", "entry"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes2.dex */
public final class TemplateEditPlaceholderController$awaitAndShow$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateEditPlaceholderController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPlaceholderController$awaitAndShow$1(TemplateEditPlaceholderController templateEditPlaceholderController, Continuation<? super TemplateEditPlaceholderController$awaitAndShow$1> continuation) {
        super(continuation);
        this.this$0 = templateEditPlaceholderController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.t(null, this);
    }
}
