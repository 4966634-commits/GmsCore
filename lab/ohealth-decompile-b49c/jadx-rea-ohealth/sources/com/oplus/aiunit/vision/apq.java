package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.heytap.sporthealth.blib.Consistents;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public final class apq {
    @WorkerThread
    public static Set<String> a(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
        try {
            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
            return hashSet;
        } finally {
            cursorRawQuery.close();
        }
    }

    public static void b(nkr nkrVar, SQLiteDatabase sQLiteDatabase) {
        if (nkrVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        File file = new File(g0r.a().zza(sQLiteDatabase.getPath()));
        if (!file.setReadable(false, false)) {
            nkrVar.G().a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            nkrVar.G().a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            nkrVar.G().a("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        nkrVar.G().a("Failed to turn on database write permission for owner");
    }

    @WorkerThread
    public static void c(nkr nkrVar, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws SQLException {
        if (nkrVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        if (!d(nkrVar, sQLiteDatabase, str)) {
            sQLiteDatabase.execSQL(str2);
        }
        try {
            Set<String> setA = a(sQLiteDatabase, str);
            for (String str4 : str3.split(Consistents.CONTACT_DOS)) {
                if (!setA.remove(str4)) {
                    throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                }
            }
            if (strArr != null) {
                for (int i = 0; i < strArr.length; i += 2) {
                    if (!setA.remove(strArr[i])) {
                        sQLiteDatabase.execSQL(strArr[i + 1]);
                    }
                }
            }
            if (setA.isEmpty()) {
                return;
            }
            nkrVar.G().c("Table has extra columns. table, columns", str, TextUtils.join(Consistents.SPLIT_DOS, setA));
        } catch (SQLiteException e) {
            nkrVar.B().b("Failed to verify columns on table that was just created", str);
            throw e;
        }
    }

    @WorkerThread
    public static boolean d(nkr nkrVar, SQLiteDatabase sQLiteDatabase, String str) {
        if (nkrVar == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                boolean zMoveToFirst = cursorQuery.moveToFirst();
                cursorQuery.close();
                return zMoveToFirst;
            } catch (SQLiteException e) {
                nkrVar.G().c("Error querying for table", str, e);
                if (cursorQuery == null) {
                    return false;
                }
                cursorQuery.close();
                return false;
            }
        } finally {
        }
    }
}
