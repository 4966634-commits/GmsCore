package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjoi implements zzjka {
    static final zzjka zza = new zzjoi();

    private zzjoi() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzjoj zzjojVar;
        zzjoj zzjojVar2 = zzjoj.SYNC_STATUS_UNKNOWN;
        switch (i) {
            case 0:
                zzjojVar = zzjoj.SYNC_STATUS_UNKNOWN;
                break;
            case 1:
                zzjojVar = zzjoj.SYNC_STATUS_FAILURE;
                break;
            case 2:
                zzjojVar = zzjoj.SYNC_STATUS_SUCCESS;
                break;
            case 3:
                zzjojVar = zzjoj.SYNC_STATUS_PERMISSION_DENIED;
                break;
            case 4:
                zzjojVar = zzjoj.SYNC_STATUS_ERROR_LOADING_RAW_CONTACTS;
                break;
            case 5:
                zzjojVar = zzjoj.SYNC_STATUS_ERROR_LOADING_CHANGED_CONTACTS;
                break;
            case 6:
                zzjojVar = zzjoj.SYNC_STATUS_ERROR_LOADING_DELETED_CONTACTS;
                break;
            case 7:
                zzjojVar = zzjoj.SYNC_STATUS_ERROR_FETCHING_RAW_CONTACTS_DATA_ROWS;
                break;
            case 8:
                zzjojVar = zzjoj.SYNC_STATUS_DISABLED;
                break;
            case 9:
                zzjojVar = zzjoj.SYNC_STATUS_ERROR_WRITING_TO_CP2;
                break;
            case 10:
                zzjojVar = zzjoj.SYNC_STATUS_ERROR_IO_EXCEPTION;
                break;
            case 11:
                zzjojVar = zzjoj.SYNC_STATUS_ERROR_ILLEGAL_ARGUMENT_EXCEPTION;
                break;
            case 12:
                zzjojVar = zzjoj.SYNC_STATUS_ERROR_EXECUTION_EXCEPTION;
                break;
            case 13:
                zzjojVar = zzjoj.SYNC_STATUS_ERROR_TIMEOUT_EXCEPTION;
                break;
            case 14:
                zzjojVar = zzjoj.SYNC_STATUS_ERROR_INTERRUPTED_EXCEPTION;
                break;
            default:
                zzjojVar = null;
                break;
        }
        return zzjojVar != null;
    }
}
