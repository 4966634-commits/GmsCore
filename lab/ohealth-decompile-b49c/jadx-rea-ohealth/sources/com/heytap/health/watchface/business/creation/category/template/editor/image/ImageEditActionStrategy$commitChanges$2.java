package com.heytap.health.watchface.business.creation.category.template.editor.image;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.CommitChangesRequest;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditActionStrategy$commitChanges$2", f = "ImageEditActionStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageEditActionStrategy$commitChanges$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ CommitChangesRequest $request;
    int label;
    final /* synthetic */ ImageEditActionStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditActionStrategy$commitChanges$2(CommitChangesRequest commitChangesRequest, ImageEditActionStrategy imageEditActionStrategy, Continuation<? super ImageEditActionStrategy$commitChanges$2> continuation) {
        super(2, continuation);
        this.$request = commitChangesRequest;
        this.this$0 = imageEditActionStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditActionStrategy$commitChanges$2(this.$request, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TemplateImageItem item = this.$request.getItem();
        yr6 yr6Var = yr6.a;
        yr6Var.d("ImageEditActionStrategy", "commitChanges begin widgetId=" + item.getWidgetId() + " slot=" + this.$request.getDeviceInfo().getScreenWidth() + "x" + this.$request.getDeviceInfo().getScreenHeight() + " origin=" + yr6Var.a(item.getOrigin()) + " dof=" + yr6Var.a(item.getDofBitmap()));
        TemplateImageItem templateImageItemL = this.this$0.composeImageSlotLayersUseCase.l(item, this.$request.getDeviceInfo().getScreenWidth(), this.$request.getDeviceInfo().getScreenHeight(), this.$request.getFileStore());
        TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemL, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, osh.e(this.$request.getFileStore(), templateImageItemL.getSourceUri()), osh.e(this.$request.getFileStore(), templateImageItemL.getCover()), false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, osh.e(this.$request.getFileStore(), templateImageItemL.getDofBitmapPath()), osh.e(this.$request.getFileStore(), templateImageItemL.getDofMaskPath()), 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, osh.e(this.$request.getFileStore(), templateImageItemL.getBorderDofBitmapPath()), null, null, null, null, -12582913, -536883201, 3, null);
        yr6Var.d("ImageEditActionStrategy", "commitChanges done widgetId=" + templateImageItemCopy$default.getWidgetId() + " bgPath=" + templateImageItemCopy$default.getBgPath() + " fgPath=" + templateImageItemCopy$default.getFgPath() + " sourceUri=" + templateImageItemCopy$default.getSourceUri());
        return templateImageItemCopy$default;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((ImageEditActionStrategy$commitChanges$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
