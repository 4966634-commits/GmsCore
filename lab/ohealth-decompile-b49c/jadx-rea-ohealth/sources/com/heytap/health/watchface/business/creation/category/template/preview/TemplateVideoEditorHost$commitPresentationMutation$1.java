package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoEditorHost", f = "TemplateVideoEditorHost.kt", i = {}, l = {734}, m = "commitPresentationMutation-IoAF18A", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVideoEditorHost$commitPresentationMutation$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVideoEditorHost this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoEditorHost$commitPresentationMutation$1(TemplateVideoEditorHost templateVideoEditorHost, Continuation<? super TemplateVideoEditorHost$commitPresentationMutation$1> continuation) {
        super(continuation);
        this.this$0 = templateVideoEditorHost;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objG = this.this$0.G(this);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Result.m4888boximpl(objG);
    }
}
