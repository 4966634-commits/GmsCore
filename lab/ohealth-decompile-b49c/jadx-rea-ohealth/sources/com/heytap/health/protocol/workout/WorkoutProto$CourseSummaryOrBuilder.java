package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface WorkoutProto$CourseSummaryOrBuilder extends MessageLiteOrBuilder {
    String getCourseName();

    ByteString getCourseNameBytes();

    WorkoutProto$CourseSource getSource();

    int getSourceValue();

    int getUpdatedAt();

    long getUuid();
}
