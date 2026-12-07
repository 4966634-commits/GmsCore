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
final class zzaa extends RoomOpenDelegate {
    final /* synthetic */ WatchFacesPhotosDatabase_Impl zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaa(WatchFacesPhotosDatabase_Impl watchFacesPhotosDatabase_Impl, int i, String str, String str2) {
        super(1, "43353e89431765f99d151d369e2592b5", "401b1916a7fc5bc52e728d7df2c02a45");
        Objects.requireNonNull(watchFacesPhotosDatabase_Impl);
        this.zza = watchFacesPhotosDatabase_Impl;
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void createAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
        SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `WatchFacePhotosMetadata` (`node_id` TEXT NOT NULL, `favorite_id` INTEGER NOT NULL, `photo_id` TEXT NOT NULL, PRIMARY KEY(`node_id`, `favorite_id`, `photo_id`))");
        SQLite.execSQL(sQLiteConnection, "CREATE INDEX IF NOT EXISTS `index_WatchFacePhotosMetadata_node_id_favorite_id_photo_id` ON `WatchFacePhotosMetadata` (`node_id`, `favorite_id`, `photo_id`)");
        SQLite.execSQL(sQLiteConnection, "CREATE INDEX IF NOT EXISTS `index_WatchFacePhotosMetadata_node_id_favorite_id` ON `WatchFacePhotosMetadata` (`node_id`, `favorite_id`)");
        SQLite.execSQL(sQLiteConnection, "CREATE INDEX IF NOT EXISTS `index_WatchFacePhotosMetadata_node_id` ON `WatchFacePhotosMetadata` (`node_id`)");
        SQLite.execSQL(sQLiteConnection, RoomMasterTable.CREATE_QUERY);
        SQLite.execSQL(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '43353e89431765f99d151d369e2592b5')");
    }

    @Override // androidx.room.RoomOpenDelegate
    public final void dropAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
        SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `WatchFacePhotosMetadata`");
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
        map.put("node_id", new TableInfo.Column("node_id", "TEXT", true, 1, null, 1));
        map.put("favorite_id", new TableInfo.Column("favorite_id", "INTEGER", true, 2, null, 1));
        map.put("photo_id", new TableInfo.Column("photo_id", "TEXT", true, 3, null, 1));
        HashSet hashSet = new HashSet(0);
        HashSet hashSet2 = new HashSet(3);
        hashSet2.add(new TableInfo.Index("index_WatchFacePhotosMetadata_node_id_favorite_id_photo_id", false, Arrays.asList("node_id", "favorite_id", "photo_id"), Arrays.asList("ASC", "ASC", "ASC")));
        hashSet2.add(new TableInfo.Index("index_WatchFacePhotosMetadata_node_id_favorite_id", false, Arrays.asList("node_id", "favorite_id"), Arrays.asList("ASC", "ASC")));
        hashSet2.add(new TableInfo.Index("index_WatchFacePhotosMetadata_node_id", false, Arrays.asList("node_id"), Arrays.asList("ASC")));
        TableInfo tableInfo = new TableInfo("WatchFacePhotosMetadata", map, hashSet, hashSet2);
        TableInfo tableInfo2 = TableInfo.read(sQLiteConnection, "WatchFacePhotosMetadata");
        if (tableInfo.equals(tableInfo2)) {
            return new RoomOpenDelegate.ValidationResult(true, null);
        }
        String string = tableInfo.toString();
        String strValueOf = String.valueOf(tableInfo2);
        StringBuilder sb = new StringBuilder(string.length() + 134 + strValueOf.length());
        sb.append("WatchFacePhotosMetadata(com.google.android.libraries.wear.companion.watchfaces.database.WatchFacePhotosMetadata).\n Expected:\n");
        sb.append(string);
        sb.append("\n Found:\n");
        sb.append(strValueOf);
        return new RoomOpenDelegate.ValidationResult(false, sb.toString());
    }
}
