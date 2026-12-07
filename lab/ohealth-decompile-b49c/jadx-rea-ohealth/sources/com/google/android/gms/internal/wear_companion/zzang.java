package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzang implements zzjjy {
    UNSPECIFIED(0),
    SKIPPED(1),
    STARTED(2);

    private static final zzjjz zzd = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzane
    };
    private final int zze;

    zzang(int i) {
        this.zze = i;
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
