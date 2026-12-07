package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzaew implements zzjjy {
    RESPONSE_UNKNOWN(0),
    RESPONSE_FAILURE(1),
    RESPONSE_MAX_SIZE_EXCEEDED(2),
    RESPONSE_REMOTE_NOT_REACHABLE(3),
    RESPONSE_TIMEOUT(4),
    RESPONSE_SECURITY_EXCEPTION(5),
    RESPONSE_INVALID_REMOTE_EVENT_TYPE(6),
    RESPONSE_REMOTE_EXECUTION_EXCEPTION(7),
    RESPONSE_MAX_REMOTE_EVENT_TRIGGERS_EXCEEDED(8),
    RESPONSE_DESERIALIZATION_EXCEPTION(9),
    RESPONSE_REMOTE_NOT_SUPPORTED(10),
    UNRECOGNIZED(-1);

    private static final zzjjz zzm = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzaev
    };
    private final int zzn;

    zzaew(int i) {
        this.zzn = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzn);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzn;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
