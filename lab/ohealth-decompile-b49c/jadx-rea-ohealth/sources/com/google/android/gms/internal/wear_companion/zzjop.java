package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzjop implements zzjjy {
    SYNC_VERSION_UNSPECIFIED(0),
    SYNC_INCREMENTAL_V1(1),
    SYNC_FULL_V1(2),
    SYNC_FULL_V2(3);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzjon
    };
    private final int zzf;

    zzjop(int i) {
        this.zzf = i;
    }

    public static zzjka zzb() {
        return zzjoo.zza;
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
