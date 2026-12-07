package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.djo;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator$applyStrokeVisualOnly$withRing$1", f = "VideoStrokeApplyCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoStrokeApplyCoordinator$applyStrokeVisualOnly$withRing$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ TemplateImageItem $colored;
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ VideoStrokeApplyCoordinator.SessionContext $sessionContext;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeApplyCoordinator$applyStrokeVisualOnly$withRing$1(VideoStrokeApplyCoordinator.SessionContext bVar, TemplateImageItem templateImageItem, nsh nshVar, Continuation<? super VideoStrokeApplyCoordinator$applyStrokeVisualOnly$withRing$1> continuation) {
        super(2, continuation);
        this.$sessionContext = bVar;
        this.$colored = templateImageItem;
        this.$fileStore = nshVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoStrokeApplyCoordinator$applyStrokeVisualOnly$withRing$1(this.$sessionContext, this.$colored, this.$fileStore, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return djo.a.e(this.$sessionContext.getContext(), this.$colored, this.$fileStore);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((VideoStrokeApplyCoordinator$applyStrokeVisualOnly$withRing$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
