package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.Internal;

/* loaded from: classes7.dex */
public enum WNNProto$WNNServiceId implements Internal.EnumLite {
    SERVICE_ID_WNN_UNDEFINE(0),
    SERVICE_ID_WNN(16),
    UNRECOGNIZED(-1);

    public static final int SERVICE_ID_WNN_UNDEFINE_VALUE = 0;
    public static final int SERVICE_ID_WNN_VALUE = 16;
    private static final Internal.EnumLiteMap<WNNProto$WNNServiceId> internalValueMap = new Internal.EnumLiteMap<WNNProto$WNNServiceId>() { // from class: com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNServiceId.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WNNProto$WNNServiceId findValueByNumber(int i) {
            return WNNProto$WNNServiceId.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return WNNProto$WNNServiceId.forNumber(i) != null;
        }
    }

    WNNProto$WNNServiceId(int i) {
        this.value = i;
    }

    public static WNNProto$WNNServiceId forNumber(int i) {
        if (i == 0) {
            return SERVICE_ID_WNN_UNDEFINE;
        }
        if (i != 16) {
            return null;
        }
        return SERVICE_ID_WNN;
    }

    public static Internal.EnumLiteMap<WNNProto$WNNServiceId> internalGetValueMap() {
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
    public static WNNProto$WNNServiceId valueOf(int i) {
        return forNumber(i);
    }
}
