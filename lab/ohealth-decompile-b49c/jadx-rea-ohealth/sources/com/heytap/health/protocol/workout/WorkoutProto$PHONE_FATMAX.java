package com.heytap.health.protocol.workout;

import com.google.protobuf.Internal;

/* loaded from: classes11.dex */
public enum WorkoutProto$PHONE_FATMAX implements Internal.EnumLite {
    MODE_NULL(0),
    MODE_NORMAL(1),
    MODE_FATMAX(2),
    UNRECOGNIZED(-1);

    public static final int MODE_FATMAX_VALUE = 2;
    public static final int MODE_NORMAL_VALUE = 1;
    public static final int MODE_NULL_VALUE = 0;
    private static final Internal.EnumLiteMap<WorkoutProto$PHONE_FATMAX> internalValueMap = new Internal.EnumLiteMap<WorkoutProto$PHONE_FATMAX>() { // from class: com.heytap.health.protocol.workout.WorkoutProto$PHONE_FATMAX.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WorkoutProto$PHONE_FATMAX findValueByNumber(int i) {
            return WorkoutProto$PHONE_FATMAX.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return WorkoutProto$PHONE_FATMAX.forNumber(i) != null;
        }
    }

    WorkoutProto$PHONE_FATMAX(int i) {
        this.value = i;
    }

    public static WorkoutProto$PHONE_FATMAX forNumber(int i) {
        if (i == 0) {
            return MODE_NULL;
        }
        if (i == 1) {
            return MODE_NORMAL;
        }
        if (i != 2) {
            return null;
        }
        return MODE_FATMAX;
    }

    public static Internal.EnumLiteMap<WorkoutProto$PHONE_FATMAX> internalGetValueMap() {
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
    public static WorkoutProto$PHONE_FATMAX valueOf(int i) {
        return forNumber(i);
    }
}
