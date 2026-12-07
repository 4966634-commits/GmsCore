package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzha implements zzjjy {
    REJECT_REASON_UNKNOWN(0),
    REJECT_REASON_DECLINED(1),
    REJECT_REASON_UNWANTED(2);

    private static final zzjjz zzd = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzgy
    };
    private final int zze;

    zzha(int i) {
        this.zze = i;
    }

    public static zzha zzb(int i) {
        if (i == 0) {
            return REJECT_REASON_UNKNOWN;
        }
        if (i == 1) {
            return REJECT_REASON_DECLINED;
        }
        if (i != 2) {
            return null;
        }
        return REJECT_REASON_UNWANTED;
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
