package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzfy implements zzjjy {
    DIRECTION_UNKNOWN(-1),
    DIRECTION_INCOMING(0),
    DIRECTION_OUTGOING(1);

    private static final zzjjz zzd = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzfw
    };
    private final int zze;

    zzfy(int i) {
        this.zze = i;
    }

    public static zzfy zzb(int i) {
        if (i == -1) {
            return DIRECTION_UNKNOWN;
        }
        if (i == 0) {
            return DIRECTION_INCOMING;
        }
        if (i != 1) {
            return null;
        }
        return DIRECTION_OUTGOING;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zze);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zze;
    }
}
