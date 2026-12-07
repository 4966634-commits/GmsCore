package com.heytap.health.protocol;

import com.google.protobuf.Internal;

/* loaded from: classes11.dex */
public enum PermissionProto$PermissionServiceId implements Internal.EnumLite {
    SID_PERMISSION_UNDEFINE(0),
    SID_PERMISSION(1),
    UNRECOGNIZED(-1);

    public static final int SID_PERMISSION_UNDEFINE_VALUE = 0;
    public static final int SID_PERMISSION_VALUE = 1;
    private static final Internal.EnumLiteMap<PermissionProto$PermissionServiceId> internalValueMap = new Internal.EnumLiteMap<PermissionProto$PermissionServiceId>() { // from class: com.heytap.health.protocol.PermissionProto$PermissionServiceId.a
        @Override // com.google.protobuf.Internal.EnumLiteMap
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PermissionProto$PermissionServiceId findValueByNumber(int i) {
            return PermissionProto$PermissionServiceId.forNumber(i);
        }
    };
    private final int value;

    public static final class b implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier a = new b();

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return PermissionProto$PermissionServiceId.forNumber(i) != null;
        }
    }

    PermissionProto$PermissionServiceId(int i) {
        this.value = i;
    }

    public static PermissionProto$PermissionServiceId forNumber(int i) {
        if (i == 0) {
            return SID_PERMISSION_UNDEFINE;
        }
        if (i != 1) {
            return null;
        }
        return SID_PERMISSION;
    }

    public static Internal.EnumLiteMap<PermissionProto$PermissionServiceId> internalGetValueMap() {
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
    public static PermissionProto$PermissionServiceId valueOf(int i) {
        return forNumber(i);
    }
}
