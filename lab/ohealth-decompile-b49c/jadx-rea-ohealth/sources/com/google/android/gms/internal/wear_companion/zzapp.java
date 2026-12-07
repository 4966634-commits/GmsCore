package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzapp implements zzjjy {
    RESULT_UNKNOWN(0),
    RESULT_SUCCESS(1),
    RESULT_FAILURE_REASON_UNKNOWN(2),
    RESULT_FAILURE_USAGE_DATA_NOT_FETCHED(3),
    RESULT_FAILURE_USAGE_DATA_PROVIDER_DOES_NOT_EXIST(4),
    RESULT_FAILURE_USAGE_DATA_PROVIDER_NOT_AVAILABLE(5),
    RESULT_FAILURE_PARSING_REQUEST(6),
    UNRECOGNIZED(-1);

    private static final zzjjz zzi = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzapo
    };
    private final int zzj;

    zzapp(int i) {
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
