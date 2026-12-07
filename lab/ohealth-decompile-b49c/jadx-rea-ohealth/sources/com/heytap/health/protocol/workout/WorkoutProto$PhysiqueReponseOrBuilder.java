package com.heytap.health.protocol.workout;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface WorkoutProto$PhysiqueReponseOrBuilder extends MessageLiteOrBuilder {
    WorkoutProto$PhysiqueAll getAllData();

    WorkoutProto$PhysiqueCourse getCourses(int i);

    int getCoursesCount();

    List<WorkoutProto$PhysiqueCourse> getCoursesList();

    WorkoutProto$ImproveType getImprove();

    WorkoutProto$PhysiqueSingle getSingleData(int i);

    int getSingleDataCount();

    List<WorkoutProto$PhysiqueSingle> getSingleDataList();

    boolean hasAllData();

    boolean hasImprove();
}
