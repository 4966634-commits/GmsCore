package com.heytap.wearable.lpa.proto;

import com.google.protobuf.Internal;

/* loaded from: classes7.dex */
public enum LPASyncProto$LPANetworkStatus implements Internal.EnumLite {
    LPA_NETWORK_UNDEFINE(0),
    LPA_NETWORK_CONNECTED(1),
    LPA_NETWORK_DISCONNECTED(2),
    UNRECOGNIZED(-1);

    public static final int LPA_NETWORK_CONNECTED_VALUE = 1;
    public static final int LPA_NETWORK_DISCONNECTED_VALUE = 2;
    public static final int LPA_NETWORK_UNDEFINE_VALUE = 0;
    private static final Internal.EnumLiteMap<LPASyncProto$LPANetworkStatus> internalValueMap = new Internal.EnumLiteMap<LPASyncProto$LPANetworkStatus>() { // from class: com.heytap.wearable.lpa.proto.LPASyncProto$LPANetworkStatus.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LPASyncProto$LPANetworkStatus findValueByNumber(int i) {
            return LPASyncProto$LPANetworkStatus.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return LPASyncProto$LPANetworkStatus.forNumber(i) != null;
        }
    }

    LPASyncProto$LPANetworkStatus(int i) {
        this.value = i;
    }

    public static LPASyncProto$LPANetworkStatus forNumber(int i) {
        if (i == 0) {
            return LPA_NETWORK_UNDEFINE;
        }
        if (i == 1) {
            return LPA_NETWORK_CONNECTED;
        }
        if (i != 2) {
            return null;
        }
        return LPA_NETWORK_DISCONNECTED;
    }

    public static Internal.EnumLiteMap<LPASyncProto$LPANetworkStatus> internalGetValueMap() {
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
    public static LPASyncProto$LPANetworkStatus valueOf(int i) {
        return forNumber(i);
    }
}
