package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoStrokeFusionCoordinator", f = "VideoStrokeFusionCoordinator.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {218, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STAIR_CLIMBER_VALUE, Proto.SyncEventMessage.OUTFIT_WF_VERSION_FIELD_NUMBER}, m = "applyFusedToEditor", n = {"editor", "template", "strokeParams", "fusedPath", "dofEnabled", "outlineEnabled", "depthEnabled", "editor", "template", "strokeParams", "fusedPath", "dofEnabled", "outlineEnabled", "depthEnabled", "editor", "template", "strokeParams", "fusedPath", "dofEnabled", "outlineEnabled", "depthEnabled"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2"})
/* loaded from: classes2.dex */
public final class VideoStrokeFusionCoordinator$applyFusedToEditor$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoStrokeFusionCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStrokeFusionCoordinator$applyFusedToEditor$1(VideoStrokeFusionCoordinator videoStrokeFusionCoordinator, Continuation<? super VideoStrokeFusionCoordinator$applyFusedToEditor$1> continuation) {
        super(continuation);
        this.this$0 = videoStrokeFusionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(null, null, null, false, this);
    }
}
