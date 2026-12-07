package com.google.android.libraries.wear.companion.watchfaces.database;

import androidx.annotation.NonNull;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* loaded from: classes4.dex */
final class zzm extends RoomOpenDelegate {
    final /* synthetic */ StyleSchemaDatabase_Impl zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(StyleSchemaDatabase_Impl styleSchemaDatabase_Impl, int i, String str, String str2) {
        super(1, "785f75d94bc56238744287d2e9a0b87d", "ad32dc84903be644415fedd57ef66ab3");
        Objects.requireNonNull(styleSchemaDatabase_Impl);
        this.zza = styleSchemaDatabase_Impl;
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void createAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
        SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `StyleSchemaEntity` (`component_name` TEXT NOT NULL, `digest_hash` TEXT NOT NULL, `user_style_schema` BLOB NOT NULL, PRIMARY KEY(`component_name`, `digest_hash`))");
        SQLite.execSQL(sQLiteConnection, "CREATE INDEX IF NOT EXISTS `index_StyleSchemaEntity_component_name_digest_hash` ON `StyleSchemaEntity` (`component_name`, `digest_hash`)");
        SQLite.execSQL(sQLiteConnection, "CREATE INDEX IF NOT EXISTS `index_StyleSchemaEntity_component_name` ON `StyleSchemaEntity` (`component_name`)");
        SQLite.execSQL(sQLiteConnection, RoomMasterTable.CREATE_QUERY);
        SQLite.execSQL(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '785f75d94bc56238744287d2e9a0b87d')");
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void dropAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
        SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `StyleSchemaEntity`");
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
        HashMap map = new HashMap(3);
        map.put("component_name", new TableInfo.Column("component_name", "TEXT", true, 1, null, 1));
        map.put("digest_hash", new TableInfo.Column("digest_hash", "TEXT", true, 2, null, 1));
        map.put("user_style_schema", new TableInfo.Column("user_style_schema", "BLOB", true, 0, null, 1));
        HashSet hashSet = new HashSet(0);
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new TableInfo.Index("index_StyleSchemaEntity_component_name_digest_hash", false, Arrays.asList("component_name", "digest_hash"), Arrays.asList("ASC", "ASC")));
        hashSet2.add(new TableInfo.Index("index_StyleSchemaEntity_component_name", false, Arrays.asList("component_name"), Arrays.asList("ASC")));
        TableInfo tableInfo = new TableInfo("StyleSchemaEntity", map, hashSet, hashSet2);
        TableInfo tableInfo2 = TableInfo.read(sQLiteConnection, "StyleSchemaEntity");
        if (tableInfo.equals(tableInfo2)) {
            return new RoomOpenDelegate.ValidationResult(true, null);
        }
        String string = tableInfo.toString();
        String strValueOf = String.valueOf(tableInfo2);
        StringBuilder sb = new StringBuilder(string.length() + 122 + strValueOf.length());
        sb.append("StyleSchemaEntity(com.google.android.libraries.wear.companion.watchfaces.database.StyleSchemaEntity).\n Expected:\n");
        sb.append(string);
        sb.append("\n Found:\n");
        sb.append(strValueOf);
        return new RoomOpenDelegate.ValidationResult(false, sb.toString());
    }
}
