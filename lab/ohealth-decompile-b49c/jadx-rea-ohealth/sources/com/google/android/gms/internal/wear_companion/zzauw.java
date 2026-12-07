package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzauw implements zzjjy {
    UNKNOWN(0),
    SUCCESS(1),
    FAILURE(2),
    UNRECOGNIZED(-1);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzauv
    };
    private final int zzf;

    zzauw(int i) {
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
