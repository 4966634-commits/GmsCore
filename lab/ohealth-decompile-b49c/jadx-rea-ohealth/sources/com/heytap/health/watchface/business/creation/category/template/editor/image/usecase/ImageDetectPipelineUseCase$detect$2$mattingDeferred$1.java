package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase;

import android.graphics.Bitmap;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchface.business.creation.category.template.editor.image.repository.ImageContourRepository;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.DetectResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/bp5;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/bp5;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.ImageDetectPipelineUseCase$detect$2$mattingDeferred$1", f = "ImageDetectPipelineUseCase.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_SUNLIGHT_DETAIL_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageDetectPipelineUseCase$detect$2$mattingDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DetectResult>, Object> {
    final /* synthetic */ DetectRequest $gatedRequest;
    final /* synthetic */ Bitmap $origin;
    int label;
    final /* synthetic */ ImageDetectPipelineUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageDetectPipelineUseCase$detect$2$mattingDeferred$1(ImageDetectPipelineUseCase imageDetectPipelineUseCase, DetectRequest detectRequest, Bitmap bitmap, Continuation<? super ImageDetectPipelineUseCase$detect$2$mattingDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = imageDetectPipelineUseCase;
        this.$gatedRequest = detectRequest;
        this.$origin = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageDetectPipelineUseCase$detect$2$mattingDeferred$1(this.this$0, this.$gatedRequest, this.$origin, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        ImageContourRepository imageContourRepository = this.this$0.contourRepository;
        DetectRequest detectRequest = this.$gatedRequest;
        Bitmap bitmap = this.$origin;
        this.label = 1;
        Object objK = imageContourRepository.k(detectRequest, bitmap, this);
        return objK == coroutine_suspended ? coroutine_suspended : objK;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DetectResult> continuation) {
        return ((ImageDetectPipelineUseCase$detect$2$mattingDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
