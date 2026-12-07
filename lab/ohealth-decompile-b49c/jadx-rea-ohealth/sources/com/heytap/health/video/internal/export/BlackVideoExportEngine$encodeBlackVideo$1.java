package com.heytap.health.video.internal.export;

import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.BlackVideoExportEngine", f = "BlackVideoExportEngine.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {208, FitnessProto$FitnessCmdId.CMD_MCU_SETTINGS_COMMON_DATA2_VALUE}, m = "encodeBlackVideo", n = {"outputFile", "samplePtsUs", "onProgress", "mime", "format", "encoder", "muxer", "bufferInfo", "blackYuv", "inputBuffer", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "frameRate", "trackIndex", "muxerStarted", "yuvSize", "frameIndex", "inputDone", "outputDone", "totalFrames", "inputBufferIndex", "isLastFrame", "ptsUs", "flags", "percent", "outputFile", "samplePtsUs", "onProgress", "mime", "format", "encoder", "muxer", "bufferInfo", "blackYuv", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "frameRate", "trackIndex", "muxerStarted", "yuvSize", "frameIndex", "inputDone", "outputDone", "totalFrames"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8", "I$9", "I$10", "I$11", "J$0", "I$12", "I$13", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8", "I$9"})
/* loaded from: classes10.dex */
public final class BlackVideoExportEngine$encodeBlackVideo$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$10;
    int I$11;
    int I$12;
    int I$13;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    int I$8;
    int I$9;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BlackVideoExportEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlackVideoExportEngine$encodeBlackVideo$1(BlackVideoExportEngine blackVideoExportEngine, Continuation<? super BlackVideoExportEngine$encodeBlackVideo$1> continuation) {
        super(continuation);
        this.this$0 = blackVideoExportEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(null, 0, 0, 0, null, null, this);
    }
}
