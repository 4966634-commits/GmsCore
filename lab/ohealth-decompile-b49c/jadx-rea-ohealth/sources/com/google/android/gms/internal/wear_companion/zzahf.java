package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzahf implements zzjjy {
    UNKNOWN(0),
    COMPLETE(1),
    LOW_BATTERY(2),
    USER_DECLINED(3),
    PENDING(4),
    WATCH_LOCKED(5),
    WATCH_FRP_LOCKED(6),
    UNRECOGNIZED(-1);

    private static final zzjjz zzi = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzahe
    };
    private final int zzj;

    zzahf(int i) {
        this.zzj = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzj);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzj;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
