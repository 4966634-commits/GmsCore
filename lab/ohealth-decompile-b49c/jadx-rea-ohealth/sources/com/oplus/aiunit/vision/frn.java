package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes12.dex */
public class frn extends SQLiteOpenHelper {
    public static volatile frn i;
    public static volatile SQLiteDatabase j;

    public frn(Context context) {
        super(context, "track_crash_collector_db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    public static SQLiteDatabase C() {
        if (i == null) {
            synchronized (frn.class) {
                try {
                    if (i == null) {
                        i = new frn(x64.a());
                    }
                } finally {
                }
            }
        }
        if (j == null || !j.isOpen()) {
            synchronized (frn.class) {
                try {
                    if (j == null || !j.isOpen()) {
                        j = i.getWritableDatabase();
                    }
                } finally {
                }
            }
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006b A[LOOP:0: B:32:0x006b->B:38:0x008f, LOOP_START, PHI: r4
  0x006b: PHI (r4v5 int) = (r4v1 int), (r4v6 int) binds: [B:31:0x0069, B:38:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String B(SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
        String[] strArr;
        Cursor cursor = null;
        strArr = null;
        String[] strArr2 = null;
        Cursor cursor2 = null;
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(" + str + ")", null);
            if (cursorRawQuery != null) {
                try {
                    int columnIndex = cursorRawQuery.getColumnIndex("name");
                    if (-1 == columnIndex) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception unused) {
                        }
                        return null;
                    }
                    strArr2 = new String[cursorRawQuery.getCount()];
                    cursorRawQuery.moveToFirst();
                    int i2 = 0;
                    while (!cursorRawQuery.isAfterLast()) {
                        strArr2[i2] = cursorRawQuery.getString(columnIndex);
                        i2++;
                        cursorRawQuery.moveToNext();
                    }
                } catch (Exception unused2) {
                    String[] strArr3 = strArr2;
                    cursor2 = cursorRawQuery;
                    strArr = strArr3;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    strArr2 = strArr;
                    StringBuffer stringBuffer = new StringBuffer();
                    if (strArr2 != null) {
                    }
                    return stringBuffer.toString();
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            }
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused5) {
                }
            }
        } catch (Exception unused6) {
            strArr = null;
        } catch (Throwable th2) {
            th = th2;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        if (strArr2 != null) {
            for (int i3 = 0; i3 < strArr2.length; i3++) {
                if (i3 == strArr2.length - 1) {
                    stringBuffer2.append(strArr2[i3]);
                } else {
                    stringBuffer2.append(strArr2[i3] + Consistents.CONTACT_DOS);
                }
            }
        }
        return stringBuffer2.toString();
    }

    public final boolean S(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("select count(*) as c from sqlite_master where type ='table' and name ='" + str.trim() + "' ", null);
            if (cursorRawQuery.moveToNext()) {
                if (cursorRawQuery.getInt(0) > 0) {
                    z = true;
                }
            }
        } catch (Exception unused) {
            if (cursorRawQuery != null) {
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        try {
            cursorRawQuery.close();
        } catch (Exception unused3) {
        }
        return z;
    }

    public final void T(SQLiteDatabase sQLiteDatabase, String[] strArr) {
        try {
            if (strArr != null) {
                try {
                    try {
                    } catch (Exception unused) {
                        v(sQLiteDatabase, strArr);
                        h(sQLiteDatabase);
                    }
                    if (strArr.length == 0) {
                        sQLiteDatabase.endTransaction();
                    } else {
                        sQLiteDatabase.beginTransaction();
                        for (String str : strArr) {
                            if (S(sQLiteDatabase, str)) {
                                sQLiteDatabase.execSQL("ALTER TABLE " + str + " RENAME TO " + (str + "_temp"));
                            }
                        }
                        h(sQLiteDatabase);
                        for (String str2 : strArr) {
                            String str3 = str2 + "_temp";
                            if (S(sQLiteDatabase, str3)) {
                                String strB = B(sQLiteDatabase, str3);
                                try {
                                    sQLiteDatabase.execSQL("INSERT INTO " + str2 + " (" + strB + ")  SELECT " + strB + " FROM " + str3);
                                } catch (Exception unused2) {
                                }
                                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str3);
                            }
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        sQLiteDatabase.endTransaction();
                    }
                } finally {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception unused3) {
                    }
                }
            } else {
                sQLiteDatabase.endTransaction();
            }
        } catch (Exception unused4) {
        }
    }

    public final void h(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE table_exception_cache (_id INTEGER PRIMARY KEY AUTOINCREMENT,module_id INTEGER,event_time INTEGER,exception Text,count INTEGER,module_version Text,md5 Text,kv_properties Text);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        h(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        T(sQLiteDatabase, new String[]{"table_exception_cache"});
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        T(sQLiteDatabase, new String[]{"table_exception_cache"});
    }

    public final void v(SQLiteDatabase sQLiteDatabase, String[] strArr) throws SQLException {
        int i2 = 0;
        while (strArr != null) {
            try {
                if (i2 >= strArr.length) {
                    return;
                }
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + strArr[i2]);
                i2++;
            } catch (Exception unused) {
                return;
            }
        }
    }
}
