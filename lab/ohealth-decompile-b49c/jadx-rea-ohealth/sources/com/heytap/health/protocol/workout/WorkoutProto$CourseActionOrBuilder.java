package com.heytap.health.protocol.workout;

import com.google.protobuf.MessageLiteOrBuilder;
import com.heytap.health.protocol.workout.WorkoutProto$CourseAction;

/* loaded from: classes11.dex */
public interface WorkoutProto$CourseActionOrBuilder extends MessageLiteOrBuilder {
    int getActionId();

    int getDurationSeconds();

    WorkoutProto$CourseAction.QuantityCase getQuantityCase();

    int getRepetitionCount();

    int getRestDur();

    WorkoutProto$WeightInfo getWeightInfo();

    boolean hasDurationSeconds();

    boolean hasRepetitionCount();

    boolean hasWeightInfo();
}
