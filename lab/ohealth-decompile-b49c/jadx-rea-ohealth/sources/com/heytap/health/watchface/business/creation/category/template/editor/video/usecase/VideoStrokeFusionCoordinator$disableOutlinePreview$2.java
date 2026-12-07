package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.q98;
import com.oplus.aiunit.vision.xgo;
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
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeFusionCoordinator$disableOutlinePreview$2", f = "VideoStrokeFusionCoordinator.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class VideoStrokeFusionCoordinator$disableOutlinePreview$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeFusionCoordinator$disableOutlinePreview$2(com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, Continuation<? super VideoStrokeFusionCoordinator$disableOutlinePreview$2> continuation) {
        super(2, continuation);
        this.$session = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoStrokeFusionCoordinator$disableOutlinePreview$2(this.$session, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VideoStrokeFusionCoordinator videoStrokeFusionCoordinator;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VideoStrokeFusionCoordinator videoStrokeFusionCoordinator2 = VideoStrokeFusionCoordinator.a;
            xgo xgoVarM1 = this.$session.m1();
            FusedStageApplySpec fusedStageApplySpec = new FusedStageApplySpec(null, null, false, null, Boxing.boxBoolean(false), null, null, 111, null);
            this.L$0 = videoStrokeFusionCoordinator2;
            this.L$1 = "disableOutline";
            this.label = 1;
            Object objE = xgoVarM1.e(fusedStageApplySpec, this);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objE;
            videoStrokeFusionCoordinator = videoStrokeFusionCoordinator2;
            str = "disableOutline";
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$1;
            videoStrokeFusionCoordinator = (VideoStrokeFusionCoordinator) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        videoStrokeFusionCoordinator.h(null, str, (q98) obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoStrokeFusionCoordinator$disableOutlinePreview$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
