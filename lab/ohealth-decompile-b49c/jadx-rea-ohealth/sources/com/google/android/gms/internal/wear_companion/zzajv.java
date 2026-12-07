package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzajv implements zzjjy {
    TYPE_UNKNOWN(0),
    COMMAND(1),
    EVENT(2),
    STATUS(3),
    SYSTEM_INFO(4),
    TIME(5),
    TIME_ZONE(6),
    CONNECTION_INFO(7),
    ENROLLMENT_INFO(8);

    private static final zzjjz zzj = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzajt
    };
    private final int zzk;

    zzajv(int i) {
        this.zzk = i;
    }

    public static zzajv zzb(int i) {
        switch (i) {
            case 0:
                return TYPE_UNKNOWN;
            case 1:
                return COMMAND;
            case 2:
                return EVENT;
            case 3:
                return STATUS;
            case 4:
                return SYSTEM_INFO;
            case 5:
                return TIME;
            case 6:
                return TIME_ZONE;
            case 7:
                return CONNECTION_INFO;
            case 8:
                return ENROLLMENT_INFO;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzk);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzk;
    }
}
