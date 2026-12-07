package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzaqw implements zzjjy {
    END_SESSION_UNSPECIFIED_STATUS(0),
    END_STATUS_COMMITTED(1),
    END_STATUS_ABORTED_UNKNOWN_ERROR(2),
    END_STATUS_ABORTED_PREEMPTED(3),
    END_STATUS_ABORTED_MANUALLY(5),
    END_STATUS_ABROTED_WATCHFACE_CRASHES(6),
    END_STATUS_ABORTED_SESSION_PERSISTENCE_ERROR(7),
    UNRECOGNIZED(-1);

    private static final zzjjz zzi = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzaqv
    };
    private final int zzj;

    zzaqw(int i) {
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
