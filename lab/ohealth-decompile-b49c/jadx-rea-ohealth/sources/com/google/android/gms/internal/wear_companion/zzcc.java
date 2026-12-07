package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzcc implements zzjjy {
    UNKNOWN(0),
    FIXED_DENIED(1),
    FIXED_GRANTED(2),
    MUTABLE_DENIED(3),
    MUTABLE_GRANTED(4);

    private static final zzjjz zzf = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzca
    };
    private final int zzg;

    zzcc(int i) {
        this.zzg = i;
    }

    public static zzcc zzb(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return FIXED_DENIED;
        }
        if (i == 2) {
            return FIXED_GRANTED;
        }
        if (i == 3) {
            return MUTABLE_DENIED;
        }
        if (i != 4) {
            return null;
        }
        return MUTABLE_GRANTED;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzg);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzg;
    }
}
