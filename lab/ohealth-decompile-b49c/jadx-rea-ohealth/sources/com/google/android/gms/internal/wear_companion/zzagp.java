package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzagp implements zzjjy {
    TYPE_UNKNOWN(0),
    GET_STATUS(1),
    GET_SYSTEM_INFO(2),
    STOP(3),
    SYNC_TIME(4),
    GET_CONNECTION_INFO(5),
    HEARTBEAT_REQUEST(6);

    private static final zzjjz zzh = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzagn
    };
    private final int zzi;

    zzagp(int i) {
        this.zzi = i;
    }

    public static zzagp zzb(int i) {
        switch (i) {
            case 0:
                return TYPE_UNKNOWN;
            case 1:
                return GET_STATUS;
            case 2:
                return GET_SYSTEM_INFO;
            case 3:
                return STOP;
            case 4:
                return SYNC_TIME;
            case 5:
                return GET_CONNECTION_INFO;
            case 6:
                return HEARTBEAT_REQUEST;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzi;
    }
}
