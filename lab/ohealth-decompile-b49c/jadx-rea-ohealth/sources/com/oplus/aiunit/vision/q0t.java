package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.google.android.libraries.wear.protogen.manager.local.SettingsDatabase_Impl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class q0t extends RoomOpenDelegate {
    public final /* synthetic */ SettingsDatabase_Impl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0t(SettingsDatabase_Impl settingsDatabase_Impl, int i, String str, String str2) {
        super(1, "6b34c9175d8a552e6c75a5688c4c4a64", "5bf7f14cdcb9c8c65870c30160bf483d");
        Objects.requireNonNull(settingsDatabase_Impl);
        this.a = settingsDatabase_Impl;
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void createAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
        SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `bool_setting` (`path` TEXT NOT NULL, `value` INTEGER NOT NULL, PRIMARY KEY(`path`))");
        SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `int_setting` (`path` TEXT NOT NULL, `value` INTEGER NOT NULL, PRIMARY KEY(`path`))");
        SQLite.execSQL(sQLiteConnection, RoomMasterTable.CREATE_QUERY);
        SQLite.execSQL(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '6b34c9175d8a552e6c75a5688c4c4a64')");
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void dropAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
        SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `bool_setting`");
        SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `int_setting`");
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void onCreate(@NonNull SQLiteConnection sQLiteConnection) {
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void onOpen(@NonNull SQLiteConnection sQLiteConnection) {
        this.a.internalInitInvalidationTracker(sQLiteConnection);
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
        HashMap map = new HashMap(2);
        map.put("path", new TableInfo.Column("path", "TEXT", true, 1, null, 1));
        map.put("value", new TableInfo.Column("value", "INTEGER", true, 0, null, 1));
        TableInfo tableInfo = new TableInfo("bool_setting", map, new HashSet(0), new HashSet(0));
        TableInfo tableInfo2 = TableInfo.read(sQLiteConnection, "bool_setting");
        if (!tableInfo.equals(tableInfo2)) {
            String string = tableInfo.toString();
            String strValueOf = String.valueOf(tableInfo2);
            StringBuilder sb = new StringBuilder(string.length() + 104 + strValueOf.length());
            sb.append("bool_setting(com.google.android.libraries.wear.protogen.manager.local.BoolSetting).\n Expected:\n");
            sb.append(string);
            sb.append("\n Found:\n");
            sb.append(strValueOf);
            return new RoomOpenDelegate.ValidationResult(false, sb.toString());
        }
        HashMap map2 = new HashMap(2);
        map2.put("path", new TableInfo.Column("path", "TEXT", true, 1, null, 1));
        map2.put("value", new TableInfo.Column("value", "INTEGER", true, 0, null, 1));
        TableInfo tableInfo3 = new TableInfo("int_setting", map2, new HashSet(0), new HashSet(0));
        TableInfo tableInfo4 = TableInfo.read(sQLiteConnection, "int_setting");
        if (tableInfo3.equals(tableInfo4)) {
            return new RoomOpenDelegate.ValidationResult(true, null);
        }
        String string2 = tableInfo3.toString();
        String strValueOf2 = String.valueOf(tableInfo4);
        StringBuilder sb2 = new StringBuilder(string2.length() + 102 + strValueOf2.length());
        sb2.append("int_setting(com.google.android.libraries.wear.protogen.manager.local.IntSetting).\n Expected:\n");
        sb2.append(string2);
        sb2.append("\n Found:\n");
        sb2.append(strValueOf2);
        return new RoomOpenDelegate.ValidationResult(false, sb2.toString());
    }
}
