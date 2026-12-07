package com.oplus.accountsdk.open.core.storage.db;

import android.database.SQLException;
import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.ac;
import com.oplus.aiunit.vision.bc;
import com.oplus.aiunit.vision.cc;
import com.oplus.aiunit.vision.ec;
import com.oplus.aiunit.vision.fc;
import com.oplus.aiunit.vision.ie;
import com.oplus.aiunit.vision.jc;
import com.oplus.aiunit.vision.je;
import com.oplus.aiunit.vision.kc;
import com.oplus.aiunit.vision.zb;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public final class AcOpenCipherDataBase_Impl extends AcOpenCipherDataBase {
    public volatile zb i;
    public volatile bc j;
    public volatile ec k;
    public volatile jc l;
    public volatile ie m;

    public class a extends RoomOpenHelper.Delegate {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `user_tb` (`ssoid` TEXT NOT NULL, `primaryToken` TEXT NOT NULL, `refreshTicket` TEXT, `userName` TEXT NOT NULL, `country` TEXT, `isNeed2Bind` INTEGER NOT NULL, `isNameModified` INTEGER NOT NULL, `autoTokenExpirationTime` INTEGER NOT NULL, `avatar` TEXT, `deviceId` TEXT, `accountName` TEXT NOT NULL, `alive` TEXT NOT NULL, `loginStatus` TEXT NOT NULL, `userTime` TEXT NOT NULL, `json` TEXT, PRIMARY KEY(`ssoid`))");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `secondary_token_tb` (`userId` TEXT NOT NULL, `pkg` TEXT NOT NULL, `pkgSign` TEXT NOT NULL, `secondaryToken` TEXT NOT NULL, `userTime` TEXT NOT NULL, `json` TEXT, PRIMARY KEY(`pkg`, `pkgSign`), FOREIGN KEY(`userId`) REFERENCES `user_tb`(`ssoid`) ON UPDATE CASCADE ON DELETE CASCADE )");
            supportSQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_secondary_token_tb_pkg_pkgSign` ON `secondary_token_tb` (`pkg`, `pkgSign`)");
            supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_secondary_token_tb_userId` ON `secondary_token_tb` (`userId`)");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ac_open_account_token_tb` (`ssoid` TEXT NOT NULL, `idToken` TEXT, `accessToken` TEXT NOT NULL, `refreshToken` TEXT NOT NULL, `secondaryToken` TEXT NOT NULL, `primaryToken` TEXT NOT NULL, `refreshTicket` TEXT, `deviceId` TEXT NOT NULL, PRIMARY KEY(`ssoid`))");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ac_open_account_info_tb` (`avatarUrl` TEXT NOT NULL, `userName` TEXT NOT NULL, `accountName` TEXT NOT NULL, `ssoid` TEXT NOT NULL, `sex` TEXT NOT NULL, `classifyByAge` TEXT NOT NULL, `status` TEXT NOT NULL, `maskedMobile` TEXT NOT NULL, `maskedEmail` TEXT NOT NULL, `country` TEXT NOT NULL, `nameHasModified` INTEGER NOT NULL, `registerTime` TEXT NOT NULL, `lastRequestTimestamp` INTEGER NOT NULL, PRIMARY KEY(`ssoid`))");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ac_open_device_info_tb` (`packageName` TEXT NOT NULL, `openId` TEXT NOT NULL, PRIMARY KEY(`packageName`))");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ac_open_trace_chain_tb_new` (`traceId` TEXT NOT NULL, `chainContent` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ac_open_trace_config_tb` (`configKey` TEXT NOT NULL, `configValue` INTEGER NOT NULL, PRIMARY KEY(`configKey`))");
            supportSQLiteDatabase.execSQL(RoomMasterTable.CREATE_QUERY);
            supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '6aca1a9c0606fdeffe5773b74d8bfff7')");
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `user_tb`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `secondary_token_tb`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `ac_open_account_token_tb`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `ac_open_account_info_tb`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `ac_open_device_info_tb`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `ac_open_trace_chain_tb_new`");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `ac_open_trace_config_tb`");
            if (((RoomDatabase) AcOpenCipherDataBase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AcOpenCipherDataBase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) AcOpenCipherDataBase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
            if (((RoomDatabase) AcOpenCipherDataBase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AcOpenCipherDataBase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) AcOpenCipherDataBase_Impl.this).mCallbacks.get(i)).onCreate(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
            ((RoomDatabase) AcOpenCipherDataBase_Impl.this).mDatabase = supportSQLiteDatabase;
            supportSQLiteDatabase.execSQL("PRAGMA foreign_keys = ON");
            AcOpenCipherDataBase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
            if (((RoomDatabase) AcOpenCipherDataBase_Impl.this).mCallbacks != null) {
                int size = ((RoomDatabase) AcOpenCipherDataBase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((RoomDatabase.Callback) ((RoomDatabase) AcOpenCipherDataBase_Impl.this).mCallbacks.get(i)).onOpen(supportSQLiteDatabase);
                }
            }
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
        }

        @Override // androidx.room.RoomOpenHelper.Delegate
        public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
            HashMap map = new HashMap(15);
            map.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map.put("primaryToken", new TableInfo.Column("primaryToken", "TEXT", true, 0, null, 1));
            map.put("refreshTicket", new TableInfo.Column("refreshTicket", "TEXT", false, 0, null, 1));
            map.put("userName", new TableInfo.Column("userName", "TEXT", true, 0, null, 1));
            map.put(AcOpenGetTokenExecutor.COUNTRY_KEY, new TableInfo.Column(AcOpenGetTokenExecutor.COUNTRY_KEY, "TEXT", false, 0, null, 1));
            map.put("isNeed2Bind", new TableInfo.Column("isNeed2Bind", "INTEGER", true, 0, null, 1));
            map.put("isNameModified", new TableInfo.Column("isNameModified", "INTEGER", true, 0, null, 1));
            map.put("autoTokenExpirationTime", new TableInfo.Column("autoTokenExpirationTime", "INTEGER", true, 0, null, 1));
            map.put(DBTableConstants.DBFamilyMemberInfoTable.AVATAR, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.AVATAR, "TEXT", false, 0, null, 1));
            map.put("deviceId", new TableInfo.Column("deviceId", "TEXT", false, 0, null, 1));
            map.put(AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY, new TableInfo.Column(AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY, "TEXT", true, 0, null, 1));
            map.put("alive", new TableInfo.Column("alive", "TEXT", true, 0, null, 1));
            map.put("loginStatus", new TableInfo.Column("loginStatus", "TEXT", true, 0, null, 1));
            map.put("userTime", new TableInfo.Column("userTime", "TEXT", true, 0, null, 1));
            map.put("json", new TableInfo.Column("json", "TEXT", false, 0, null, 1));
            TableInfo tableInfo = new TableInfo("user_tb", map, new HashSet(0), new HashSet(0));
            TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "user_tb");
            if (!tableInfo.equals(tableInfo2)) {
                return new RoomOpenHelper.ValidationResult(false, "user_tb(com.oplus.accountsdk.open.core.storage.table.AcOldAccountInfo).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
            }
            HashMap map2 = new HashMap(6);
            map2.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, 1));
            map2.put("pkg", new TableInfo.Column("pkg", "TEXT", true, 1, null, 1));
            map2.put("pkgSign", new TableInfo.Column("pkgSign", "TEXT", true, 2, null, 1));
            map2.put("secondaryToken", new TableInfo.Column("secondaryToken", "TEXT", true, 0, null, 1));
            map2.put("userTime", new TableInfo.Column("userTime", "TEXT", true, 0, null, 1));
            map2.put("json", new TableInfo.Column("json", "TEXT", false, 0, null, 1));
            HashSet hashSet = new HashSet(1);
            hashSet.add(new TableInfo.ForeignKey("user_tb", "CASCADE", "CASCADE", Arrays.asList("userId"), Arrays.asList("ssoid")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new TableInfo.Index("index_secondary_token_tb_pkg_pkgSign", true, Arrays.asList("pkg", "pkgSign"), Arrays.asList("ASC", "ASC")));
            hashSet2.add(new TableInfo.Index("index_secondary_token_tb_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
            TableInfo tableInfo3 = new TableInfo("secondary_token_tb", map2, hashSet, hashSet2);
            TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "secondary_token_tb");
            if (!tableInfo3.equals(tableInfo4)) {
                return new RoomOpenHelper.ValidationResult(false, "secondary_token_tb(com.oplus.accountsdk.open.core.storage.table.AcOldSecondaryTokenInfo).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
            }
            HashMap map3 = new HashMap(8);
            map3.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map3.put("idToken", new TableInfo.Column("idToken", "TEXT", false, 0, null, 1));
            map3.put("accessToken", new TableInfo.Column("accessToken", "TEXT", true, 0, null, 1));
            map3.put("refreshToken", new TableInfo.Column("refreshToken", "TEXT", true, 0, null, 1));
            map3.put("secondaryToken", new TableInfo.Column("secondaryToken", "TEXT", true, 0, null, 1));
            map3.put("primaryToken", new TableInfo.Column("primaryToken", "TEXT", true, 0, null, 1));
            map3.put("refreshTicket", new TableInfo.Column("refreshTicket", "TEXT", false, 0, null, 1));
            map3.put("deviceId", new TableInfo.Column("deviceId", "TEXT", true, 0, null, 1));
            TableInfo tableInfo5 = new TableInfo("ac_open_account_token_tb", map3, new HashSet(0), new HashSet(0));
            TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "ac_open_account_token_tb");
            if (!tableInfo5.equals(tableInfo6)) {
                return new RoomOpenHelper.ValidationResult(false, "ac_open_account_token_tb(com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
            }
            HashMap map4 = new HashMap(13);
            map4.put("avatarUrl", new TableInfo.Column("avatarUrl", "TEXT", true, 0, null, 1));
            map4.put("userName", new TableInfo.Column("userName", "TEXT", true, 0, null, 1));
            map4.put(AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY, new TableInfo.Column(AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY, "TEXT", true, 0, null, 1));
            map4.put("ssoid", new TableInfo.Column("ssoid", "TEXT", true, 1, null, 1));
            map4.put(DBTableConstants.DBFamilyMemberInfoTable.SEX, new TableInfo.Column(DBTableConstants.DBFamilyMemberInfoTable.SEX, "TEXT", true, 0, null, 1));
            map4.put("classifyByAge", new TableInfo.Column("classifyByAge", "TEXT", true, 0, null, 1));
            map4.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, 1));
            map4.put("maskedMobile", new TableInfo.Column("maskedMobile", "TEXT", true, 0, null, 1));
            map4.put("maskedEmail", new TableInfo.Column("maskedEmail", "TEXT", true, 0, null, 1));
            map4.put(AcOpenGetTokenExecutor.COUNTRY_KEY, new TableInfo.Column(AcOpenGetTokenExecutor.COUNTRY_KEY, "TEXT", true, 0, null, 1));
            map4.put("nameHasModified", new TableInfo.Column("nameHasModified", "INTEGER", true, 0, null, 1));
            map4.put("registerTime", new TableInfo.Column("registerTime", "TEXT", true, 0, null, 1));
            map4.put("lastRequestTimestamp", new TableInfo.Column("lastRequestTimestamp", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo7 = new TableInfo("ac_open_account_info_tb", map4, new HashSet(0), new HashSet(0));
            TableInfo tableInfo8 = TableInfo.read(supportSQLiteDatabase, "ac_open_account_info_tb");
            if (!tableInfo7.equals(tableInfo8)) {
                return new RoomOpenHelper.ValidationResult(false, "ac_open_account_info_tb(com.oplus.accountsdk.open.core.storage.table.AcOpenAccountInfo).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
            }
            HashMap map5 = new HashMap(2);
            map5.put("packageName", new TableInfo.Column("packageName", "TEXT", true, 1, null, 1));
            map5.put("openId", new TableInfo.Column("openId", "TEXT", true, 0, null, 1));
            TableInfo tableInfo9 = new TableInfo("ac_open_device_info_tb", map5, new HashSet(0), new HashSet(0));
            TableInfo tableInfo10 = TableInfo.read(supportSQLiteDatabase, "ac_open_device_info_tb");
            if (!tableInfo9.equals(tableInfo10)) {
                return new RoomOpenHelper.ValidationResult(false, "ac_open_device_info_tb(com.oplus.accountsdk.open.core.storage.table.AcOpenDeviceInfo).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
            }
            HashMap map6 = new HashMap(3);
            map6.put("traceId", new TableInfo.Column("traceId", "TEXT", true, 0, null, 1));
            map6.put("chainContent", new TableInfo.Column("chainContent", "TEXT", true, 0, null, 1));
            map6.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
            TableInfo tableInfo11 = new TableInfo("ac_open_trace_chain_tb_new", map6, new HashSet(0), new HashSet(0));
            TableInfo tableInfo12 = TableInfo.read(supportSQLiteDatabase, "ac_open_trace_chain_tb_new");
            if (!tableInfo11.equals(tableInfo12)) {
                return new RoomOpenHelper.ValidationResult(false, "ac_open_trace_chain_tb_new(com.oplus.accountsdk.open.core.storage.table.AcOpenTraceChain).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
            }
            HashMap map7 = new HashMap(2);
            map7.put("configKey", new TableInfo.Column("configKey", "TEXT", true, 1, null, 1));
            map7.put("configValue", new TableInfo.Column("configValue", "INTEGER", true, 0, null, 1));
            TableInfo tableInfo13 = new TableInfo("ac_open_trace_config_tb", map7, new HashSet(0), new HashSet(0));
            TableInfo tableInfo14 = TableInfo.read(supportSQLiteDatabase, "ac_open_trace_config_tb");
            if (tableInfo13.equals(tableInfo14)) {
                return new RoomOpenHelper.ValidationResult(true, null);
            }
            return new RoomOpenHelper.ValidationResult(false, "ac_open_trace_config_tb(com.oplus.accountsdk.open.core.storage.table.AcOpenTraceConfig).\n Expected:\n" + tableInfo13 + "\n Found:\n" + tableInfo14);
        }
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() throws SQLException {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("PRAGMA defer_foreign_keys = TRUE");
            writableDatabase.execSQL("DELETE FROM `user_tb`");
            writableDatabase.execSQL("DELETE FROM `secondary_token_tb`");
            writableDatabase.execSQL("DELETE FROM `ac_open_account_token_tb`");
            writableDatabase.execSQL("DELETE FROM `ac_open_account_info_tb`");
            writableDatabase.execSQL("DELETE FROM `ac_open_device_info_tb`");
            writableDatabase.execSQL("DELETE FROM `ac_open_trace_chain_tb_new`");
            writableDatabase.execSQL("DELETE FROM `ac_open_trace_config_tb`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "user_tb", "secondary_token_tb", "ac_open_account_token_tb", "ac_open_account_info_tb", "ac_open_device_info_tb", "ac_open_trace_chain_tb_new", "ac_open_trace_config_tb");
    }

    @Override // androidx.room.RoomDatabase
    public SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new a(3), "6aca1a9c0606fdeffe5773b74d8bfff7", "d86f617f3424090cf9835b2827b61460")).build());
    }

    @Override // com.oplus.accountsdk.open.core.storage.db.AcOpenCipherDataBase
    public ec f() {
        ec ecVar;
        if (this.k != null) {
            return this.k;
        }
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new fc(this);
                }
                ecVar = this.k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ecVar;
    }

    @Override // com.oplus.accountsdk.open.core.storage.db.AcOpenCipherDataBase
    public jc g() {
        jc jcVar;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    this.l = new kc(this);
                }
                jcVar = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jcVar;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(@NonNull Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(zb.class, ac.c());
        map.put(bc.class, cc.b());
        map.put(ec.class, fc.d());
        map.put(jc.class, kc.d());
        map.put(ie.class, je.c());
        return map;
    }

    @Override // com.oplus.accountsdk.open.core.storage.db.AcOpenCipherDataBase
    public ie h() {
        ie ieVar;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = new je(this);
                }
                ieVar = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ieVar;
    }

    @Override // com.oplus.accountsdk.open.core.storage.db.AcOpenCipherDataBase
    public zb p() {
        zb zbVar;
        if (this.i != null) {
            return this.i;
        }
        synchronized (this) {
            try {
                if (this.i == null) {
                    this.i = new ac(this);
                }
                zbVar = this.i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zbVar;
    }

    @Override // com.oplus.accountsdk.open.core.storage.db.AcOpenCipherDataBase
    public bc q() {
        bc bcVar;
        if (this.j != null) {
            return this.j;
        }
        synchronized (this) {
            try {
                if (this.j == null) {
                    this.j = new cc(this);
                }
                bcVar = this.j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bcVar;
    }
}
