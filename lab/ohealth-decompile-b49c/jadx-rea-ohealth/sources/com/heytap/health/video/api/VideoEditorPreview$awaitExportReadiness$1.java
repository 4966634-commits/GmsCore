package com.heytap.health.video.api;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.api.VideoEditorPreview", f = "VideoEditorPreview.kt", i = {0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_FALL_DOWN_VALUE}, m = "awaitExportReadiness$suspendImpl", n = {"$this", "timeoutMs"}, s = {"L$0", "J$0"})
/* loaded from: classes10.dex */
public final class VideoEditorPreview$awaitExportReadiness$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoEditorPreview this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditorPreview$awaitExportReadiness$1(VideoEditorPreview videoEditorPreview, Continuation<? super VideoEditorPreview$awaitExportReadiness$1> continuation) {
        super(continuation);
        this.this$0 = videoEditorPreview;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return VideoEditorPreview.Z(this.this$0, 0L, this);
    }
}
