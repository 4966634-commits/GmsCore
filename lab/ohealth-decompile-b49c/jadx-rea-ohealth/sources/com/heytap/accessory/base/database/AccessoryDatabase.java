package com.heytap.accessory.base.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.text.TextUtils;
import android.util.Pair;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.accessory.misc.utils.PlatformUtils;
import com.heytap.accessory.utils.HexUtils;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Database(entities = {d.class, q.class, h.class, j.class, com.heytap.accessory.base.database.a.class}, exportSchema = false, version = 6)
/* loaded from: classes3.dex */
public abstract class AccessoryDatabase extends RoomDatabase {
    public static volatile AccessoryDatabase a;
    public static final Migration b = new a(4, 5);
    public static final Migration c = new b(5, 6);

    public class a extends Migration {
        public a(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
            com.heytap.accessory.base.logging.a.a("AccessoryDatabase", "MIGRATION_4_5");
            supportSQLiteDatabase.execSQL("ALTER TABLE `ServiceDescription`  ADD COLUMN `awakenable` INTEGER NOT NULL DEFAULT(0)");
            supportSQLiteDatabase.execSQL("ALTER TABLE `Device`  ADD COLUMN `uuidType` INTEGER NOT NULL DEFAULT(0)");
        }
    }

    public class b extends Migration {
        public b(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
            com.heytap.accessory.base.logging.a.a("AccessoryDatabase", "MIGRATION_5_6");
            AccessoryDatabase.c(supportSQLiteDatabase);
        }
    }

    public static List<h> b(SupportSQLiteDatabase supportSQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = supportSQLiteDatabase.query("SELECT * FROM Device");
        while (cursorQuery.moveToNext()) {
            h hVar = new h();
            hVar.b(cursorQuery.getInt(cursorQuery.getColumnIndex("_id")));
            hVar.c(cursorQuery.getInt(cursorQuery.getColumnIndex("transportId")));
            hVar.e(cursorQuery.getString(cursorQuery.getColumnIndex("transportAddress")));
            hVar.a(cursorQuery.getString(cursorQuery.getColumnIndex(ServiceNodeBundleKeys.DEVICE_NAME)));
            hVar.a(cursorQuery.getInt(cursorQuery.getColumnIndex("checkSum")));
            arrayList.add(hVar);
        }
        cursorQuery.close();
        return arrayList;
    }

    public static void c(SupportSQLiteDatabase supportSQLiteDatabase) throws SQLException {
        supportSQLiteDatabase.execSQL("CREATE TABLE Device_tmp (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, transportId INTEGER NOT NULL, encTransportAddress TEXT, hmacTransportAddress TEXT, iv TEXT, deviceName TEXT NOT NULL, checkSum INTEGER NOT NULL, uuidType INTEGER NOT NULL)");
        try {
            List<h> listB = b(supportSQLiteDatabase);
            Iterator<h> it = listB.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            Iterator<h> it2 = listB.iterator();
            while (it2.hasNext()) {
                a(supportSQLiteDatabase, it2.next());
            }
        } catch (Exception e) {
            com.heytap.accessory.base.logging.a.b("AccessoryDatabase", "Device data not migrated", e);
        }
        supportSQLiteDatabase.execSQL("DROP TABLE Device");
        supportSQLiteDatabase.execSQL("ALTER TABLE Device_tmp RENAME TO Device");
    }

    public static AccessoryDatabase d() {
        if (a == null) {
            synchronized (AccessoryDatabase.class) {
                try {
                    if (a == null) {
                        a = a();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public abstract com.heytap.accessory.base.database.b b();

    public abstract f c();

    public abstract o e();

    public static AccessoryDatabase a() {
        return (AccessoryDatabase) Room.databaseBuilder(PlatformUtils.getDefaultStorageContext(), AccessoryDatabase.class, "accessory.db").addMigrations(b, c).allowMainThreadQueries().fallbackToDestructiveMigration().build();
    }

    public static void a(h hVar) throws NoSuchAlgorithmException, InvalidKeyException {
        if (TextUtils.isEmpty(hVar.g())) {
            return;
        }
        Pair<String, byte[]> pairA = com.heytap.accessory.security.e.a(hVar.g().getBytes());
        if (pairA != null) {
            hVar.d((String) pairA.first);
            hVar.b(HexUtils.byteArrayToHexStr((byte[]) pairA.second));
        }
        byte[] bArrB = com.heytap.accessory.security.e.b(hVar.g().getBytes());
        if (bArrB != null) {
            hVar.c(HexUtils.byteArrayToHexStr(bArrB));
        }
    }

    public static void a(SupportSQLiteDatabase supportSQLiteDatabase, h hVar) throws SQLException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Integer.valueOf(hVar.e()));
        contentValues.put("transportId", Integer.valueOf(hVar.h()));
        contentValues.put("encTransportAddress", hVar.c());
        contentValues.put("iv", hVar.f());
        contentValues.put("hmacTransportAddress", hVar.d());
        contentValues.put(ServiceNodeBundleKeys.DEVICE_NAME, hVar.b());
        contentValues.put("checkSum", Integer.valueOf(hVar.a()));
        contentValues.put("uuidType", (Integer) 0);
        supportSQLiteDatabase.insert("Device_tmp", 4, contentValues);
    }
}
