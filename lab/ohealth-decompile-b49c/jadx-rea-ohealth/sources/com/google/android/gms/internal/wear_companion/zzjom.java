package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzjom implements zzjjy {
    SYNC_UNKNOWN(0),
    SYNC_INCREMENTAL(1),
    SYNC_FULL(2),
    SYNC_PERIODIC_FULL(3),
    SYNC_UPGRADE_FULL(4),
    SYNC_HIGH_RES_PHOTO(5),
    SYNC_WATCH_CATCH_UP(6),
    SYNC_CONTACTS_DB_RECREATED_FULL_SYNC(7),
    SYNC_DATA_ITEM_OUT_OF_DATE_SYNC(8),
    SYNC_WATCH_CONTACTS_CHANGE(9),
    SYNC_NODE_MIGRATION_DONE(10),
    SYNC_PERIODIC_FULL_V2(11),
    SYNC_UPGRADE_FULL_V2(12);

    private static final zzjjz zzn = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzjok
    };
    private final int zzo;

    zzjom(int i) {
        this.zzo = i;
    }

    public static zzjka zzb() {
        return zzjol.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzo);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzo;
    }
}
