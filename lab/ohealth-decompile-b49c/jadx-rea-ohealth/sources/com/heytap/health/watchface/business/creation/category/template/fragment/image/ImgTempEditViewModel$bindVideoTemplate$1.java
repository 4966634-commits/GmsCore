package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.app.Application;
import com.heytap.health.watchface.business.creation.category.template.editor.video.session.VideoEditSessionHelper;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.VideoEditGateContext;
import com.oplus.aiunit.vision.otm;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel$bindVideoTemplate$1", f = "ImgTempEditViewModel.kt", i = {}, l = {381}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class ImgTempEditViewModel$bindVideoTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $template;
    int label;
    final /* synthetic */ ImgTempEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImgTempEditViewModel$bindVideoTemplate$1(ImgTempEditViewModel imgTempEditViewModel, TemplateImageItem templateImageItem, Continuation<? super ImgTempEditViewModel$bindVideoTemplate$1> continuation) {
        super(2, continuation);
        this.this$0 = imgTempEditViewModel;
        this.$template = templateImageItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImgTempEditViewModel$bindVideoTemplate$1(this.this$0, this.$template, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objC;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VideoEditSessionHelper videoEditSessionHelper = VideoEditSessionHelper.a;
            Application app = this.this$0.getApp();
            VideoEditGateContext videoEditGateContextC0 = ImgTempEditViewModel.c0(this.this$0, null, null, null, false, 15, null);
            TemplateImageItem templateImageItem = this.$template;
            this.label = 1;
            objC = VideoEditSessionHelper.c(videoEditSessionHelper, app, videoEditGateContextC0, templateImageItem, null, false, this, 24, null);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        VideoEditSessionHelper.VideoBindResult videoBindResult = (VideoEditSessionHelper.VideoBindResult) objC;
        TemplateImageItem templateItem = videoBindResult.getTemplateItem();
        boolean dofEnabled = templateItem.getDofEnabled();
        this.this$0._uiState.setValue(new ImgTempEditViewModel.UIEditData(templateItem, null, dofEnabled, dofEnabled, false, otm.a.c(templateItem.getBgColor()), -1, 0, videoBindResult.getVideoPreviewFrame(), null, new int[0], null, null, false, false, false, null, 129024, null));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImgTempEditViewModel$bindVideoTemplate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
