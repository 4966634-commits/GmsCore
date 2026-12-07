package com.heytap.health.watchface.business.creation.category.template.preview;

import android.content.Context;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverAssetPrepareUseCase;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.nsh;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.VideoSwitchPlaceholderBinder$bind$2", f = "VideoSwitchPlaceholderBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoSwitchPlaceholderBinder$bind$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ boolean $allowCachedStrokeCover;
    final /* synthetic */ Context $context;
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ TemplateImageItem $target;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoSwitchPlaceholderBinder$bind$2(nsh nshVar, TemplateImageItem templateImageItem, boolean z, Context context, Continuation<? super VideoSwitchPlaceholderBinder$bind$2> continuation) {
        super(2, continuation);
        this.$fileStore = nshVar;
        this.$target = templateImageItem;
        this.$allowCachedStrokeCover = z;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoSwitchPlaceholderBinder$bind$2(this.$fileStore, this.$target, this.$allowCachedStrokeCover, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        nsh nshVar = this.$fileStore;
        com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d dVar = nshVar != null ? new com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.d(VideoEditDraftIo.a.b(nshVar)) : null;
        VideoSwitchPlaceholderBinder videoSwitchPlaceholderBinder = VideoSwitchPlaceholderBinder.a;
        TemplateImageItem templateImageItemG = videoSwitchPlaceholderBinder.g(videoSwitchPlaceholderBinder.f(this.$target, dVar), dVar, this.$allowCachedStrokeCover);
        if (templateImageItemG.getDofEnabled() && this.$fileStore != null) {
            templateImageItemG = new VideoCoverAssetPrepareUseCase(this.$context, null, 2, null).j(templateImageItemG, this.$fileStore);
        }
        TemplateImageItem templateImageItemH = videoSwitchPlaceholderBinder.h(templateImageItemG, dVar);
        String widgetId = templateImageItemH.getWidgetId();
        boolean dofEnabled = templateImageItemH.getDofEnabled();
        boolean enabled = templateImageItemH.getStrokeParams().getEnabled();
        boolean z = videoSwitchPlaceholderBinder.i(templateImageItemH.getCover()) != null;
        boolean z2 = videoSwitchPlaceholderBinder.i(templateImageItemH.getDofBitmapPath()) != null;
        boolean z3 = videoSwitchPlaceholderBinder.i(templateImageItemH.getStrokeCoverImagePath()) != null;
        hnp.d("VideoSwitchPlaceholder", "switch placeholder widgetId=" + widgetId + " dof=" + dofEnabled + " stroke=" + enabled + " cover=" + z + " dofStill=" + z2 + " strokeCover=" + z3 + " mode=" + templateImageItemH.getVideoFusionModeName());
        return templateImageItemH;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((VideoSwitchPlaceholderBinder$bind$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
