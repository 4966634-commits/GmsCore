package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface WorkoutProto$PhysiqueSingleOrBuilder extends MessageLiteOrBuilder {
    String getExtraData();

    ByteString getExtraDataBytes();

    int getGender();

    int getTrainEvaluation();

    int getTrainId();

    int getTrainParentId();

    int getTrainRank();

    int getTrainResult();

    int getTrainScore();

    int getTrainTime();
}
