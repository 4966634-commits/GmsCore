package com.heytap.health.watchface.business.creation.category.template.editor.video.save;

import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.VideoEditSaveParams;
import com.oplus.aiunit.vision.djo;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.save.VideoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1", f = "VideoEditSaveUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ TemplateImageItem $exportTemplate;
    final /* synthetic */ VideoEditSaveParams $params;
    final /* synthetic */ String $slotKey;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1(TemplateImageItem templateImageItem, VideoEditSaveParams videoEditSaveParams, String str, Continuation<? super VideoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1> continuation) {
        super(2, continuation);
        this.$exportTemplate = templateImageItem;
        this.$params = videoEditSaveParams;
        this.$slotKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1 videoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1 = new VideoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1(this.$exportTemplate, this.$params, this.$slotKey, continuation);
        videoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1.L$0 = obj;
        return videoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TemplateImageItem templateImageItemE;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$exportTemplate.getStrokeParams().getEnabled()) {
            templateImageItemE = djo.a.e(this.$params.getContext(), this.$exportTemplate, this.$params.getFileStore());
            if (templateImageItemE == null) {
                TemplateImageItem templateImageItem = this.$exportTemplate;
                yr6.a.c("VideoEditSaveUseCase", "save ring missing widgetId=" + templateImageItem.getWidgetId());
                return null;
            }
        } else {
            templateImageItemE = this.$exportTemplate;
        }
        return this.$params.getPromoteArtifacts() ? VideoEditDraftIo.a.o(this.$params.getFileStore(), this.$slotKey, templateImageItemE) : templateImageItemE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((VideoEditSaveUseCase$saveAndBuildResult$draftedTemplate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
