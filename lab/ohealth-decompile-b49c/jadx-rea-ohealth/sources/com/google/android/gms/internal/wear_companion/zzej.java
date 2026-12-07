package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzej implements zzjjy {
    POWER_SOURCE_TYPE_NONE(0),
    POWER_SOURCE_TYPE_AC(1),
    POWER_SOURCE_TYPE_USB(2),
    POWER_SOURCE_TYPE_DOCK(3),
    POWER_SOURCE_TYPE_WIRELESS(4),
    UNRECOGNIZED(-1);

    private static final zzjjz zzg = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzei
    };
    private final int zzh;

    zzej(int i) {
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
