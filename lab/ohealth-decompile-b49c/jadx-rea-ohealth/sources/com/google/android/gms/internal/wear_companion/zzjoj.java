package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzjoj implements zzjjy {
    SYNC_STATUS_UNKNOWN(0),
    SYNC_STATUS_FAILURE(1),
    SYNC_STATUS_SUCCESS(2),
    SYNC_STATUS_PERMISSION_DENIED(3),
    SYNC_STATUS_ERROR_LOADING_RAW_CONTACTS(4),
    SYNC_STATUS_ERROR_LOADING_CHANGED_CONTACTS(5),
    SYNC_STATUS_ERROR_LOADING_DELETED_CONTACTS(6),
    SYNC_STATUS_ERROR_FETCHING_RAW_CONTACTS_DATA_ROWS(7),
    SYNC_STATUS_DISABLED(8),
    SYNC_STATUS_ERROR_WRITING_TO_CP2(9),
    SYNC_STATUS_ERROR_IO_EXCEPTION(10),
    SYNC_STATUS_ERROR_ILLEGAL_ARGUMENT_EXCEPTION(11),
    SYNC_STATUS_ERROR_EXECUTION_EXCEPTION(12),
    SYNC_STATUS_ERROR_TIMEOUT_EXCEPTION(13),
    SYNC_STATUS_ERROR_INTERRUPTED_EXCEPTION(14);

    private static final zzjjz zzp = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzjoh
    };
    private final int zzq;

    zzjoj(int i) {
        this.zzq = i;
    }

    public static zzjka zzb() {
        return zzjoi.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzq);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzq;
    }
}
