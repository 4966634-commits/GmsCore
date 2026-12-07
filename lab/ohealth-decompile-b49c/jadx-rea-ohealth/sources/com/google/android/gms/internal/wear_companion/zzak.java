package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzak implements zzjjy {
    UNKNOWN(0),
    SUCCESS(1),
    ERROR_INVALID_ARGUMENT(2),
    ERROR_PARSING_DATA(3);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzai
    };
    private final int zzf;

    zzak(int i) {
        this.zzf = i;
    }

    public static zzak zzb(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return SUCCESS;
        }
        if (i == 2) {
            return ERROR_INVALID_ARGUMENT;
        }
        if (i != 3) {
            return null;
        }
        return ERROR_PARSING_DATA;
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
