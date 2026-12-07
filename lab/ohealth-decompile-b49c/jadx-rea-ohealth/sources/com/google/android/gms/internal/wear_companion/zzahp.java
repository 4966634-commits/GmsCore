package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzahp implements zzjjy {
    TYPE_UNKNOWN(0),
    STARTED(1),
    STOPPED(2),
    OPTIN_UPDATED(3),
    UNKNOWN_COMMAND(4),
    UNSUPPORTED_COMMAND(5),
    HEARTBEAT_RESPONSE(6);

    private static final zzjjz zzh = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzahn
    };
    private final int zzi;

    zzahp(int i) {
        this.zzi = i;
    }

    public static zzahp zzb(int i) {
        switch (i) {
            case 0:
                return TYPE_UNKNOWN;
            case 1:
                return STARTED;
            case 2:
                return STOPPED;
            case 3:
                return OPTIN_UPDATED;
            case 4:
                return UNKNOWN_COMMAND;
            case 5:
                return UNSUPPORTED_COMMAND;
            case 6:
                return HEARTBEAT_RESPONSE;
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
