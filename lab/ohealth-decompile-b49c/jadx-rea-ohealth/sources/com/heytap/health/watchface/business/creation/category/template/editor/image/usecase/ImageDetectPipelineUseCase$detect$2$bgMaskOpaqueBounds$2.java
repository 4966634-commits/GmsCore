package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.MaskOpaqueBounds;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/v9b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/v9b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$2", f = "ImageDetectPipelineUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MaskOpaqueBounds>, Object> {
    final /* synthetic */ Ref.ObjectRef<TemplateImageItem> $currentItem;
    int label;
    final /* synthetic */ ImageDetectPipelineUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$2(ImageDetectPipelineUseCase imageDetectPipelineUseCase, Ref.ObjectRef<TemplateImageItem> objectRef, Continuation<? super ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$2> continuation) {
        super(2, continuation);
        this.this$0 = imageDetectPipelineUseCase;
        this.$currentItem = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$2(this.this$0, this.$currentItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.bgMaskRepository.b(this.$currentItem.element);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MaskOpaqueBounds> continuation) {
        return ((ImageDetectPipelineUseCase$detect$2$bgMaskOpaqueBounds$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
