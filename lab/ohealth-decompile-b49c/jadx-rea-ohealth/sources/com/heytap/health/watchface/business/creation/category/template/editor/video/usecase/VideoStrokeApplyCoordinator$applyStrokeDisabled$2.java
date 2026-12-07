package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator$applyStrokeDisabled$2", f = "VideoStrokeApplyCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoStrokeApplyCoordinator$applyStrokeDisabled$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $cleared;
    final /* synthetic */ boolean $dofEnabled;
    final /* synthetic */ VideoStrokeApplyCoordinator.SessionContext $sessionContext;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeApplyCoordinator$applyStrokeDisabled$2(VideoStrokeApplyCoordinator.SessionContext bVar, TemplateImageItem templateImageItem, boolean z, Continuation<? super VideoStrokeApplyCoordinator$applyStrokeDisabled$2> continuation) {
        super(2, continuation);
        this.$sessionContext = bVar;
        this.$cleared = templateImageItem;
        this.$dofEnabled = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoStrokeApplyCoordinator$applyStrokeDisabled$2(this.$sessionContext, this.$cleared, this.$dofEnabled, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$sessionContext.e().invoke(this.$cleared, Boxing.boxBoolean(this.$dofEnabled), this.$cleared.getStrokeParams());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoStrokeApplyCoordinator$applyStrokeDisabled$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
