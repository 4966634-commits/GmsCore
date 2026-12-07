package com.heytap.health.voiceassistant.proto;

import com.google.protobuf.Internal;

/* loaded from: classes10.dex */
public enum VAProto$SessionOpenStatus implements Internal.EnumLite {
    SESSION_STATUS_OK(0),
    SESSION_STATUS_NO_NET(-1),
    SESSION_STATUS_NO_NET_PERMISSION(-2),
    SESSION_STATUS_HEAR_BEAT_ERROR(-3),
    SESSION_STATUS_ENGINE_INIT_FAIL(-4),
    SESSION_STATUS_OTHER_ERROR(-99),
    UNRECOGNIZED(-1);

    public static final int SESSION_STATUS_ENGINE_INIT_FAIL_VALUE = -4;
    public static final int SESSION_STATUS_HEAR_BEAT_ERROR_VALUE = -3;
    public static final int SESSION_STATUS_NO_NET_PERMISSION_VALUE = -2;
    public static final int SESSION_STATUS_NO_NET_VALUE = -1;
    public static final int SESSION_STATUS_OK_VALUE = 0;
    public static final int SESSION_STATUS_OTHER_ERROR_VALUE = -99;
    private static final Internal.EnumLiteMap<VAProto$SessionOpenStatus> internalValueMap = new Internal.EnumLiteMap<VAProto$SessionOpenStatus>() { // from class: com.heytap.health.voiceassistant.proto.VAProto$SessionOpenStatus.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VAProto$SessionOpenStatus findValueByNumber(int i) {
            return VAProto$SessionOpenStatus.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return VAProto$SessionOpenStatus.forNumber(i) != null;
        }
    }

    VAProto$SessionOpenStatus(int i) {
        this.value = i;
    }

    public static VAProto$SessionOpenStatus forNumber(int i) {
        if (i == -99) {
            return SESSION_STATUS_OTHER_ERROR;
        }
        if (i == -4) {
            return SESSION_STATUS_ENGINE_INIT_FAIL;
        }
        if (i == -3) {
            return SESSION_STATUS_HEAR_BEAT_ERROR;
        }
        if (i == -2) {
            return SESSION_STATUS_NO_NET_PERMISSION;
        }
        if (i == -1) {
            return SESSION_STATUS_NO_NET;
        }
        if (i != 0) {
            return null;
        }
        return SESSION_STATUS_OK;
    }

    public static Internal.EnumLiteMap<VAProto$SessionOpenStatus> internalGetValueMap() {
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
    public static VAProto$SessionOpenStatus valueOf(int i) {
        return forNumber(i);
    }
}
