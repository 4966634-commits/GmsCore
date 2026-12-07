package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zziyd implements zzjjy {
    DEFAULT(0),
    PHONE_SWITCHING(1),
    STANDALONE(2),
    RESTRICTED(3),
    WATCH_TRANSFER(4);

    private static final zzjjz zzf = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zziyb
    };
    private final int zzg;

    zziyd(int i) {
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
