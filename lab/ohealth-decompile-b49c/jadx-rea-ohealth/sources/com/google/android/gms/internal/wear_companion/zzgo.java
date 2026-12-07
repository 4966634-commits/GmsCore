package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzgo implements zzjjy {
    DISCONNECT_CODE_UNKNOWN(0),
    DISCONNECT_CODE_ERROR(1),
    DISCONNECT_CODE_LOCAL(2),
    DISCONNECT_CODE_REMOTE(3),
    DISCONNECT_CODE_CANCELED(4),
    DISCONNECT_CODE_MISSED(5),
    DISCONNECT_CODE_REJECTED(6),
    DISCONNECT_CODE_BUSY(7),
    DISCONNECT_CODE_RESTRICTED(8),
    DISCONNECT_CODE_OTHER(9),
    DISCONNECT_CODE_CONNECTION_MANAGER_NOT_SUPPORTED(10),
    DISCONNECT_CODE_ANSWERED_ELSEWHERE(11),
    DISCONNECT_CODE_CALL_PULLED(12);

    private static final zzjjz zzn = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzgm
    };
    private final int zzo;

    zzgo(int i) {
        this.zzo = i;
    }

    public static zzgo zzb(int i) {
        switch (i) {
            case 0:
                return DISCONNECT_CODE_UNKNOWN;
            case 1:
                return DISCONNECT_CODE_ERROR;
            case 2:
                return DISCONNECT_CODE_LOCAL;
            case 3:
                return DISCONNECT_CODE_REMOTE;
            case 4:
                return DISCONNECT_CODE_CANCELED;
            case 5:
                return DISCONNECT_CODE_MISSED;
            case 6:
                return DISCONNECT_CODE_REJECTED;
            case 7:
                return DISCONNECT_CODE_BUSY;
            case 8:
                return DISCONNECT_CODE_RESTRICTED;
            case 9:
                return DISCONNECT_CODE_OTHER;
            case 10:
                return DISCONNECT_CODE_CONNECTION_MANAGER_NOT_SUPPORTED;
            case 11:
                return DISCONNECT_CODE_ANSWERED_ELSEWHERE;
            case 12:
                return DISCONNECT_CODE_CALL_PULLED;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzo);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzo;
    }
}
