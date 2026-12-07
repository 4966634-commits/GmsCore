package com.heytap.health.protocol.workout;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface WorkoutProto$CourseOperateResponseOrBuilder extends MessageLiteOrBuilder {
    int getProtocolVersion();

    int getResponse();

    WorkoutProto$CourseSummary getSummary();

    boolean hasSummary();
}
