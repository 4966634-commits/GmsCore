package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.oplus.aiunit.vision.xgo;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeFusionCoordinator$syncOutlinePreviewState$2", f = "VideoStrokeFusionCoordinator.kt", i = {}, l = {DMProto$DMCmdId.CID_DM_PULL_UP_DEVICE_APP_SMALL_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class VideoStrokeFusionCoordinator$syncOutlinePreviewState$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $dofEnabled;
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ TemplateStrokeParams $strokeParams;
    final /* synthetic */ TemplateImageItem $template;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeFusionCoordinator$syncOutlinePreviewState$2(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateImageItem templateImageItem, TemplateStrokeParams templateStrokeParams, boolean z, Continuation<? super VideoStrokeFusionCoordinator$syncOutlinePreviewState$2> continuation) {
        super(2, continuation);
        this.$session = aVar;
        this.$template = templateImageItem;
        this.$strokeParams = templateStrokeParams;
        this.$dofEnabled = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoStrokeFusionCoordinator$syncOutlinePreviewState$2(this.$session, this.$template, this.$strokeParams, this.$dofEnabled, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VideoStrokeFusionCoordinator videoStrokeFusionCoordinator = VideoStrokeFusionCoordinator.a;
            xgo xgoVarM1 = this.$session.m1();
            TemplateImageItem templateImageItem = this.$template;
            TemplateStrokeParams templateStrokeParams = this.$strokeParams;
            boolean z = this.$dofEnabled;
            this.label = 1;
            if (videoStrokeFusionCoordinator.f(xgoVarM1, templateImageItem, templateStrokeParams, z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoStrokeFusionCoordinator$syncOutlinePreviewState$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
