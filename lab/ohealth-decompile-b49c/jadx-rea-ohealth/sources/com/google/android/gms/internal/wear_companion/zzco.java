package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzco implements zzjjy {
    EVENT_TYPE_UNSPECIFIED(0),
    TERMS_OF_SERVICE(1),
    DIAGNOSTIC_LOGGING(2),
    CLOUD_SYNC(3),
    ACCOUNT_SYNC(4);

    private static final zzjjz zzf = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzcm
    };
    private final int zzg;

    zzco(int i) {
        this.zzg = i;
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
