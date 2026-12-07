package com.oplus.accountsdk.open.core.storage.db;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.storage.table.AcOldAccountInfo;
import com.oplus.accountsdk.open.core.storage.table.AcOldSecondaryTokenInfo;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountInfo;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.accountsdk.open.core.storage.table.AcOpenDeviceInfo;
import com.oplus.accountsdk.open.core.storage.table.AcOpenTraceChain;
import com.oplus.accountsdk.open.core.storage.table.AcOpenTraceConfig;
import com.oplus.aiunit.vision.bc;
import com.oplus.aiunit.vision.ec;
import com.oplus.aiunit.vision.ie;
import com.oplus.aiunit.vision.jc;
import com.oplus.aiunit.vision.pc;
import com.oplus.aiunit.vision.pd;
import com.oplus.aiunit.vision.zb;
import java.io.File;
import java.nio.charset.StandardCharsets;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;

@Database(entities = {AcOldAccountInfo.class, AcOldSecondaryTokenInfo.class, AcOpenAccountToken.class, AcOpenAccountInfo.class, AcOpenDeviceInfo.class, AcOpenTraceChain.class, AcOpenTraceConfig.class}, version = 3)
/* loaded from: classes11.dex */
public abstract class AcOpenCipherDataBase extends RoomDatabase {
    public static final String g = "AcOpenCipherDataBase";
    public static volatile AcOpenCipherDataBase h;

    public class a extends RoomDatabase.Callback {
        @Override // androidx.room.RoomDatabase.Callback
        public void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
            AcLogUtil.i(AcOpenCipherDataBase.g, "onCreate");
        }

        @Override // androidx.room.RoomDatabase.Callback
        public void onDestructiveMigration(SupportSQLiteDatabase supportSQLiteDatabase) {
            AcLogUtil.i(AcOpenCipherDataBase.g, "onDestructiveMigration");
        }

