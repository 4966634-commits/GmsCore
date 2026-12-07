package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzast implements zzjjy {
    SCREENSHOT_RESPONSE_STATUS_UNSPECIFIED(0),
    SCREENSHOT_RESPONSE_STATUS_SUCCESS(1),
    SCREENSHOT_RESPONSE_STATUS_ERROR_UNKNOWN(2),
    SCREENSHOT_RESPONSE_STATUS_ERROR_SESSION_NOT_ACTIVE(3),
    SCREENSHOT_RESPONSE_STATUS_COMPLICATION_PREVIEW_NOT_AVAILABLE(4),
    SCREENSHOT_RESPONSE_STATUS_ERROR_INVALID_ARGUMENTS(5),
    UNRECOGNIZED(-1);

    private static final zzjjz zzh = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzass
    };
    private final int zzi;

    zzast(int i) {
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
