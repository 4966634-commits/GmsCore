package com.heytap.health.dataShare.healthconnect.data;

import com.heytap.health.dataShare.healthconnect.data.SyncWorkoutDataToHC;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.dataShare.healthconnect.data.SyncWorkoutDataToHC$Companion", f = "SyncWorkoutDataToHC.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {60, 217}, m = "syncWorkoutToHc", n = {"healthConnectClient", "oneTimeSportList", "dataMaxEndTimestamp", "healthConnectClient", "oneTimeSportList", "data", "startTime", "endTime", "zoneOff", "metaData", "dataMap", "dataRecordList", "runExtra", "speedRecord", "heartRateRecord", "stepRateRecord", "dataMaxEndTimestamp"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "J$0"})
/* loaded from: classes10.dex */
public final class SyncWorkoutDataToHC$Companion$syncWorkoutToHc$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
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
    final /* synthetic */ SyncWorkoutDataToHC.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncWorkoutDataToHC$Companion$syncWorkoutToHc$1(SyncWorkoutDataToHC.Companion companion, Continuation<? super SyncWorkoutDataToHC$Companion$syncWorkoutToHc$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.syncWorkoutToHc(null, null, 0L, this);
    }
}
