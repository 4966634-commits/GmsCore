package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.oplus.aiunit.vision.FusedStageApplySpec;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.q98;
import com.oplus.aiunit.vision.xgo;
import com.oplus.aiunit.vision.yr6;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeFusionCoordinator$syncOutlineParamsOnly$2", f = "VideoStrokeFusionCoordinator.kt", i = {0}, l = {184}, m = "invokeSuspend", n = {"outlineParams"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class VideoStrokeFusionCoordinator$syncOutlineParamsOnly$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ com.heytap.health.watchface.business.creation.category.template.preview.session.a $session;
    final /* synthetic */ TemplateStrokeParams $strokeParams;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeFusionCoordinator$syncOutlineParamsOnly$2(TemplateStrokeParams templateStrokeParams, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, Continuation<? super VideoStrokeFusionCoordinator$syncOutlineParamsOnly$2> continuation) {
        super(2, continuation);
        this.$strokeParams = templateStrokeParams;
        this.$session = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoStrokeFusionCoordinator$syncOutlineParamsOnly$2(this.$strokeParams, this.$session, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VideoStrokeFusionCoordinator videoStrokeFusionCoordinator;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            videoStrokeFusionCoordinator = VideoStrokeFusionCoordinator.a;
            OutlineMaskParams outlineMaskParamsG = videoStrokeFusionCoordinator.g(this.$strokeParams);
            yr6.a.d("VideoStrokeFusionCoord", "intent syncOutlineParamsOnly style=" + this.$strokeParams.getStyle() + " uiWidth=" + this.$strokeParams.getStrokeWidth() + " thicknessPx=" + outlineMaskParamsG.getThicknessPx() + " threshold=" + outlineMaskParamsG.getThreshold() + " softness=" + outlineMaskParamsG.getSoftness());
            xgo xgoVarM1 = this.$session.m1();
            FusedStageApplySpec fusedStageApplySpec = new FusedStageApplySpec(null, null, false, null, null, outlineMaskParamsG, null, 95, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(outlineMaskParamsG);
            this.L$1 = videoStrokeFusionCoordinator;
            this.L$2 = "syncOutlineParamsOnly";
            this.label = 1;
            obj = xgoVarM1.e(fusedStageApplySpec, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = "syncOutlineParamsOnly";
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$2;
            videoStrokeFusionCoordinator = (VideoStrokeFusionCoordinator) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        videoStrokeFusionCoordinator.h(null, str, (q98) obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VideoStrokeFusionCoordinator$syncOutlineParamsOnly$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
