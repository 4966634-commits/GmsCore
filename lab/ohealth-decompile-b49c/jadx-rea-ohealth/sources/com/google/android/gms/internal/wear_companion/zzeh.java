package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzeh implements zzjjy {
    CHARGING_STATUS_UNKNOWN(0),
    CHARGING_STATUS_CHARGING(1),
    CHARGING_STATUS_DISCHARGING(2),
    CHARGING_STATUS_NOT_CHARGING(3),
    CHARGING_STATUS_FULL(4),
    UNRECOGNIZED(-1);

    private static final zzjjz zzg = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzeg
    };
    private final int zzh;

    zzeh(int i) {
        this.zzh = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzh);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzh;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
