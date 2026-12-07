package com.heytap.health.video.internal.export;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.VideoExporterImpl", f = "VideoExporterImpl.kt", i = {0, 0, 1, 1, 1, 1}, l = {FitnessProto$FitnessCmdId.CMD_MCU_CALORIE_GOAL_VALUE, 184}, m = "exportDepthSequence", n = {"request", "onProgress", "request", "onProgress", "snapshot", "depthPlayer"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes10.dex */
public final class VideoExporterImpl$exportDepthSequence$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoExporterImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoExporterImpl$exportDepthSequence$1(VideoExporterImpl videoExporterImpl, Continuation<? super VideoExporterImpl$exportDepthSequence$1> continuation) {
        super(continuation);
        this.this$0 = videoExporterImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.o(null, null, this);
    }
}
