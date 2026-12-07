package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.Internal;

/* loaded from: classes7.dex */
public enum WNNProto$WNNCmdId implements Internal.EnumLite {
    CMD_ID_WNN_UNDEFINE(0),
    CMD_ID_WNN_NUMBER_QUERY(1),
    CMD_ID_WNN_NUMBER_QUERY_RESULT(2),
    CMD_ID_WNN_CALL_BLOCK_SYNC_SET(3),
    UNRECOGNIZED(-1);

    public static final int CMD_ID_WNN_CALL_BLOCK_SYNC_SET_VALUE = 3;
    public static final int CMD_ID_WNN_NUMBER_QUERY_RESULT_VALUE = 2;
    public static final int CMD_ID_WNN_NUMBER_QUERY_VALUE = 1;
    public static final int CMD_ID_WNN_UNDEFINE_VALUE = 0;
    private static final Internal.EnumLiteMap<WNNProto$WNNCmdId> internalValueMap = new Internal.EnumLiteMap<WNNProto$WNNCmdId>() { // from class: com.heytap.wearable.watchnetnumber.proto.WNNProto$WNNCmdId.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WNNProto$WNNCmdId findValueByNumber(int i) {
            return WNNProto$WNNCmdId.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return WNNProto$WNNCmdId.forNumber(i) != null;
        }
    }

    WNNProto$WNNCmdId(int i) {
        this.value = i;
    }

    public static WNNProto$WNNCmdId forNumber(int i) {
        if (i == 0) {
            return CMD_ID_WNN_UNDEFINE;
        }
        if (i == 1) {
            return CMD_ID_WNN_NUMBER_QUERY;
        }
        if (i == 2) {
            return CMD_ID_WNN_NUMBER_QUERY_RESULT;
        }
        if (i != 3) {
            return null;
        }
        return CMD_ID_WNN_CALL_BLOCK_SYNC_SET;
    }

    public static Internal.EnumLiteMap<WNNProto$WNNCmdId> internalGetValueMap() {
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
    public static WNNProto$WNNCmdId valueOf(int i) {
        return forNumber(i);
    }
}
