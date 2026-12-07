package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzapr implements zzjjy {
    TYPE_UNKNOWN(0),
    TYPE_ON_OFF_BODY(1),
    TYPE_SCREEN_ON_OFF(2),
    TYPE_DISK(3),
    TYPE_BATTERY(4),
    TYPE_APP(5),
    TYPE_NETWORK(6),
    TYPE_NOTIFICATION(7),
    UNRECOGNIZED(-1);

    private static final zzjjz zzj = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzapq
    };
    private final int zzk;

    zzapr(int i) {
        this.zzk = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzk);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzk;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
