package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzajj implements zzjjy {
    SIDE_UNKNOWN(0),
    SIDE_LEFT(1),
    SIDE_RIGHT(2);

    private static final zzjjz zzd = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzajh
    };
    private final int zze;

    zzajj(int i) {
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
