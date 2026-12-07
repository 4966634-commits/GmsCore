package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteDatabase;

/* loaded from: classes2.dex */
public class cn4 {
    public static SQLiteDatabase a;
    public static String b;

    public static void a() {
        SQLiteDatabase sQLiteDatabase = a;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        a.close();
        a = null;
    }

    public static SQLiteDatabase b(String str) {
        b = str;
        if (a == null) {
            synchronized (cn4.class) {
                a = c();
            }
        }
        return a;
    }

    public static SQLiteDatabase c() {
        return SQLiteDatabase.openDatabase(b + "/usetrace.db", null, 1);
    }
}
