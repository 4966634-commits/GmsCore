package com.heytap.health.protocol.workout;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface WorkoutProto$StartSportOrBuilder extends MessageLiteOrBuilder {
    WorkoutProto$CourseInfo getCourse();

    int getGoalType();

    int getGoalValue();

    WorkoutProto$PHONE_FATMAX getIsFatmax();

    int getIsFatmaxValue();

    int getSportType();

    WorkoutProto$sportStrength getStrength();

    long getStrengthCourseId();

    int getTime();

    boolean hasCourse();

    boolean hasIsFatmax();

    boolean hasStrength();

    boolean hasStrengthCourseId();
}
