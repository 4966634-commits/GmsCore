package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface WorkoutProto$PhysiqueAllOrBuilder extends MessageLiteOrBuilder {
    int getGender();

    String getTrainConclusion();

    ByteString getTrainConclusionBytes();

    int getTrainEvaluation();

    int getTrainRank();

    int getTrainResult();

    int getTrainScore();

    int getTrainTime();
}
