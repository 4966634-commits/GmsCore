package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzlt implements zzjjy {
    STATUS_NOT_EXIST(0),
    STATUS_OK(1);

    private static final zzjjz zzc = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzlr
    };
    private final int zzd;

    zzlt(int i) {
        this.zzd = i;
    }

    public static zzlt zzb(int i) {
        if (i == 0) {
            return STATUS_NOT_EXIST;
        }
        if (i != 1) {
            return null;
        }
        return STATUS_OK;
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
