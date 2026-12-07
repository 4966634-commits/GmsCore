package com.heytap.health.watchface.business.creation.category.template.preview.session;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.session.TemplateDepthPreviewSessionImpl", f = "TemplateDepthPreviewSessionImpl.kt", i = {}, l = {665}, m = "commitPresentationMutation-IoAF18A", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateDepthPreviewSessionImpl$commitPresentationMutation$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateDepthPreviewSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateDepthPreviewSessionImpl$commitPresentationMutation$1(TemplateDepthPreviewSessionImpl templateDepthPreviewSessionImpl, Continuation<? super TemplateDepthPreviewSessionImpl$commitPresentationMutation$1> continuation) {
        super(continuation);
        this.this$0 = templateDepthPreviewSessionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objO = this.this$0.o(this);
        return objO == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objO : Result.m4888boximpl(objO);
    }
}
