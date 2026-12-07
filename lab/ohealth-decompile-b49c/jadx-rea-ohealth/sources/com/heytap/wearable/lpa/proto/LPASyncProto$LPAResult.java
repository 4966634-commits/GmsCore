package com.heytap.wearable.lpa.proto;

import com.google.protobuf.Internal;

/* loaded from: classes7.dex */
public enum LPASyncProto$LPAResult implements Internal.EnumLite {
    RESULT_UNDEFINE(0),
    SUCCESS(1),
    FAILURE(2),
    NETWORK_ERROR(3),
    DOWNLOAD_BUSY(4),
    UNRECOGNIZED(-1);

    public static final int DOWNLOAD_BUSY_VALUE = 4;
    public static final int FAILURE_VALUE = 2;
    public static final int NETWORK_ERROR_VALUE = 3;
    public static final int RESULT_UNDEFINE_VALUE = 0;
    public static final int SUCCESS_VALUE = 1;
    private static final Internal.EnumLiteMap<LPASyncProto$LPAResult> internalValueMap = new Internal.EnumLiteMap<LPASyncProto$LPAResult>() { // from class: com.heytap.wearable.lpa.proto.LPASyncProto$LPAResult.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LPASyncProto$LPAResult findValueByNumber(int i) {
            return LPASyncProto$LPAResult.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return LPASyncProto$LPAResult.forNumber(i) != null;
        }
    }

    LPASyncProto$LPAResult(int i) {
        this.value = i;
    }

    public static LPASyncProto$LPAResult forNumber(int i) {
        if (i == 0) {
            return RESULT_UNDEFINE;
        }
        if (i == 1) {
            return SUCCESS;
        }
        if (i == 2) {
            return FAILURE;
        }
        if (i == 3) {
            return NETWORK_ERROR;
        }
        if (i != 4) {
            return null;
        }
        return DOWNLOAD_BUSY;
    }

    public static Internal.EnumLiteMap<LPASyncProto$LPAResult> internalGetValueMap() {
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
    public static LPASyncProto$LPAResult valueOf(int i) {
        return forNumber(i);
    }
}
