package com.heytap.health.protocol.workout;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface WorkoutProto$StrengthActionPrRecordOrBuilder extends MessageLiteOrBuilder {
    int getActionId();

    int getBestDurationSec();

    int getBestReps();

    int getBestWeightKgX100();

    int getHasTrainedOnce();
}
