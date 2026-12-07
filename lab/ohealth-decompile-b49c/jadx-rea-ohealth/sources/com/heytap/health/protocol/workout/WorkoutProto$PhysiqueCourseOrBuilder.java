package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface WorkoutProto$PhysiqueCourseOrBuilder extends MessageLiteOrBuilder {
    String getCourseId();

    ByteString getCourseIdBytes();

    String getCourseName();

    ByteString getCourseNameBytes();

    int getGoalType();

    int getGoalValue();

    int getSportType();

    String getTrainId();

    ByteString getTrainIdBytes();
}
