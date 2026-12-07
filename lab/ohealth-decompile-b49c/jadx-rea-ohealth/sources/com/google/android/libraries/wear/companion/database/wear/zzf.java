package com.google.android.libraries.wear.companion.database.wear;

import androidx.annotation.NonNull;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* loaded from: classes4.dex */
final class zzf extends RoomOpenDelegate {
    final /* synthetic */ WearDatabase_Impl zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzf(WearDatabase_Impl wearDatabase_Impl, int i, String str, String str2) {
        super(4, "90384b079c1cb659b8e0074943e22855", "15dad44e57cd252168e97c8802c72df8");
        Objects.requireNonNull(wearDatabase_Impl);
        this.zza = wearDatabase_Impl;
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void createAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
        SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `AppEntry` (`package_name` TEXT NOT NULL, `is_work_profile` INTEGER NOT NULL, `last_notified_time` INTEGER NOT NULL, `t_count` INTEGER NOT NULL, `t_minus_1_count` INTEGER NOT NULL, `t_minus_2_count` INTEGER NOT NULL, `t_minus_3_count` INTEGER NOT NULL, `t_minus_4_count` INTEGER NOT NULL, `t_minus_5_count` INTEGER NOT NULL, `t_minus_6_count` INTEGER NOT NULL, PRIMARY KEY(`package_name`, `is_work_profile`))");
        SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `connection_type` (`address` TEXT NOT NULL, `connection_type` TEXT NOT NULL, PRIMARY KEY(`address`))");
        SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `EsimProfileCache` (`iccid` TEXT NOT NULL, `carrier_id` INTEGER NOT NULL, `carrier_name` TEXT NOT NULL, `mcc_mnc` TEXT NOT NULL, `enabled` INTEGER NOT NULL, `downloadStatus` INTEGER NOT NULL, `peer_id` TEXT NOT NULL, PRIMARY KEY(`iccid`))");
        SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `watch_setup_status` (`address` TEXT NOT NULL, `setup_status` TEXT NOT NULL, `last_sent_status` TEXT NOT NULL DEFAULT 'STATE_UNKNOWN', `last_received_status` TEXT NOT NULL DEFAULT 'STATE_UNKNOWN', PRIMARY KEY(`address`))");
        SQLite.execSQL(sQLiteConnection, RoomMasterTable.CREATE_QUERY);
        SQLite.execSQL(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '90384b079c1cb659b8e0074943e22855')");
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void dropAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
        SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `AppEntry`");
        SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `connection_type`");
        SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `EsimProfileCache`");
        SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `watch_setup_status`");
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
        HashMap map = new HashMap(10);
        map.put(DBTableConstants.DisturbSleep.PACKAGE_NAME, new TableInfo.Column(DBTableConstants.DisturbSleep.PACKAGE_NAME, "TEXT", true, 1, null, 1));
        map.put("is_work_profile", new TableInfo.Column("is_work_profile", "INTEGER", true, 2, null, 1));
        map.put("last_notified_time", new TableInfo.Column("last_notified_time", "INTEGER", true, 0, null, 1));
        map.put("t_count", new TableInfo.Column("t_count", "INTEGER", true, 0, null, 1));
        map.put("t_minus_1_count", new TableInfo.Column("t_minus_1_count", "INTEGER", true, 0, null, 1));
        map.put("t_minus_2_count", new TableInfo.Column("t_minus_2_count", "INTEGER", true, 0, null, 1));
        map.put("t_minus_3_count", new TableInfo.Column("t_minus_3_count", "INTEGER", true, 0, null, 1));
        map.put("t_minus_4_count", new TableInfo.Column("t_minus_4_count", "INTEGER", true, 0, null, 1));
        map.put("t_minus_5_count", new TableInfo.Column("t_minus_5_count", "INTEGER", true, 0, null, 1));
        map.put("t_minus_6_count", new TableInfo.Column("t_minus_6_count", "INTEGER", true, 0, null, 1));
        TableInfo tableInfo = new TableInfo("AppEntry", map, new HashSet(0), new HashSet(0));
        TableInfo tableInfo2 = TableInfo.read(sQLiteConnection, "AppEntry");
        if (!tableInfo.equals(tableInfo2)) {
            String string = tableInfo.toString();
            String strValueOf = String.valueOf(tableInfo2);
            StringBuilder sb = new StringBuilder(string.length() + 114 + strValueOf.length());
            sb.append("AppEntry(com.google.android.libraries.wear.companion.notification.tracker.database.AppEntry).\n Expected:\n");
            sb.append(string);
            sb.append("\n Found:\n");
            sb.append(strValueOf);
            return new RoomOpenDelegate.ValidationResult(false, sb.toString());
        }
        HashMap map2 = new HashMap(2);
        map2.put(Node.ADDRESS, new TableInfo.Column(Node.ADDRESS, "TEXT", true, 1, null, 1));
        map2.put("connection_type", new TableInfo.Column("connection_type", "TEXT", true, 0, null, 1));
        TableInfo tableInfo3 = new TableInfo("connection_type", map2, new HashSet(0), new HashSet(0));
        TableInfo tableInfo4 = TableInfo.read(sQLiteConnection, "connection_type");
        if (!tableInfo3.equals(tableInfo4)) {
            String string2 = tableInfo3.toString();
            String strValueOf2 = String.valueOf(tableInfo4);
            StringBuilder sb2 = new StringBuilder(string2.length() + 124 + strValueOf2.length());
            sb2.append("connection_type(com.google.android.libraries.wear.companion.setup.model.database.ConnectionTypeEntity).\n Expected:\n");
            sb2.append(string2);
            sb2.append("\n Found:\n");
            sb2.append(strValueOf2);
            return new RoomOpenDelegate.ValidationResult(false, sb2.toString());
        }
        HashMap map3 = new HashMap(7);
        map3.put("iccid", new TableInfo.Column("iccid", "TEXT", true, 1, null, 1));
        map3.put("carrier_id", new TableInfo.Column("carrier_id", "INTEGER", true, 0, null, 1));
        map3.put("carrier_name", new TableInfo.Column("carrier_name", "TEXT", true, 0, null, 1));
        map3.put("mcc_mnc", new TableInfo.Column("mcc_mnc", "TEXT", true, 0, null, 1));
        map3.put("enabled", new TableInfo.Column("enabled", "INTEGER", true, 0, null, 1));
        map3.put("downloadStatus", new TableInfo.Column("downloadStatus", "INTEGER", true, 0, null, 1));
        map3.put("peer_id", new TableInfo.Column("peer_id", "TEXT", true, 0, null, 1));
        TableInfo tableInfo5 = new TableInfo("EsimProfileCache", map3, new HashSet(0), new HashSet(0));
        TableInfo tableInfo6 = TableInfo.read(sQLiteConnection, "EsimProfileCache");
        if (!tableInfo5.equals(tableInfo6)) {
            String string3 = tableInfo5.toString();
            String strValueOf3 = String.valueOf(tableInfo6);
            StringBuilder sb3 = new StringBuilder(string3.length() + 111 + strValueOf3.length());
            sb3.append("EsimProfileCache(com.google.android.libraries.wear.companion.esim.cache.EsimProfileCache).\n Expected:\n");
            sb3.append(string3);
            sb3.append("\n Found:\n");
            sb3.append(strValueOf3);
            return new RoomOpenDelegate.ValidationResult(false, sb3.toString());
        }
        HashMap map4 = new HashMap(4);
        map4.put(Node.ADDRESS, new TableInfo.Column(Node.ADDRESS, "TEXT", true, 1, null, 1));
        map4.put("setup_status", new TableInfo.Column("setup_status", "TEXT", true, 0, null, 1));
        map4.put("last_sent_status", new TableInfo.Column("last_sent_status", "TEXT", true, 0, "'STATE_UNKNOWN'", 1));
        map4.put("last_received_status", new TableInfo.Column("last_received_status", "TEXT", true, 0, "'STATE_UNKNOWN'", 1));
        TableInfo tableInfo7 = new TableInfo("watch_setup_status", map4, new HashSet(0), new HashSet(0));
        TableInfo tableInfo8 = TableInfo.read(sQLiteConnection, "watch_setup_status");
        if (tableInfo7.equals(tableInfo8)) {
            return new RoomOpenDelegate.ValidationResult(true, null);
        }
        String string4 = tableInfo7.toString();
        String strValueOf4 = String.valueOf(tableInfo8);
        StringBuilder sb4 = new StringBuilder(string4.length() + 140 + strValueOf4.length());
        sb4.append("watch_setup_status(com.google.android.libraries.wear.companion.setup.watchsetupstatus.database.WatchSetupStatusEntity).\n Expected:\n");
        sb4.append(string4);
        sb4.append("\n Found:\n");
        sb4.append(strValueOf4);
        return new RoomOpenDelegate.ValidationResult(false, sb4.toString());
    }
}
