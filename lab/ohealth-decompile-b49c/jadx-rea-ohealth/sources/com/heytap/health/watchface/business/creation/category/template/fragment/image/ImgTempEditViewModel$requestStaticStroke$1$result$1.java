package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.StaticStrokeRenderRequest;
import com.oplus.aiunit.vision.v1n;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$d;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$d;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel$requestStaticStroke$1$result$1", f = "ImgTempEditViewModel.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImgTempEditViewModel$requestStaticStroke$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateStaticStrokeClient.StrokeRenderResult>, Object> {
    final /* synthetic */ Bitmap $dofBmp;
    final /* synthetic */ Bitmap $origin;
    final /* synthetic */ ImgTempEditViewModel.UIEditData $state;
    final /* synthetic */ TemplateImageItem $template;
    int label;
    final /* synthetic */ ImgTempEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImgTempEditViewModel$requestStaticStroke$1$result$1(ImgTempEditViewModel imgTempEditViewModel, Bitmap bitmap, TemplateImageItem templateImageItem, Bitmap bitmap2, ImgTempEditViewModel.UIEditData uIEditData, Continuation<? super ImgTempEditViewModel$requestStaticStroke$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = imgTempEditViewModel;
        this.$dofBmp = bitmap;
        this.$template = templateImageItem;
        this.$origin = bitmap2;
        this.$state = uIEditData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImgTempEditViewModel$requestStaticStroke$1$result$1(this.this$0, this.$dofBmp, this.$template, this.$origin, this.$state, continuation);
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
        v1n v1nVarI = this.this$0.I();
        StaticStrokeRenderRequest staticStrokeRenderRequest = new StaticStrokeRenderRequest(this.$dofBmp, this.$template.getDofBitmapPath(), this.$origin.getWidth(), this.$origin.getHeight(), this.$state.getStrokeParams(), this.this$0.templateSaveDirPath, this.$template.getWidgetId());
        this.label = 1;
        Object objA = v1nVarI.a(staticStrokeRenderRequest, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateStaticStrokeClient.StrokeRenderResult> continuation) {
        return ((ImgTempEditViewModel$requestStaticStroke$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
