package com.heytap.health.protocol.workout;

import com.google.protobuf.Internal;

/* loaded from: classes11.dex */
public enum WorkoutProto$SyncAction implements Internal.EnumLite {
    SYNC_ACTION_UNSPECIFIED(0),
    SYNC_ACTION_SYNC(1),
    SYNC_ACTION_RESPONSE(2),
    UNRECOGNIZED(-1);

    public static final int SYNC_ACTION_RESPONSE_VALUE = 2;
    public static final int SYNC_ACTION_SYNC_VALUE = 1;
    public static final int SYNC_ACTION_UNSPECIFIED_VALUE = 0;
    private static final Internal.EnumLiteMap<WorkoutProto$SyncAction> internalValueMap = new Internal.EnumLiteMap<WorkoutProto$SyncAction>() { // from class: com.heytap.health.protocol.workout.WorkoutProto$SyncAction.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WorkoutProto$SyncAction findValueByNumber(int i) {
            return WorkoutProto$SyncAction.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return WorkoutProto$SyncAction.forNumber(i) != null;
        }
    }

    WorkoutProto$SyncAction(int i) {
        this.value = i;
    }

    public static WorkoutProto$SyncAction forNumber(int i) {
        if (i == 0) {
            return SYNC_ACTION_UNSPECIFIED;
        }
        if (i == 1) {
            return SYNC_ACTION_SYNC;
        }
        if (i != 2) {
            return null;
        }
        return SYNC_ACTION_RESPONSE;
    }

    public static Internal.EnumLiteMap<WorkoutProto$SyncAction> internalGetValueMap() {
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
    public static WorkoutProto$SyncAction valueOf(int i) {
        return forNumber(i);
    }
}
