package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.Internal;

/* loaded from: classes7.dex */
public enum WNNProto$WNNCallBlockThreshold implements Internal.EnumLite {
    HIGH(0),
    MEDIUM(1),
    LOW(2),
    UNRECOGNIZED(-1);

    public static final int HIGH_VALUE = 0;
    public static final int LOW_VALUE = 2;
    public static final int MEDIUM_VALUE = 1;
    private static final Internal.EnumLiteMap<WNNProto$WNNCallBlockThreshold> internalValueMap = new Internal.EnumLiteMap<WNNProto$WNNCallBlockThreshold>() { // from class: com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCallBlockThreshold.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WNNProto$WNNCallBlockThreshold findValueByNumber(int i) {
            return WNNProto$WNNCallBlockThreshold.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return WNNProto$WNNCallBlockThreshold.forNumber(i) != null;
        }
    }

    WNNProto$WNNCallBlockThreshold(int i) {
        this.value = i;
    }

    public static WNNProto$WNNCallBlockThreshold forNumber(int i) {
        if (i == 0) {
            return HIGH;
        }
        if (i == 1) {
            return MEDIUM;
        }
        if (i != 2) {
            return null;
        }
        return LOW;
    }

    public static Internal.EnumLiteMap<WNNProto$WNNCallBlockThreshold> internalGetValueMap() {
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
    public static WNNProto$WNNCallBlockThreshold valueOf(int i) {
        return forNumber(i);
    }
}
