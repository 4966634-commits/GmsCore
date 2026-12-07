package com.heytap.health.protocol.workout;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface WorkoutProto$CourseActionGroupOrBuilder extends MessageLiteOrBuilder {
    int getActionId();

    WorkoutProto$CourseAction getActions(int i);

    int getActionsCount();

    List<WorkoutProto$CourseAction> getActionsList();

    String getGroupName();

    ByteString getGroupNameBytes();

    boolean hasActionId();

    boolean hasGroupName();
}
