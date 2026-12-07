package com.heytap.wearable.lpa.proto;

import com.google.protobuf.Internal;

/* loaded from: classes7.dex */
public enum LPASyncProto$LPACommandId implements Internal.EnumLite {
    COMMANDID_UNDEFINE(0),
    GET_PROFILES(1),
    ADD_PROFILE(2),
    SET_EUICC_ENABLE(3),
    DELETE_PROFILE(4),
    ACTIVE_REPORTING_STATUS(5),
    RESET_EUICC(6),
    UNRECOGNIZED(-1);

    public static final int ACTIVE_REPORTING_STATUS_VALUE = 5;
    public static final int ADD_PROFILE_VALUE = 2;
    public static final int COMMANDID_UNDEFINE_VALUE = 0;
    public static final int DELETE_PROFILE_VALUE = 4;
    public static final int GET_PROFILES_VALUE = 1;
    public static final int RESET_EUICC_VALUE = 6;
    public static final int SET_EUICC_ENABLE_VALUE = 3;
    private static final Internal.EnumLiteMap<LPASyncProto$LPACommandId> internalValueMap = new Internal.EnumLiteMap<LPASyncProto$LPACommandId>() { // from class: com.heytap.wearable.lpa.proto.LPASyncProto$LPACommandId.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LPASyncProto$LPACommandId findValueByNumber(int i) {
            return LPASyncProto$LPACommandId.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return LPASyncProto$LPACommandId.forNumber(i) != null;
        }
    }

    LPASyncProto$LPACommandId(int i) {
        this.value = i;
    }

    public static LPASyncProto$LPACommandId forNumber(int i) {
        switch (i) {
            case 0:
                return COMMANDID_UNDEFINE;
            case 1:
                return GET_PROFILES;
            case 2:
                return ADD_PROFILE;
            case 3:
                return SET_EUICC_ENABLE;
            case 4:
                return DELETE_PROFILE;
            case 5:
                return ACTIVE_REPORTING_STATUS;
            case 6:
                return RESET_EUICC;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<LPASyncProto$LPACommandId> internalGetValueMap() {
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
    public static LPASyncProto$LPACommandId valueOf(int i) {
        return forNumber(i);
    }
}
