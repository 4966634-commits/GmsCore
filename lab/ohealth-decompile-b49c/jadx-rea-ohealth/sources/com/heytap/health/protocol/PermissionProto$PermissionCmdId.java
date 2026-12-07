package com.heytap.health.protocol;

import com.google.protobuf.Internal;

/* loaded from: classes11.dex */
public enum PermissionProto$PermissionCmdId implements Internal.EnumLite {
    CID_PERMISSION_UNDEFINE(0),
    CID_PERMISSION(100),
    UNRECOGNIZED(-1);

    public static final int CID_PERMISSION_UNDEFINE_VALUE = 0;
    public static final int CID_PERMISSION_VALUE = 100;
    private static final Internal.EnumLiteMap<PermissionProto$PermissionCmdId> internalValueMap = new Internal.EnumLiteMap<PermissionProto$PermissionCmdId>() { // from class: com.heytap.health.protocol.PermissionProto$PermissionCmdId.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PermissionProto$PermissionCmdId findValueByNumber(int i) {
            return PermissionProto$PermissionCmdId.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return PermissionProto$PermissionCmdId.forNumber(i) != null;
        }
    }

    PermissionProto$PermissionCmdId(int i) {
        this.value = i;
    }

    public static PermissionProto$PermissionCmdId forNumber(int i) {
        if (i == 0) {
            return CID_PERMISSION_UNDEFINE;
        }
        if (i != 100) {
            return null;
        }
        return CID_PERMISSION;
    }

    public static Internal.EnumLiteMap<PermissionProto$PermissionCmdId> internalGetValueMap() {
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
    public static PermissionProto$PermissionCmdId valueOf(int i) {
        return forNumber(i);
    }
}
