package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzir implements zzjjy {
    UNKNOWN(0),
    SYNC_HIGH_RES_PHOTO(1);

    private static final zzjjz zzc = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzip
    };
    private final int zzd;

    zzir(int i) {
        this.zzd = i;
    }

    public static zzir zzb(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i != 1) {
            return null;
        }
        return SYNC_HIGH_RES_PHOTO;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzd);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzd;
    }
}
