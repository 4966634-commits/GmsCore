package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjol implements zzjka {
    static final zzjka zza = new zzjol();

    private zzjol() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzjom zzjomVar;
        zzjom zzjomVar2 = zzjom.SYNC_UNKNOWN;
        switch (i) {
            case 0:
                zzjomVar = zzjom.SYNC_UNKNOWN;
                break;
            case 1:
                zzjomVar = zzjom.SYNC_INCREMENTAL;
                break;
            case 2:
                zzjomVar = zzjom.SYNC_FULL;
                break;
            case 3:
                zzjomVar = zzjom.SYNC_PERIODIC_FULL;
                break;
            case 4:
                zzjomVar = zzjom.SYNC_UPGRADE_FULL;
                break;
            case 5:
                zzjomVar = zzjom.SYNC_HIGH_RES_PHOTO;
                break;
            case 6:
                zzjomVar = zzjom.SYNC_WATCH_CATCH_UP;
                break;
            case 7:
                zzjomVar = zzjom.SYNC_CONTACTS_DB_RECREATED_FULL_SYNC;
                break;
            case 8:
                zzjomVar = zzjom.SYNC_DATA_ITEM_OUT_OF_DATE_SYNC;
                break;
            case 9:
                zzjomVar = zzjom.SYNC_WATCH_CONTACTS_CHANGE;
                break;
            case 10:
                zzjomVar = zzjom.SYNC_NODE_MIGRATION_DONE;
                break;
            case 11:
                zzjomVar = zzjom.SYNC_PERIODIC_FULL_V2;
                break;
            case 12:
                zzjomVar = zzjom.SYNC_UPGRADE_FULL_V2;
                break;
            default:
                zzjomVar = null;
                break;
        }
        return zzjomVar != null;
    }
}
