package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2", f = "VideoStrokeApplyCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $applyGeneration;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ VideoStrokeApplyCoordinator.SessionContext $sessionContext;
    int label;
    final /* synthetic */ VideoStrokeApplyCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2(VideoStrokeApplyCoordinator videoStrokeApplyCoordinator, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, VideoStrokeApplyCoordinator.SessionContext sessionContext, int i, Continuation<? super VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2> continuation) {
        super(2, continuation);
        this.this$0 = videoStrokeApplyCoordinator;
        this.$session = aVar;
        this.$sessionContext = sessionContext;
        this.$applyGeneration = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2(this.this$0, this.$session, this.$sessionContext, this.$applyGeneration, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.i(this.$session, this.$sessionContext, this.$applyGeneration);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoStrokeApplyCoordinator$applyStrokeDisabled$swapped$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
