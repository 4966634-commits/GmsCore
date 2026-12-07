package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeApplyCoordinator$applyStrokeVisualOnly$2", f = "VideoStrokeApplyCoordinator.kt", i = {}, l = {UserInfoProto$UserInfoCmdId.CID_SEND_USER_INFO_TO_DEVICE_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoStrokeApplyCoordinator$applyStrokeVisualOnly$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $colored;
    final /* synthetic */ VideoStrokeApplyCoordinator.SessionContext $sessionContext;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeApplyCoordinator$applyStrokeVisualOnly$2(VideoStrokeApplyCoordinator.SessionContext bVar, TemplateImageItem templateImageItem, Continuation<? super VideoStrokeApplyCoordinator$applyStrokeVisualOnly$2> continuation) {
        super(2, continuation);
        this.$sessionContext = bVar;
        this.$colored = templateImageItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoStrokeApplyCoordinator$applyStrokeVisualOnly$2(this.$sessionContext, this.$colored, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VideoStrokeFusionCoordinator videoStrokeFusionCoordinator = VideoStrokeFusionCoordinator.a;
            com.heytap.health.watchface.business.creation.category.template.preview.session.a aVarF = this.$sessionContext.getSession();
            TemplateStrokeParams strokeParams = this.$colored.getStrokeParams();
            this.label = 1;
            if (videoStrokeFusionCoordinator.l(aVarF, strokeParams, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$sessionContext.getSession().c();
        this.$sessionContext.getSession().play();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoStrokeApplyCoordinator$applyStrokeVisualOnly$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
