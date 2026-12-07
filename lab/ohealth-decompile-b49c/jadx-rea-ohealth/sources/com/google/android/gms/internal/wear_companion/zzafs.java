package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzafs implements zzjjy {
    RESULT_NO_ERROR(0),
    RESULT_CANCELLED(1),
    RESULT_NO_PERMISSION(2),
    RESULT_NO_DATA(3),
    RESULT_NO_BODY(4),
    RESULT_INVALID_URI_FORMAT(5),
    RESULT_NO_SERVICE(6),
    RESULT_NULL_PDU(7),
    RESULT_RADIO_OFF(8),
    RESULT_GENERIC_FAILURE(9),
    UNRECOGNIZED(-1);

    private static final zzjjz zzl = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzafr
    };
    private final int zzm;

    zzafs(int i) {
        this.zzm = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzm);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzm;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
