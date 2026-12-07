package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzep implements zzjjy {
    ERROR_CODE_ANOTHER_BUGREPORT_IN_PROGRESS(0),
    ERROR_CODE_GENERAL_ERROR(1);

    private static final zzjjz zzc = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzen
    };
    private final int zzd;

    zzep(int i) {
        this.zzd = i;
    }

    public static zzep zzb(int i) {
        if (i == 0) {
            return ERROR_CODE_ANOTHER_BUGREPORT_IN_PROGRESS;
        }
        if (i != 1) {
            return null;
        }
        return ERROR_CODE_GENERAL_ERROR;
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
