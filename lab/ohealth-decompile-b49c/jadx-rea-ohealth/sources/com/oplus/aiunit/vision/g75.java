package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import net.zetetic.database.sqlcipher.SQLiteDatabaseHook;

/* loaded from: classes8.dex */
public class g75 {
    public static void a(Context context, String str, String str2, String str3) throws IOException {
        File databasePath = context.getDatabasePath(str);
        boolean zExists = databasePath.exists();
        f2b.c("DbMigrateUtil", "exists:" + zExists + "   path:" + databasePath.getAbsolutePath());
        if (zExists) {
            File databasePath2 = context.getDatabasePath(str2);
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
            try {
                try {
                    sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(databasePath.getAbsolutePath(), "", (SQLiteDatabase.CursorFactory) null, (DatabaseErrorHandler) null, (SQLiteDatabaseHook) null);
                    sQLiteDatabaseOpenOrCreateDatabase.rawExecSQL(String.format("ATTACH DATABASE '%s' AS encrypted KEY '%s'", databasePath2.getAbsolutePath(), str3), new Object[0]);
                    sQLiteDatabaseOpenOrCreateDatabase.rawExecSQL("select sqlcipher_export('encrypted')", new Object[0]);
                    sQLiteDatabaseOpenOrCreateDatabase.rawExecSQL("DETACH DATABASE encrypted", new Object[0]);
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                    if (sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                        sQLiteDatabaseOpenOrCreateDatabase.close();
                    }
                    f2b.c("DbMigrateUtil", "delete:" + databasePath.delete());
                } catch (Exception e) {
                    f2b.g("DbMigrateUtil", "convertToSQLCipheredDB " + e.getMessage());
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
}
