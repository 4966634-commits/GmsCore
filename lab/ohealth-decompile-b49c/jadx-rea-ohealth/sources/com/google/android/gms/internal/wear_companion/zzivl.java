package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzivl implements zzjjy {
    UNKNOWN(0),
    OOBE(1),
    MOBILE_NETWORK(2);

    private static final zzjjz zzd = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzivj
    };
    private final int zze;

    zzivl(int i) {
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
