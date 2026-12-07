package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground$updateFromFrame$2", f = "TemplatePreviewBlurBackground.kt", i = {0}, l = {132}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class TemplatePreviewBlurBackground$updateFromFrame$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $generation;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ TemplatePreviewBlurBackground.BlurCacheKey $key;
    final /* synthetic */ float $targetAspect;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TemplatePreviewBlurBackground this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePreviewBlurBackground$updateFromFrame$2(TemplatePreviewBlurBackground templatePreviewBlurBackground, TemplateImageItem templateImageItem, TemplatePreviewBlurBackground.BlurCacheKey blurCacheKey, float f, long j, Continuation<? super TemplatePreviewBlurBackground$updateFromFrame$2> continuation) {
        super(2, continuation);
        this.this$0 = templatePreviewBlurBackground;
        this.$item = templateImageItem;
        this.$key = blurCacheKey;
        this.$targetAspect = f;
        this.$generation = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplatePreviewBlurBackground$updateFromFrame$2 templatePreviewBlurBackground$updateFromFrame$2 = new TemplatePreviewBlurBackground$updateFromFrame$2(this.this$0, this.$item, this.$key, this.$targetAspect, this.$generation, continuation);
        templatePreviewBlurBackground$updateFromFrame$2.L$0 = obj;
        return templatePreviewBlurBackground$updateFromFrame$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TemplatePreviewBlurBackground$updateFromFrame$2 templatePreviewBlurBackground$updateFromFrame$2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplatePreviewBlurBackground templatePreviewBlurBackground = this.this$0;
            TemplateImageItem templateImageItem = this.$item;
            TemplatePreviewBlurBackground.BlurCacheKey blurCacheKey = this.$key;
            float f = this.$targetAspect;
            long j = this.$generation;
            this.L$0 = coroutineScope;
            this.label = 1;
            templatePreviewBlurBackground$updateFromFrame$2 = this;
            obj = templatePreviewBlurBackground.m(templateImageItem, blurCacheKey, f, j, templatePreviewBlurBackground$updateFromFrame$2);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            templatePreviewBlurBackground$updateFromFrame$2 = this;
        }
        Bitmap bitmap = (Bitmap) obj;
        if (CoroutineScopeKt.isActive(coroutineScope) && templatePreviewBlurBackground$updateFromFrame$2.$generation == templatePreviewBlurBackground$updateFromFrame$2.this$0.requestGeneration && Intrinsics.areEqual(templatePreviewBlurBackground$updateFromFrame$2.this$0.requestedKey, templatePreviewBlurBackground$updateFromFrame$2.$key)) {
            if (bitmap == null || bitmap.isRecycled()) {
                hnp.g("TemplatePreviewBlurBug", "blur unavailable page=" + templatePreviewBlurBackground$updateFromFrame$2.$key.getPageId() + " gen=" + templatePreviewBlurBackground$updateFromFrame$2.$generation + ", keep current display");
                return Unit.INSTANCE;
            }
            templatePreviewBlurBackground$updateFromFrame$2.this$0.blurCache.put(templatePreviewBlurBackground$updateFromFrame$2.$key, bitmap);
            hnp.d("TemplatePreviewBlurBug", "blur generated page=" + templatePreviewBlurBackground$updateFromFrame$2.$key.getPageId() + " gen=" + templatePreviewBlurBackground$updateFromFrame$2.$generation + " blur=" + TemplatePreviewBlurBackground.INSTANCE.h(bitmap));
            templatePreviewBlurBackground$updateFromFrame$2.this$0.r(templatePreviewBlurBackground$updateFromFrame$2.$key, bitmap, false);
            return Unit.INSTANCE;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            hnp.d("TemplatePreviewBlurBug", "blur stale/cancelled page=" + templatePreviewBlurBackground$updateFromFrame$2.$key.getPageId() + " gen=" + templatePreviewBlurBackground$updateFromFrame$2.$generation + " reqGen=" + templatePreviewBlurBackground$updateFromFrame$2.this$0.requestGeneration);
        } else {
            templatePreviewBlurBackground$updateFromFrame$2.this$0.blurCache.put(templatePreviewBlurBackground$updateFromFrame$2.$key, bitmap);
            hnp.d("TemplatePreviewBlurBug", "blur stale result cached page=" + templatePreviewBlurBackground$updateFromFrame$2.$key.getPageId() + " gen=" + templatePreviewBlurBackground$updateFromFrame$2.$generation + " blur=" + TemplatePreviewBlurBackground.INSTANCE.h(bitmap));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplatePreviewBlurBackground$updateFromFrame$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
