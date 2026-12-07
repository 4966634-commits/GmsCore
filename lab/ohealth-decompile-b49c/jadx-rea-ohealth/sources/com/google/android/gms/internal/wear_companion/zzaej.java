package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzaej {
    RESULT_OK(0),
    ERROR_CANCELLED(1),
    ERROR_NO_PERMISSION(2),
    ERROR_NO_DATA(3),
    ERROR_NO_BODY(4),
    ERROR_INVALID_URI_FORMAT(5),
    ERROR_NO_SERVICE(6),
    ERROR_NULL_PDU(7),
    ERROR_RADIO_OFF(8),
    ERROR_GENERIC_FAILURE(9);

    private final int zzk;

    zzaej(int i) {
        this.zzk = i;
    }

    public final int zza() {
        return this.zzk;
    }
}
