package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzaii implements zzjjy {
    UNKNOWN(0),
    SUCCESS(1),
    FAILED_ACCOUNT_NOT_MATCH(2);

    private static final zzjjz zzd = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzaig
    };
    private final int zze;

    zzaii(int i) {
        this.zze = i;
    }

    public static zzaii zzb(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return SUCCESS;
        }
        if (i != 2) {
            return null;
        }
        return FAILED_ACCOUNT_NOT_MATCH;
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
