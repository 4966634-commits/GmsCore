package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzarb implements zzjjy {
    START_SESSION_UNSPECIFIED_STATUS(0),
    START_SESSION_SUCCESS(1),
    START_SESSION_FAILED_UNKNOWN_REASON(2),
    START_SESSION_FAILED_OTHER_SESSION_IN_PROGRESS(3),
    START_SESSION_FAILED_INVALID_ARGUMENTS_PASSED(4),
    START_SESSION_FAILED_COULD_NOT_BIND_TO_WATCH_FACE(5),
    START_SESSION_FAILED_HEADLESS_WATCH_FACE_NOT_AVAILABLE(6),
    UNRECOGNIZED(-1);

    private static final zzjjz zzi = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzara
    };
    private final int zzj;

    zzarb(int i) {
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
