package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db;

import android.content.Context;
import android.database.SQLException;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.db4;
import com.oplus.aiunit.vision.dc4;
import com.oplus.aiunit.vision.g75;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.ulf;
import com.oplus.aiunit.vision.uy6;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import net.zetetic.database.sqlcipher.SQLiteConnection;
import net.zetetic.database.sqlcipher.SQLiteDatabaseHook;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;

@Database(entities = {dc4.class}, exportSchema = false, version = 4)
/* loaded from: classes2.dex */
public abstract class CreationDatabase extends RoomDatabase {
    public static volatile CreationDatabase g;
    public static final Object h = new Object();
    public static final Migration i = new b(1, 2);
    public static final Migration j = new c(2, 3);
    public static final Migration k = new d(3, 4);

    public class a implements SQLiteDatabaseHook {
        @Override // net.zetetic.database.sqlcipher.SQLiteDatabaseHook
        public void postKey(SQLiteConnection sQLiteConnection) {
        }

        @Override // net.zetetic.database.sqlcipher.SQLiteDatabaseHook
        public void preKey(SQLiteConnection sQLiteConnection) {
        }
    }

    public class b extends Migration {
        public b(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
            supportSQLiteDatabase.execSQL("alter table creationrecord add column isDelete INTEGER NOT NULL default 0");
        }
    }

    public class c extends Migration {
        public c(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
            supportSQLiteDatabase.execSQL("alter table creationrecord add column packageName TEXT");
        }
    }

    public class d extends Migration {
        public d(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.migration.Migration
        public void migrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
            supportSQLiteDatabase.execSQL("alter table creationrecord add column isLinkageTemplate INTEGER NOT NULL default 0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00aa A[Catch: all -> 0x0072, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0014, B:9:0x006a, B:15:0x008f, B:14:0x0075, B:16:0x00aa, B:17:0x00ac), top: B:21:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CreationDatabase g() {
        CreationDatabase creationDatabase;
        synchronized (h) {
            if (g == null) {
                Context contextA = jf8.a();
                i(contextA);
                String strH = h(contextA);
                if (strH != null) {
                    g = (CreationDatabase) Room.databaseBuilder(contextA.getApplicationContext(), CreationDatabase.class, "creation_encrypted.db").addMigrations(i).addMigrations(j).addMigrations(k).fallbackToDestructiveMigration().openHelperFactory(new SupportOpenHelperFactory(strH.getBytes(StandardCharsets.UTF_8), new a(), true)).build();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    hnp.a("CreationDatabase", "Migrate start");
                    try {
                        g75.a(contextA, "creation.db", "creation_encrypted.db", strH);
                    } catch (IOException e) {
                        hnp.b("CreationDatabase", "Migrate error:" + e.getMessage());
                    }
                    hnp.a("CreationDatabase", "Migrate end:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    creationDatabase = g;
                } else {
                    creationDatabase = g;
                }
            }
        }
        return creationDatabase;
    }

    public static String h(Context context) {
        String strA = uy6.a(context.getApplicationContext(), tg0.i);
        if (strA == null) {
            return null;
        }
        return strA.trim();
    }

    private static void i(Context context) {
        try {
            System.loadLibrary("sqlcipher");
        } catch (UnsatisfiedLinkError e) {
            hnp.d("CreationDatabase", "System.loadLibrary failed, trying ReLinker: " + e.getMessage());
            try {
                ulf.a(context, "sqlcipher");
            } catch (Throwable th) {
                hnp.d("CreationDatabase", "ReLinker loadLibrary failed: " + th.getMessage());
                c0f.k("CreationDatabase, loadLibrary error");
            }
        }
    }

    public abstract db4 f();
}
