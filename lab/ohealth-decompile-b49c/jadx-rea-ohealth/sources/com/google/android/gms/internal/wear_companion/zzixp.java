package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzixp implements zzjjy {
    NETWORK_FAILURE_UNKNOWN(0),
    NETWORK_FAILURE_OTHER(1),
    NETWORK_UNREACHABLE(2);

    private static final zzjjz zzd = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzixn
    };
    private final int zze;

    zzixp(int i) {
        this.zze = i;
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
