package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground$blurWithRetry$2$result$1", f = "TemplatePreviewBlurBackground.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplatePreviewBlurBackground$blurWithRetry$2$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ int $attempt;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ TemplatePreviewBlurBackground.BlurCacheKey $key;
    final /* synthetic */ float $targetAspect;
    int label;
    final /* synthetic */ TemplatePreviewBlurBackground this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePreviewBlurBackground$blurWithRetry$2$result$1(TemplatePreviewBlurBackground templatePreviewBlurBackground, TemplateImageItem templateImageItem, TemplatePreviewBlurBackground.BlurCacheKey blurCacheKey, float f, int i, Continuation<? super TemplatePreviewBlurBackground$blurWithRetry$2$result$1> continuation) {
        super(2, continuation);
        this.this$0 = templatePreviewBlurBackground;
        this.$item = templateImageItem;
        this.$key = blurCacheKey;
        this.$targetAspect = f;
        this.$attempt = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplatePreviewBlurBackground$blurWithRetry$2$result$1(this.this$0, this.$item, this.$key, this.$targetAspect, this.$attempt, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.l(this.$item, this.$key.getPageId(), this.$targetAspect, this.$attempt);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((TemplatePreviewBlurBackground$blurWithRetry$2$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
