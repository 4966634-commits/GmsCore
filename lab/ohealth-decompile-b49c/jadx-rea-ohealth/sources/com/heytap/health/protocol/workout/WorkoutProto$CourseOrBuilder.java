package com.heytap.health.protocol.workout;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface WorkoutProto$CourseOrBuilder extends MessageLiteOrBuilder {
    WorkoutProto$CourseOperateAction getAction();

    int getActionValue();

    WorkoutProto$CourseContent getContent();

    int getProtocolVersion();

    WorkoutProto$CourseSummary getSummary();

    boolean hasContent();

    boolean hasSummary();
}
