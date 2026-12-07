package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.health.watchface.business.creation.category.template.editor.action.CloudProbeResult;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverAssetPrepareUseCase;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.nsh;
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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/VideoCoverAssetPrepareUseCase$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverAssetPrepareUseCase$prepareLocal$2", f = "VideoCoverAssetPrepareUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoCoverAssetPrepareUseCase$prepareLocal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VideoCoverAssetPrepareUseCase.Result>, Object> {
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ TemplateImageItem $template;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VideoCoverAssetPrepareUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCoverAssetPrepareUseCase$prepareLocal$2(nsh nshVar, TemplateImageItem templateImageItem, VideoCoverAssetPrepareUseCase videoCoverAssetPrepareUseCase, Continuation<? super VideoCoverAssetPrepareUseCase$prepareLocal$2> continuation) {
        super(2, continuation);
        this.$fileStore = nshVar;
        this.$template = templateImageItem;
        this.this$0 = videoCoverAssetPrepareUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoCoverAssetPrepareUseCase$prepareLocal$2 videoCoverAssetPrepareUseCase$prepareLocal$2 = new VideoCoverAssetPrepareUseCase$prepareLocal$2(this.$fileStore, this.$template, this.this$0, continuation);
        videoCoverAssetPrepareUseCase$prepareLocal$2.L$0 = obj;
        return videoCoverAssetPrepareUseCase$prepareLocal$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        VideoEditDraftIo videoEditDraftIo = VideoEditDraftIo.a;
        TemplateImageItem templateImageItemS = videoEditDraftIo.s(this.$fileStore, this.$template);
        d dVarB = d.INSTANCE.b(videoEditDraftIo.c(this.$fileStore));
        if (dVarB == null) {
            yr6.a.f("VideoCoverAssetPrepare", "prepareLocal missing slot dir widgetId=" + templateImageItemS.getWidgetId());
            return new VideoCoverAssetPrepareUseCase.Result(templateImageItemS, CloudProbeResult.NOT_SUPPORTED);
        }
        TemplateImageItem templateImageItemO = this.this$0.o(templateImageItemS, dVarB);
        if (templateImageItemO != null) {
            yr6.a.d("VideoCoverAssetPrepare", "prepareLocal done widgetId=" + templateImageItemS.getWidgetId() + " cover=" + dVarB.A());
            return new VideoCoverAssetPrepareUseCase.Result(templateImageItemO, CloudProbeResult.NOT_SUPPORTED);
        }
        VideoCoverAssetPrepareUseCase videoCoverAssetPrepareUseCase = this.this$0;
        nsh nshVar = this.$fileStore;
        yr6.a.f("VideoCoverAssetPrepare", "prepareLocal cover failed widgetId=" + templateImageItemS.getWidgetId() + " sourceUri=" + templateImageItemS.getSourceUri());
        videoCoverAssetPrepareUseCase.m(nshVar);
        return new VideoCoverAssetPrepareUseCase.Result(templateImageItemS, CloudProbeResult.NOT_SUPPORTED);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VideoCoverAssetPrepareUseCase.Result> continuation) {
        return ((VideoCoverAssetPrepareUseCase$prepareLocal$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
