package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzck implements zzjjy {
    ACTION_UNSPECIFIED(0),
    ADDED(1),
    REMOVED(2);

    private static final zzjjz zzd = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzci
    };
    private final int zze;

    zzck(int i) {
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
