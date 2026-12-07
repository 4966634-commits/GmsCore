package com.heytap.health.watchface.business.creation.category.template.preview;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground", f = "TemplatePreviewBlurBackground.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {189, 208}, m = "blurWithRetry", n = {"item", "key", "targetAspect", "generation", "attempt", "$i$a$-repeat-TemplatePreviewBlurBackground$blurWithRetry$2", "item", "key", "result", "targetAspect", "generation", "attempt", "$i$a$-repeat-TemplatePreviewBlurBackground$blurWithRetry$2"}, s = {"L$0", "L$1", "F$0", "J$0", "I$2", "I$3", "L$0", "L$1", "L$2", "F$0", "J$0", "I$2", "I$3"})
/* loaded from: classes2.dex */
public final class TemplatePreviewBlurBackground$blurWithRetry$1 extends ContinuationImpl {
    float F$0;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplatePreviewBlurBackground this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePreviewBlurBackground$blurWithRetry$1(TemplatePreviewBlurBackground templatePreviewBlurBackground, Continuation<? super TemplatePreviewBlurBackground$blurWithRetry$1> continuation) {
        super(continuation);
        this.this$0 = templatePreviewBlurBackground;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m(null, null, 0.0f, 0L, this);
    }
}
