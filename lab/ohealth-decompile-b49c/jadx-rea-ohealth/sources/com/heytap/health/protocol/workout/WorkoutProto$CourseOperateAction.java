package com.heytap.health.protocol.workout;

import com.google.protobuf.Internal;

/* loaded from: classes11.dex */
public enum WorkoutProto$CourseOperateAction implements Internal.EnumLite {
    COURSE_OPERATE_ACTION_UNSPECIFIED(0),
    COURSE_OPERATE_ACTION_ADD(1),
    COURSE_OPERATE_ACTION_UPDATE(2),
    COURSE_OPERATE_ACTION_DELETE(3),
    UNRECOGNIZED(-1);

    public static final int COURSE_OPERATE_ACTION_ADD_VALUE = 1;
    public static final int COURSE_OPERATE_ACTION_DELETE_VALUE = 3;
    public static final int COURSE_OPERATE_ACTION_UNSPECIFIED_VALUE = 0;
    public static final int COURSE_OPERATE_ACTION_UPDATE_VALUE = 2;
    private static final Internal.EnumLiteMap<WorkoutProto$CourseOperateAction> internalValueMap = new Internal.EnumLiteMap<WorkoutProto$CourseOperateAction>() { // from class: com.heytap.health.protocol.workout.WorkoutProto$CourseOperateAction.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WorkoutProto$CourseOperateAction findValueByNumber(int i) {
            return WorkoutProto$CourseOperateAction.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return WorkoutProto$CourseOperateAction.forNumber(i) != null;
        }
    }

    WorkoutProto$CourseOperateAction(int i) {
        this.value = i;
    }

    public static WorkoutProto$CourseOperateAction forNumber(int i) {
        if (i == 0) {
            return COURSE_OPERATE_ACTION_UNSPECIFIED;
        }
        if (i == 1) {
            return COURSE_OPERATE_ACTION_ADD;
        }
        if (i == 2) {
            return COURSE_OPERATE_ACTION_UPDATE;
        }
        if (i != 3) {
            return null;
        }
        return COURSE_OPERATE_ACTION_DELETE;
    }

    public static Internal.EnumLiteMap<WorkoutProto$CourseOperateAction> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.a;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static WorkoutProto$CourseOperateAction valueOf(int i) {
        return forNumber(i);
    }
}
