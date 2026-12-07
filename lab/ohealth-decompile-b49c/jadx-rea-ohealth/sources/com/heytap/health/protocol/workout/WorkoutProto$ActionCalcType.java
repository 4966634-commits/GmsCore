package com.heytap.health.protocol.workout;

import com.google.protobuf.Internal;

/* loaded from: classes11.dex */
public enum WorkoutProto$ActionCalcType implements Internal.EnumLite {
    ACTION_CALC_TYPE_UNSPECIFIED(0),
    ACTION_CALC_TYPE_REPETITION(1),
    ACTION_CALC_TYPE_DURATION(2),
    UNRECOGNIZED(-1);

    public static final int ACTION_CALC_TYPE_DURATION_VALUE = 2;
    public static final int ACTION_CALC_TYPE_REPETITION_VALUE = 1;
    public static final int ACTION_CALC_TYPE_UNSPECIFIED_VALUE = 0;
    private static final Internal.EnumLiteMap<WorkoutProto$ActionCalcType> internalValueMap = new Internal.EnumLiteMap<WorkoutProto$ActionCalcType>() { // from class: com.heytap.health.protocol.workout.WorkoutProto$ActionCalcType.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WorkoutProto$ActionCalcType findValueByNumber(int i) {
            return WorkoutProto$ActionCalcType.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return WorkoutProto$ActionCalcType.forNumber(i) != null;
        }
    }

    WorkoutProto$ActionCalcType(int i) {
        this.value = i;
    }

    public static WorkoutProto$ActionCalcType forNumber(int i) {
        if (i == 0) {
            return ACTION_CALC_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return ACTION_CALC_TYPE_REPETITION;
        }
        if (i != 2) {
            return null;
        }
        return ACTION_CALC_TYPE_DURATION;
    }

    public static Internal.EnumLiteMap<WorkoutProto$ActionCalcType> internalGetValueMap() {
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
    public static WorkoutProto$ActionCalcType valueOf(int i) {
        return forNumber(i);
    }
}
