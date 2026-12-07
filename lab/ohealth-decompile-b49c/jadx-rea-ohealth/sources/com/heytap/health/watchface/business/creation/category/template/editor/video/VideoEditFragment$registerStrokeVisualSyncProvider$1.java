package com.heytap.health.watchface.business.creation.category.template.editor.video;

import com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditPreviewCoordinator;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeFusionCoordinator;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.oplus.aiunit.vision.ejo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class VideoEditFragment$registerStrokeVisualSyncProvider$1 implements ejo {
    public final /* synthetic */ VideoEditFragment a;

    public VideoEditFragment$registerStrokeVisualSyncProvider$1(VideoEditFragment videoEditFragment) {
        this.a = videoEditFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.ejo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(TemplateStrokeParams templateStrokeParams, Continuation<? super Unit> continuation) {
        VideoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1 videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a session;
        if (continuation instanceof VideoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1) {
            videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1 = (VideoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1) continuation;
            int i = videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1.label = i - Integer.MIN_VALUE;
            } else {
                videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1 = new VideoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1(this, continuation);
            }
        }
        Object obj = videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            VideoEditPreviewCoordinator videoEditPreviewCoordinator = this.a.coordinator;
            if (videoEditPreviewCoordinator == null || (session = videoEditPreviewCoordinator.getSession()) == null) {
                return Unit.INSTANCE;
            }
            VideoStrokeFusionCoordinator videoStrokeFusionCoordinator = VideoStrokeFusionCoordinator.a;
            videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1.L$0 = SpillingKt.nullOutSpilledVariable(templateStrokeParams);
            videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1.L$1 = session;
            videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1.label = 1;
            if (videoStrokeFusionCoordinator.l(session, templateStrokeParams, videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            session = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) videoEditFragment$registerStrokeVisualSyncProvider$1$syncStrokeVisual$1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        session.c();
        session.play();
        return Unit.INSTANCE;
    }
}
