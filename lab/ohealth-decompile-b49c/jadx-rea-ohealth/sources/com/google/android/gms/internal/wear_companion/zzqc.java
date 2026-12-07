package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzqc implements zzjjy {
    STATUS_UNKNOWN(0),
    STATUS_ENABLED(1),
    STATUS_DISABLED(2),
    UNRECOGNIZED(-1);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzqb
    };
    private final int zzf;

    zzqc(int i) {
        this.zzf = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzf;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
