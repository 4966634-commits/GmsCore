package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface WorkoutProto$CourseBaseInfoOrBuilder extends MessageLiteOrBuilder {
    int getActionCount();

    int getActionType();

    String getCourseOtherTag();

    ByteString getCourseOtherTagBytes();

    int getCourseTime();

    int getMaxStrengthKg();

    long getPlanId();

    WorkoutProto$MuscleId getPrimaryMuscles(int i);

    int getPrimaryMusclesCount();

    List<WorkoutProto$MuscleId> getPrimaryMusclesList();

    int getPrimaryMusclesValue(int i);

    List<Integer> getPrimaryMusclesValueList();

    WorkoutProto$MuscleId getSecondaryMuscles(int i);

    int getSecondaryMusclesCount();

    List<WorkoutProto$MuscleId> getSecondaryMusclesList();

    int getSecondaryMusclesValue(int i);

    List<Integer> getSecondaryMusclesValueList();

    int getStrengthLevel();

    long getTrainingId();

    boolean hasPlanId();

    boolean hasTrainingId();
}
