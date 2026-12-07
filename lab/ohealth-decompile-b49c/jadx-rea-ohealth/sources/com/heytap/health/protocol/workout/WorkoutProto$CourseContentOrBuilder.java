package com.heytap.health.protocol.workout;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface WorkoutProto$CourseContentOrBuilder extends MessageLiteOrBuilder {
    WorkoutProto$CourseBaseInfo getBaseInfo();

    WorkoutProto$CourseActionGroup getGroups(int i);

    int getGroupsCount();

    List<WorkoutProto$CourseActionGroup> getGroupsList();

    boolean hasBaseInfo();
}
