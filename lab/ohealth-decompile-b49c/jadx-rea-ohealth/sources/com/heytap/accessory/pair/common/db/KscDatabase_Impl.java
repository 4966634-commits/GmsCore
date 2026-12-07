package com.heytap.accessory.pair.common.db;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class KscDatabase_Impl extends KscDatabase {
    private volatile KscDao _kscDao;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "ksc_info");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "ksc_info");
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public List<Migration> getAutoMigrations(@NonNull Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return new ArrayList();
    }

    @Override // com.heytap.accessory.pair.common.db.KscDatabase
    public KscDao getKscDao() {
        KscDao kscDao;
        if (this._kscDao != null) {
            return this._kscDao;
        }
        synchronized (this) {
            try {
                if (this._kscDao == null) {
                    this._kscDao = new KscDao_Impl(this);
                }
                kscDao = this._kscDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return kscDao;
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(KscDao.class, KscDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    @NonNull
    public RoomOpenDelegate createOpenDelegate() {
        return new RoomOpenDelegate(1, "4d7104bd469dbfc8015b6cc60d2126ac", "d66cca1cc4b2fd903e98c58f6c1d2c09") { // from class: com.heytap.accessory.pair.common.db.KscDatabase_Impl.1
            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
                SQLite.execSQL(sQLiteConnection, "CREATE TABLE IF NOT EXISTS `ksc_info` (`deviceId` TEXT, `alias` TEXT, `autoId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `ksc` TEXT, `iv` TEXT, `date` INTEGER NOT NULL)");
                SQLite.execSQL(sQLiteConnection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_ksc_info_deviceId_alias` ON `ksc_info` (`deviceId`, `alias`)");
                SQLite.execSQL(sQLiteConnection, RoomMasterTable.CREATE_QUERY);
                SQLite.execSQL(sQLiteConnection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '4d7104bd469dbfc8015b6cc60d2126ac')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
                SQLite.execSQL(sQLiteConnection, "DROP TABLE IF EXISTS `ksc_info`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onCreate(@NonNull SQLiteConnection sQLiteConnection) {
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onOpen(@NonNull SQLiteConnection sQLiteConnection) {
                KscDatabase_Impl.this.internalInitInvalidationTracker(sQLiteConnection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPostMigrate(@NonNull SQLiteConnection sQLiteConnection) {
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPreMigrate(@NonNull SQLiteConnection sQLiteConnection) {
                DBUtil.dropFtsSyncTriggers(sQLiteConnection);
            }

            @Override // androidx.room.RoomOpenDelegate
            @NonNull
            public RoomOpenDelegate.ValidationResult onValidateSchema(@NonNull SQLiteConnection sQLiteConnection) {
                HashMap map = new HashMap(6);
                map.put("deviceId", new TableInfo.Column("deviceId", "TEXT", false, 0, null, 1));
                map.put("alias", new TableInfo.Column("alias", "TEXT", false, 0, null, 1));
                map.put("autoId", new TableInfo.Column("autoId", "INTEGER", true, 1, null, 1));
                map.put("ksc", new TableInfo.Column("ksc", "TEXT", false, 0, null, 1));
                map.put("iv", new TableInfo.Column("iv", "TEXT", false, 0, null, 1));
                map.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, 1));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new TableInfo.Index("index_ksc_info_deviceId_alias", true, Arrays.asList("deviceId", "alias"), Arrays.asList("ASC", "ASC")));
                TableInfo tableInfo = new TableInfo("ksc_info", map, hashSet, hashSet2);
                TableInfo tableInfo2 = TableInfo.read(sQLiteConnection, "ksc_info");
                if (tableInfo.equals(tableInfo2)) {
                    return new RoomOpenDelegate.ValidationResult(true, null);
                }
                return new RoomOpenDelegate.ValidationResult(false, "ksc_info(com.heytap.accessory.pair.common.db.EncryptedKscInfo).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
        };
    }
}
