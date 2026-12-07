package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzaja implements zzjjy {
    UNKNOWN(0),
    STANDALONE(1),
    TETHERED(2),
    RESTRICTED(3);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzaiy
    };
    private final int zzf;

    zzaja(int i) {
        this.zzf = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzf;
    }
}
