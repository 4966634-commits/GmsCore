package com.heytap.health.protocol.workout;

import com.google.protobuf.Internal;

/* loaded from: classes11.dex */
public enum WorkoutProto$StrengthPrSyncAction implements Internal.EnumLite {
    STRENGTH_PR_SYNC_ACTION_UNSPECIFIED(0),
    STRENGTH_PR_SYNC_ACTION_NOTIFY(1),
    STRENGTH_PR_SYNC_ACTION_NOTIFY_RES(2),
    STRENGTH_PR_SYNC_ACTION_REQUEST(3),
    STRENGTH_PR_SYNC_ACTION_RESPONSE(4),
    UNRECOGNIZED(-1);

    public static final int STRENGTH_PR_SYNC_ACTION_NOTIFY_RES_VALUE = 2;
    public static final int STRENGTH_PR_SYNC_ACTION_NOTIFY_VALUE = 1;
    public static final int STRENGTH_PR_SYNC_ACTION_REQUEST_VALUE = 3;
    public static final int STRENGTH_PR_SYNC_ACTION_RESPONSE_VALUE = 4;
    public static final int STRENGTH_PR_SYNC_ACTION_UNSPECIFIED_VALUE = 0;
    private static final Internal.EnumLiteMap<WorkoutProto$StrengthPrSyncAction> internalValueMap = new Internal.EnumLiteMap<WorkoutProto$StrengthPrSyncAction>() { // from class: com.heytap.health.protocol.workout.WorkoutProto$StrengthPrSyncAction.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WorkoutProto$StrengthPrSyncAction findValueByNumber(int i) {
            return WorkoutProto$StrengthPrSyncAction.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return WorkoutProto$StrengthPrSyncAction.forNumber(i) != null;
        }
    }

    WorkoutProto$StrengthPrSyncAction(int i) {
        this.value = i;
    }

    public static WorkoutProto$StrengthPrSyncAction forNumber(int i) {
        if (i == 0) {
            return STRENGTH_PR_SYNC_ACTION_UNSPECIFIED;
        }
        if (i == 1) {
            return STRENGTH_PR_SYNC_ACTION_NOTIFY;
        }
        if (i == 2) {
            return STRENGTH_PR_SYNC_ACTION_NOTIFY_RES;
        }
        if (i == 3) {
            return STRENGTH_PR_SYNC_ACTION_REQUEST;
        }
        if (i != 4) {
            return null;
        }
        return STRENGTH_PR_SYNC_ACTION_RESPONSE;
    }

    public static Internal.EnumLiteMap<WorkoutProto$StrengthPrSyncAction> internalGetValueMap() {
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
    public static WorkoutProto$StrengthPrSyncAction valueOf(int i) {
        return forNumber(i);
    }
}
