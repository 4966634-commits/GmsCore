package com.heytap.health.protocol.workout;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface WorkoutProto$SyncCourseListOrBuilder extends MessageLiteOrBuilder {
    WorkoutProto$SyncAction getAction();

    int getActionValue();

    WorkoutProto$CourseSummary getCourseSummaries(int i);

    int getCourseSummariesCount();

    List<WorkoutProto$CourseSummary> getCourseSummariesList();

    WorkoutProto$CourseSource getMainSource();

    int getMainSourceValue();

    int getProtocolVersion();

    int getResultCode();

    boolean hasResultCode();
}
