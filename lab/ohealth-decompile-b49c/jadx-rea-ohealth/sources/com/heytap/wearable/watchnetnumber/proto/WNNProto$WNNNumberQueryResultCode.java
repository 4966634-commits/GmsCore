package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.Internal;

/* loaded from: classes7.dex */
public enum WNNProto$WNNNumberQueryResultCode implements Internal.EnumLite {
    WNN_NONE(0),
    WNN_SUCCESS(1),
    WNN_ERROR(2),
    UNRECOGNIZED(-1);

    public static final int WNN_ERROR_VALUE = 2;
    public static final int WNN_NONE_VALUE = 0;
    public static final int WNN_SUCCESS_VALUE = 1;
    private static final Internal.EnumLiteMap<WNNProto$WNNNumberQueryResultCode> internalValueMap = new Internal.EnumLiteMap<WNNProto$WNNNumberQueryResultCode>() { // from class: com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNNumberQueryResultCode.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WNNProto$WNNNumberQueryResultCode findValueByNumber(int i) {
            return WNNProto$WNNNumberQueryResultCode.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return WNNProto$WNNNumberQueryResultCode.forNumber(i) != null;
        }
    }

    WNNProto$WNNNumberQueryResultCode(int i) {
        this.value = i;
    }

    public static WNNProto$WNNNumberQueryResultCode forNumber(int i) {
        if (i == 0) {
            return WNN_NONE;
        }
        if (i == 1) {
            return WNN_SUCCESS;
        }
        if (i != 2) {
            return null;
        }
        return WNN_ERROR;
    }

    public static Internal.EnumLiteMap<WNNProto$WNNNumberQueryResultCode> internalGetValueMap() {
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
    public static WNNProto$WNNNumberQueryResultCode valueOf(int i) {
        return forNumber(i);
    }
}
