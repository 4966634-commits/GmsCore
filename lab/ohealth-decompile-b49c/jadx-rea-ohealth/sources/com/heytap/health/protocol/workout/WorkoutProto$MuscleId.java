package com.heytap.health.protocol.workout;

import com.google.protobuf.Internal;

/* loaded from: classes11.dex */
public enum WorkoutProto$MuscleId implements Internal.EnumLite {
    MUSCLE_ID_NONE(0),
    MUSCLE_ID_DELTOID(1),
    MUSCLE_ID_TRAPEZIUS(2),
    MUSCLE_ID_ABDOMINIS(3),
    MUSCLE_ID_CALF(4),
    MUSCLE_ID_ERECTOR_SPINAE(5),
    MUSCLE_ID_ADDUCTOR(6),
    MUSCLE_ID_PECTORAL(7),
    MUSCLE_ID_GLUTE(8),
    MUSCLE_ID_BICEPS(9),
    MUSCLE_ID_TRICEPS(10),
    MUSCLE_ID_QUADRICEPS(11),
    MUSCLE_ID_LATISSIMUS(12),
    MUSCLE_ID_HAMSTRING(13),
    MUSCLE_ID_ARM(14),
    MUSCLE_ID_OBLIQUE(15),
    MUSCLE_ID_FOREARM(16),
    MUSCLE_ID_TIBIALIS(17),
    MUSCLE_ID_HIP_FLEXOR(18),
    MUSCLE_ID_ABDUCTOR(19),
    UNRECOGNIZED(-1);

    public static final int MUSCLE_ID_ABDOMINIS_VALUE = 3;
    public static final int MUSCLE_ID_ABDUCTOR_VALUE = 19;
    public static final int MUSCLE_ID_ADDUCTOR_VALUE = 6;
    public static final int MUSCLE_ID_ARM_VALUE = 14;
    public static final int MUSCLE_ID_BICEPS_VALUE = 9;
    public static final int MUSCLE_ID_CALF_VALUE = 4;
    public static final int MUSCLE_ID_DELTOID_VALUE = 1;
    public static final int MUSCLE_ID_ERECTOR_SPINAE_VALUE = 5;
    public static final int MUSCLE_ID_FOREARM_VALUE = 16;
    public static final int MUSCLE_ID_GLUTE_VALUE = 8;
    public static final int MUSCLE_ID_HAMSTRING_VALUE = 13;
    public static final int MUSCLE_ID_HIP_FLEXOR_VALUE = 18;
    public static final int MUSCLE_ID_LATISSIMUS_VALUE = 12;
    public static final int MUSCLE_ID_NONE_VALUE = 0;
    public static final int MUSCLE_ID_OBLIQUE_VALUE = 15;
    public static final int MUSCLE_ID_PECTORAL_VALUE = 7;
    public static final int MUSCLE_ID_QUADRICEPS_VALUE = 11;
    public static final int MUSCLE_ID_TIBIALIS_VALUE = 17;
    public static final int MUSCLE_ID_TRAPEZIUS_VALUE = 2;
    public static final int MUSCLE_ID_TRICEPS_VALUE = 10;
    private static final Internal.EnumLiteMap<WorkoutProto$MuscleId> internalValueMap = new Internal.EnumLiteMap<WorkoutProto$MuscleId>() { // from class: com.heytap.health.protocol.workout.WorkoutProto$MuscleId.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WorkoutProto$MuscleId findValueByNumber(int i) {
            return WorkoutProto$MuscleId.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return WorkoutProto$MuscleId.forNumber(i) != null;
        }
    }

    WorkoutProto$MuscleId(int i) {
        this.value = i;
    }

    public static WorkoutProto$MuscleId forNumber(int i) {
        switch (i) {
            case 0:
                return MUSCLE_ID_NONE;
            case 1:
                return MUSCLE_ID_DELTOID;
            case 2:
                return MUSCLE_ID_TRAPEZIUS;
            case 3:
                return MUSCLE_ID_ABDOMINIS;
            case 4:
                return MUSCLE_ID_CALF;
            case 5:
                return MUSCLE_ID_ERECTOR_SPINAE;
            case 6:
                return MUSCLE_ID_ADDUCTOR;
            case 7:
                return MUSCLE_ID_PECTORAL;
            case 8:
                return MUSCLE_ID_GLUTE;
            case 9:
                return MUSCLE_ID_BICEPS;
            case 10:
                return MUSCLE_ID_TRICEPS;
            case 11:
                return MUSCLE_ID_QUADRICEPS;
            case 12:
                return MUSCLE_ID_LATISSIMUS;
            case 13:
                return MUSCLE_ID_HAMSTRING;
            case 14:
                return MUSCLE_ID_ARM;
            case 15:
                return MUSCLE_ID_OBLIQUE;
            case 16:
                return MUSCLE_ID_FOREARM;
            case 17:
                return MUSCLE_ID_TIBIALIS;
            case 18:
                return MUSCLE_ID_HIP_FLEXOR;
            case 19:
                return MUSCLE_ID_ABDUCTOR;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<WorkoutProto$MuscleId> internalGetValueMap() {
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
    public static WorkoutProto$MuscleId valueOf(int i) {
        return forNumber(i);
    }
}
