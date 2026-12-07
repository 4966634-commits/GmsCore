package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzll implements zzjjy {
    UNKNOWN(0),
    SUCCESS(1),
    FAILURE(2),
    FAILURE_LOCKSCREEN_TOO_MANY_ATTEMPTS(3);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzlj
    };
    private final int zzf;

    zzll(int i) {
        this.zzf = i;
    }

    public static zzll zzb(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return SUCCESS;
        }
        if (i == 2) {
            return FAILURE;
        }
        if (i != 3) {
            return null;
        }
        return FAILURE_LOCKSCREEN_TOO_MANY_ATTEMPTS;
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
