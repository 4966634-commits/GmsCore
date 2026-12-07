package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzard implements zzjjy {
    START_TRANSFERRED_SESSION_UNSPECIFIED_STATUS(0),
    START_TRANSFERRED_SESSION_SUCCESS(1),
    START_TRANSFERRED_SESSION_FAILED_UNKNOWN_REASON(2),
    START_TRANSFERRED_SESSION_FAILED_INVALID_ARGUMENTS_PASSED(3),
    START_TRANSFERRED_SESSION_FAILED_COULD_NOT_BIND_TO_WATCH_FACE(4),
    START_TRANSFERRED_SESSION_FAILED_HEADLESS_WATCH_FACE_NOT_AVAILABLE(5),
    UNRECOGNIZED(-1);

    private static final zzjjz zzh = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzarc
    };
    private final int zzi;

    zzard(int i) {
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
