package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzalh implements zzjjy {
    UNKNOWN(0),
    STARTED(1),
    STARTED_NON_BLOCKING(2),
    FINISHED_SUCCESS(3),
    FINISHED_FAILURE(4),
    NOT_STARTED(5),
    UNRECOGNIZED(-1);

    private static final zzjjz zzh = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzalg
    };
    private final int zzi;

    zzalh(int i) {
        this.zzi = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzi;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
