package com.heytap.health.protocol.dm;

import com.google.protobuf.Internal;

/* loaded from: classes11.dex */
public enum DOProto$OOBE_JUMP_TYPE implements Internal.EnumLite {
    RESET(0),
    UNRECOGNIZED(-1);

    public static final int RESET_VALUE = 0;
    private static final Internal.EnumLiteMap<DOProto$OOBE_JUMP_TYPE> internalValueMap = new Internal.EnumLiteMap<DOProto$OOBE_JUMP_TYPE>() { // from class: com.heytap.health.protocol.dm.DOProto$OOBE_JUMP_TYPE.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DOProto$OOBE_JUMP_TYPE findValueByNumber(int i) {
            return DOProto$OOBE_JUMP_TYPE.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return DOProto$OOBE_JUMP_TYPE.forNumber(i) != null;
        }
    }

    DOProto$OOBE_JUMP_TYPE(int i) {
        this.value = i;
    }

    public static DOProto$OOBE_JUMP_TYPE forNumber(int i) {
        if (i != 0) {
            return null;
        }
        return RESET;
    }

    public static Internal.EnumLiteMap<DOProto$OOBE_JUMP_TYPE> internalGetValueMap() {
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
    public static DOProto$OOBE_JUMP_TYPE valueOf(int i) {
        return forNumber(i);
    }
}
