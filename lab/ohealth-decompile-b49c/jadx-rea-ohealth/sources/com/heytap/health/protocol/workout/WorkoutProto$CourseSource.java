package com.heytap.health.protocol.workout;

import com.google.protobuf.Internal;

/* loaded from: classes11.dex */
public enum WorkoutProto$CourseSource implements Internal.EnumLite {
    COURSE_SOURCE_STRENGTH(0),
    COURSE_SOURCE_BUILTIN(1),
    COURSE_SOURCE_AI_PLAN(2),
    UNRECOGNIZED(-1);

    public static final int COURSE_SOURCE_AI_PLAN_VALUE = 2;
    public static final int COURSE_SOURCE_BUILTIN_VALUE = 1;
    public static final int COURSE_SOURCE_STRENGTH_VALUE = 0;
    private static final Internal.EnumLiteMap<WorkoutProto$CourseSource> internalValueMap = new Internal.EnumLiteMap<WorkoutProto$CourseSource>() { // from class: com.heytap.health.protocol.workout.WorkoutProto$CourseSource.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WorkoutProto$CourseSource findValueByNumber(int i) {
            return WorkoutProto$CourseSource.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return WorkoutProto$CourseSource.forNumber(i) != null;
        }
    }

    WorkoutProto$CourseSource(int i) {
        this.value = i;
    }

    public static WorkoutProto$CourseSource forNumber(int i) {
        if (i == 0) {
            return COURSE_SOURCE_STRENGTH;
        }
        if (i == 1) {
            return COURSE_SOURCE_BUILTIN;
        }
        if (i != 2) {
            return null;
        }
        return COURSE_SOURCE_AI_PLAN;
    }

    public static Internal.EnumLiteMap<WorkoutProto$CourseSource> internalGetValueMap() {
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
    public static WorkoutProto$CourseSource valueOf(int i) {
        return forNumber(i);
    }
}