        @Override // androidx.room.RoomDatabase.Callback
        public void onOpen(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            AcOpenCipherDataBase.m(supportSQLiteDatabase, "ac_open_trace_chain_tb_new", "id", 30);
        }
    }

    public static class b extends Migration {
        public final Context a;

        public b(int i, int i2, Context context) {
            super(i, i2);
            this.a = context.getApplicationContext();
        }

        public final String a(SupportSQLiteDatabase supportSQLiteDatabase) {
            try {
                Cursor cursorQuery = supportSQLiteDatabase.query("SELECT idToken FROM ac_open_account_token_tb LIMIT 1");
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String strO = AcOpenCipherDataBase.o(cursorQuery, "idToken", "RemoveAuthTokenMigration: Failed to get string from cursor");
                            cursorQuery.close();
                            return strO;
                        }
                    } finally {
                    }
                }
                if (cursorQuery == null) {
                    return null;
                }
                cursorQuery.close();
                return null;
            } catch (Exception e) {
                AcLogUtil.e(AcOpenCipherDataBase.g, "RemoveAuthTokenMigration: Failed to query idToken", e);
                return null;
            }
        }

        public final String b(SupportSQLiteDatabase supportSQLiteDatabase) {
            try {
                Cursor cursorQuery = supportSQLiteDatabase.query("SELECT openId FROM ac_open_device_info_tb LIMIT 1");
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String strO = AcOpenCipherDataBase.o(cursorQuery, "openId", "RemoveAuthTokenMigration: Failed to get string from cursor");
                            cursorQuery.close();
                            return strO;
                        }
                    } finally {
                    }
                }
                if (cursorQuery == null) {
                    return null;
                }
                cursorQuery.close();
                return null;
            } catch (Exception e) {
                AcLogUtil.e(AcOpenCipherDataBase.g, "RemoveAuthTokenMigration: Failed to query openId", e);
                return null;
            }
        }

        public final String c(SupportSQLiteDatabase supportSQLiteDatabase) {
            try {
                Cursor cursorQuery = supportSQLiteDatabase.query("SELECT primaryToken FROM user_tb WHERE alive = '1' LIMIT 1");
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String strO = AcOpenCipherDataBase.o(cursorQuery, "primaryToken", "RemoveAuthTokenMigration: Failed to get string from cursor");
                            cursorQuery.close();
                            return strO;
                        }
                    } finally {
                    }
                }
                if (cursorQuery == null) {
                    return null;
                }
                cursorQuery.close();
                return null;
            } catch (Exception e) {
                AcLogUtil.e(AcOpenCipherDataBase.g, "RemoveAuthTokenMigration: Failed to query primaryToken", e);
                return null;
            }
        }

        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
            String strB;
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `ac_open_auth_token_tb`");
            try {
                strB = b(supportSQLiteDatabase);
            } catch (Exception e) {
                AcLogUtil.e(AcOpenCipherDataBase.g, "RemoveAuthTokenMigration: Failed to migrate data to file", e);
            }
            if (strB != null && !strB.isEmpty()) {
                pd.d(this.a, strB, "X-Sys-DUID");
                AcLogUtil.i(AcOpenCipherDataBase.g, "RemoveAuthTokenMigration: Saved openId to file as duid: " + strB);
                String strA = a(supportSQLiteDatabase);
                if (strA == null || strA.isEmpty()) {
                    String strC = c(supportSQLiteDatabase);
                    if (strC == null || strC.isEmpty()) {
                        AcLogUtil.i(AcOpenCipherDataBase.g, "RemoveAuthTokenMigration: No account token and no primary token, skip token-related migration");
                        AcLogUtil.i(AcOpenCipherDataBase.g, "RemoveAuthTokenMigration: Dropped ac_open_auth_token_tb table");
                        return;
                    } else {
                        AcLogUtil.i(AcOpenCipherDataBase.g, "RemoveAuthTokenMigration: No account token, use old primaryToken for hash");
                        AcOpenCipherDataBase.s(this.a);
                        return;
                    }
                }
                AcOpenCipherDataBase.s(this.a);
                String strValueOf = String.valueOf(strA.hashCode());
                if ("0".equals(strValueOf)) {
                    return;
                }
                pd.d(this.a, strValueOf, AcBaseConstants.b.a);
                AcLogUtil.i(AcOpenCipherDataBase.g, "RemoveAuthTokenMigration: Saved token hash: " + strValueOf);
                return;
            }
            AcLogUtil.i(AcOpenCipherDataBase.g, "RemoveAuthTokenMigration: No openId found, skip migration");
        }
    }

    public static class c extends Migration {
        public c(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
            supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `ac_open_trace_chain_tb_new` (`traceId` TEXT NOT NULL,`chainContent` TEXT NOT NULL, `id` INTEGER PRIMARY KEY NOT NULL DEFAULT 0)");
            supportSQLiteDatabase.execSQL("INSERT INTO ac_open_trace_chain_tb_new(traceId, chainContent) SELECT traceId, chainContent FROM ac_open_trace_chain_tb");
            supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `ac_open_trace_chain_tb`");
        }
    }

    static {
        System.loadLibrary("sqlcipher");
    }

    public static void l(Context context, String str, String str2, String str3) {
        File databasePath = context.getDatabasePath(str);
        boolean zExists = databasePath.exists();
        String str4 = g;
        AcLogUtil.d(str4, "exists:" + zExists + "   path:" + databasePath.getAbsolutePath());
        if (zExists) {
            File databasePath2 = context.getDatabasePath(str2);
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
            try {
                try {
                    sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(databasePath.getAbsolutePath(), "", (SQLiteDatabase.CursorFactory) null, (DatabaseErrorHandler) null);
                    String strR = r(sQLiteDatabaseOpenOrCreateDatabase);
                    if (strR == null || strR.isEmpty()) {
                        AcLogUtil.i(str4, "convertToSQLCipheredDB: No account token and no primary token, skip token-related migration");
                    } else {
                        s(context);
                        AcLogUtil.i(str4, "convertToSQLCipheredDB: Saved login state hash: 1");
                    }
                    sQLiteDatabaseOpenOrCreateDatabase.rawExecSQL(String.format("ATTACH DATABASE '%s' AS encrypted KEY '%s'", databasePath2.getAbsolutePath(), str3), new Object[0]);
                    sQLiteDatabaseOpenOrCreateDatabase.rawExecSQL("select sqlcipher_export('encrypted')", new Object[0]);
                    sQLiteDatabaseOpenOrCreateDatabase.rawExecSQL("DETACH DATABASE encrypted", new Object[0]);
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                    if (sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                        sQLiteDatabaseOpenOrCreateDatabase.close();
                    }
                    AcLogUtil.d(str4, "delete:" + databasePath.delete());
                } catch (Exception e) {
                    AcLogUtil.e(g, "convertToSQLCipheredDB " + e.getMessage());
                    if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                        return;
                    }
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
            } catch (Throwable th) {
                if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
                throw th;
            }
        }
    }

    public static void m(SupportSQLiteDatabase supportSQLiteDatabase, String str, String str2, int i) {
        String str3 = String.format("CREATE TRIGGER trigger_delete_top AFTER insert ON %s BEGIN delete from %s where (select count(%s) from %s) > %d and %s in (select %s from %s order by %s desc limit (select count(%s) from %s) offset %d); END;", str, str, str2, str, Integer.valueOf(i), str2, str2, str, str2, str2, str, Integer.valueOf(i));
        supportSQLiteDatabase.beginTransaction();
        try {
            try {
                supportSQLiteDatabase.execSQL(str3);
                supportSQLiteDatabase.setTransactionSuccessful();
                supportSQLiteDatabase.endTransaction();
            } catch (Exception e) {
                AcLogUtil.e(g, e.getMessage() == null ? AbstractJsonLexerKt.NULL : e.getMessage());
                supportSQLiteDatabase.endTransaction();
            }
        } catch (Throwable th) {
            supportSQLiteDatabase.endTransaction();
            throw th;
        }
    }

    public static AcOpenCipherDataBase n(Context context, String str) {
        if (h == null) {
            synchronized (AcOpenCipherDataBase.class) {
                try {
                    if (h == null) {
                        Context applicationContext = context.getApplicationContext();
                        File databasePath = applicationContext.getDatabasePath("cipher_open_usercenter.db");
                        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                        l(context, "usercenter.db", "cipher_open_usercenter.db", str);
                        h = (AcOpenCipherDataBase) Room.databaseBuilder(applicationContext, AcOpenCipherDataBase.class, databasePath.getAbsolutePath()).openHelperFactory(new SupportOpenHelperFactory(bytes)).allowMainThreadQueries().setQueryExecutor(pc.b().a()).fallbackToDestructiveMigrationOnDowngrade().fallbackToDestructiveMigration().setJournalMode(RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING).enableMultiInstanceInvalidation().addCallback(new a()).addMigrations(new c(1, 2), new b(2, 3, context)).build();
                    }
                } finally {
                }
            }
        }
        return h;
    }

    public static String o(Cursor cursor, String str, String str2) {
        try {
            int columnIndex = cursor.getColumnIndex(str);
            if (columnIndex >= 0) {
                return cursor.getString(columnIndex);
            }
            return null;
        } catch (Exception e) {
            AcLogUtil.e(g, str2 + ": " + str, e);
            return null;
        }
    }

    public static String r(SQLiteDatabase sQLiteDatabase) {
        if (!t(sQLiteDatabase, "user_tb")) {
            AcLogUtil.i(g, "convertToSQLCipheredDB: legacy table user_tb not found");
            return null;
        }
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT primaryToken FROM user_tb WHERE alive = '1' LIMIT 1", (String[]) null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String strO = o(cursorRawQuery, "primaryToken", "convertToSQLCipheredDB: Failed to get string from cursor");
                        cursorRawQuery.close();
                        return strO;
                    }
                } finally {
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Exception e) {
            AcLogUtil.e(g, "convertToSQLCipheredDB: Failed to query primaryToken", e);
        }
        return null;
    }

    public static void s(Context context) {
        try {
            pd.d(context, "1", AcBaseConstants.b.f);
            AcLogUtil.i(g, "RemoveAuthTokenMigration: Saved login state hash: 1");
        } catch (Exception e) {
            AcLogUtil.e(g, "RemoveAuthTokenMigration: Failed to save login state hash", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean t(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z;
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name=?", new String[]{str});
            if (cursorRawQuery != null) {
                try {
                    z = cursorRawQuery.moveToFirst();
                } finally {
                }
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return z;
        } catch (Exception e) {
            AcLogUtil.e(g, "convertToSQLCipheredDB: Failed to check table existence: " + str, e);
            return false;
        }
    }

    public abstract ec f();

    public abstract jc g();

    public abstract ie h();

    public abstract zb p();

    public abstract bc q();
}
