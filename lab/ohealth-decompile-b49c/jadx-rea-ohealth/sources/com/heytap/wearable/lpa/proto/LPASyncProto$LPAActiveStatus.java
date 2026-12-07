package com.heytap.wearable.lpa.proto;

import com.google.protobuf.Internal;

/* loaded from: classes7.dex */
public enum LPASyncProto$LPAActiveStatus implements Internal.EnumLite {
    ACTIVE_UNDEFINE(0),
    ENABLE_STATUS(1),
    DISENABLE_STATUS(2),
    ENABLE_PROFILE_ING(3),
    UNRECOGNIZED(-1);

    public static final int ACTIVE_UNDEFINE_VALUE = 0;
    public static final int DISENABLE_STATUS_VALUE = 2;
    public static final int ENABLE_PROFILE_ING_VALUE = 3;
    public static final int ENABLE_STATUS_VALUE = 1;
    private static final Internal.EnumLiteMap<LPASyncProto$LPAActiveStatus> internalValueMap = new Internal.EnumLiteMap<LPASyncProto$LPAActiveStatus>() { // from class: com.heytap.wearable.lpa.proto.LPASyncProto$LPAActiveStatus.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LPASyncProto$LPAActiveStatus findValueByNumber(int i) {
            return LPASyncProto$LPAActiveStatus.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return LPASyncProto$LPAActiveStatus.forNumber(i) != null;
        }
    }

    LPASyncProto$LPAActiveStatus(int i) {
        this.value = i;
    }

    public static LPASyncProto$LPAActiveStatus forNumber(int i) {
        if (i == 0) {
            return ACTIVE_UNDEFINE;
        }
        if (i == 1) {
            return ENABLE_STATUS;
        }
        if (i == 2) {
            return DISENABLE_STATUS;
        }
        if (i != 3) {
            return null;
        }
        return ENABLE_PROFILE_ING;
    }

    public static Internal.EnumLiteMap<LPASyncProto$LPAActiveStatus> internalGetValueMap() {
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
    public static LPASyncProto$LPAActiveStatus valueOf(int i) {
        return forNumber(i);
    }
}
