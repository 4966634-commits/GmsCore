package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzdt implements zzjjy {
    BATTERY_SAVER_MODE_NONE(0),
    BATTERY_SAVER_MODE_LIGHT(1),
    BATTERY_SAVER_MODE_TRADITIONAL_WATCH(2),
    BATTERY_SAVER_MODE_TIME_ONLY(3),
    BATTERY_SAVER_MODE_CUSTOM(4),
    UNRECOGNIZED(-1);

    private static final zzjjz zzg = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzds
    };
    private final int zzh;

    zzdt(int i) {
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
