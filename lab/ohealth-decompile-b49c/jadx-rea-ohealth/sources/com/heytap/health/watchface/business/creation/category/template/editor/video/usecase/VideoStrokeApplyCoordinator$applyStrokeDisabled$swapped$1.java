package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$1", f = "VideoStrokeApplyCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$1 extends SuspendLambda implements Function1<Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ int $applyGeneration;
    final /* synthetic */ TemplateImageItem $cleared;
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$1(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, int i, TemplateImageItem templateImageItem, TemplateImageItem templateImageItem2, Continuation<? super VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$1> continuation) {
        super(1, continuation);
        this.$session = aVar;
        this.$applyGeneration = i;
        this.$item = templateImageItem;
        this.$cleared = templateImageItem2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$1(this.$session, this.$applyGeneration, this.$item, this.$cleared, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$session.X(this.$applyGeneration)) {
            return this.$cleared;
        }
        yr6.a.f("VideoStrokeApplyCoord", "applyStroke disable skipped stale generation widgetId=" + this.$item.getWidgetId());
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TemplateImageItem> continuation) {
        return ((VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
