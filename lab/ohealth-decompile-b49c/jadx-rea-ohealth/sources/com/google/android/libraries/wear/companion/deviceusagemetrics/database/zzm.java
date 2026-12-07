package com.google.android.libraries.wear.companion.deviceusagemetrics.database;

import androidx.annotation.NonNull;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.alibaba.fastjson.asm.Opcodes;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* loaded from: classes4.dex */
final class zzm extends RoomOpenDelegate {
    final /* synthetic */ DeviceUsageMetricsDatabase_Impl zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(DeviceUsageMetricsDatabase_Impl deviceUsageMetricsDatabase_Impl, int i, String str, String str2) {
        super(1, "e1abc3d1ca4072293717759395e7d6e3", "78f5007b13d3d28ca363f90c03e9517d");
        Objects.requireNonNull(deviceUsageMetricsDatabase_Impl);
        this.zza = deviceUsageMetricsDatabase_Impl;
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void createAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
        SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `DeviceUsageMetricsMetadata` (`node_id` TEXT NOT NULL, `type` TEXT NOT NULL, `last_sync_timestamp` INTEGER NOT NULL, `last_synced_bucket` INTEGER NOT NULL, PRIMARY KEY(`type`, `node_id`))");
        SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `OnOffBodyMetricsEntry` (`node_id` TEXT NOT NULL, `bucket_start_timestamp` INTEGER NOT NULL, `on_duration` INTEGER NOT NULL, PRIMARY KEY(`node_id`, `bucket_start_timestamp`))");
        SQLite.execSQL(sQLiteConnection, RoomMasterTable.CREATE_QUERY);
        SQLite.execSQL(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e1abc3d1ca4072293717759395e7d6e3')");
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void dropAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
        SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `DeviceUsageMetricsMetadata`");
        SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `OnOffBodyMetricsEntry`");
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void onCreate(@NonNull SQLiteConnection sQLiteConnection) {
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void onOpen(@NonNull SQLiteConnection sQLiteConnection) {
        this.zza.internalInitInvalidationTracker(sQLiteConnection);
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void onPostMigrate(@NonNull SQLiteConnection sQLiteConnection) {
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void onPreMigrate(@NonNull SQLiteConnection sQLiteConnection) {
        DBUtil.dropFtsSyncTriggers(sQLiteConnection);
    }

    @Override // androidx.room.RoomOpenDelegate
    @NonNull
    public final RoomOpenDelegate.ValidationResult onValidateSchema(@NonNull SQLiteConnection sQLiteConnection) {
        HashMap map = new HashMap(4);
        map.put("node_id", new TableInfo.Column("node_id", "TEXT", true, 2, null, 1));
        map.put("type", new TableInfo.Column("type", "TEXT", true, 1, null, 1));
        map.put("last_sync_timestamp", new TableInfo.Column("last_sync_timestamp", "INTEGER", true, 0, null, 1));
        map.put("last_synced_bucket", new TableInfo.Column("last_synced_bucket", "INTEGER", true, 0, null, 1));
        TableInfo tableInfo = new TableInfo("DeviceUsageMetricsMetadata", map, new HashSet(0), new HashSet(0));
        TableInfo tableInfo2 = TableInfo.read(sQLiteConnection, "DeviceUsageMetricsMetadata");
        if (!tableInfo.equals(tableInfo2)) {
            String string = tableInfo.toString();
            String strValueOf = String.valueOf(tableInfo2);
            StringBuilder sb = new StringBuilder(string.length() + Opcodes.LCMP + strValueOf.length());
            sb.append("DeviceUsageMetricsMetadata(com.google.android.libraries.wear.companion.deviceusagemetrics.database.DeviceUsageMetricsMetadata).\n Expected:\n");
            sb.append(string);
            sb.append("\n Found:\n");
            sb.append(strValueOf);
            return new RoomOpenDelegate.ValidationResult(false, sb.toString());
        }
        HashMap map2 = new HashMap(3);
        map2.put("node_id", new TableInfo.Column("node_id", "TEXT", true, 1, null, 1));
        map2.put("bucket_start_timestamp", new TableInfo.Column("bucket_start_timestamp", "INTEGER", true, 2, null, 1));
        map2.put("on_duration", new TableInfo.Column("on_duration", "INTEGER", true, 0, null, 1));
        TableInfo tableInfo3 = new TableInfo("OnOffBodyMetricsEntry", map2, new HashSet(0), new HashSet(0));
        TableInfo tableInfo4 = TableInfo.read(sQLiteConnection, "OnOffBodyMetricsEntry");
        if (tableInfo3.equals(tableInfo4)) {
            return new RoomOpenDelegate.ValidationResult(true, null);
        }
        String string2 = tableInfo3.toString();
        String strValueOf2 = String.valueOf(tableInfo4);
        StringBuilder sb2 = new StringBuilder(string2.length() + TsExtractor.TS_STREAM_TYPE_DTS + strValueOf2.length());
        sb2.append("OnOffBodyMetricsEntry(com.google.android.libraries.wear.companion.deviceusagemetrics.database.OnOffBodyMetricsEntry).\n Expected:\n");
        sb2.append(string2);
        sb2.append("\n Found:\n");
        sb2.append(strValueOf2);
        return new RoomOpenDelegate.ValidationResult(false, sb2.toString());
    }
}
