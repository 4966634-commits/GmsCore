package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class g17 {
    public static final Object a = new Object();

    public class a implements Iterator<List<j17>> {
        public final List<j17> i = new ArrayList();
        public boolean j = true;
        public long k = 0;

        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public List<j17> next() {
            SQLiteDatabase sQLiteDatabaseC;
            g17 g17Var;
            int size;
            this.i.clear();
            synchronized (g17.a) {
                Cursor cursorQuery = null;
                try {
                    try {
                        sQLiteDatabaseC = grn.C();
                        try {
                            sQLiteDatabaseC.beginTransaction();
                            cursorQuery = sQLiteDatabaseC.query("table_exception_cache", null, "_id >=?", new String[]{String.valueOf(this.k)}, null, null, "_id asc", String.valueOf(20));
                            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                                do {
                                    this.i.add(j17.a(cursorQuery));
                                } while (cursorQuery.moveToNext());
                            }
                            sQLiteDatabaseC.setTransactionSuccessful();
                            g17.this.d(cursorQuery);
                            g17Var = g17.this;
                        } catch (Exception unused) {
                            g17.this.d(cursorQuery);
                            g17Var = g17.this;
                            g17Var.f(sQLiteDatabaseC);
                            size = this.i.size();
                            if (size > 0) {
                            }
                            this.j = size < 20;
                            return this.i;
                        } catch (Throwable th) {
                            th = th;
                            g17.this.d(cursorQuery);
                            g17.this.f(sQLiteDatabaseC);
                            throw th;
                        }
                    } finally {
                    }
                } catch (Exception unused2) {
                    sQLiteDatabaseC = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteDatabaseC = null;
                }
                g17Var.f(sQLiteDatabaseC);
            }
            size = this.i.size();
            if (size > 0) {
                this.k = this.i.get(size - 1).a + 1;
            }
            this.j = size < 20;
            return this.i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.j;
        }

        @Override // java.util.Iterator
        public void remove() {
            g17 g17Var;
            synchronized (g17.a) {
                SQLiteDatabase sQLiteDatabaseC = null;
                try {
                    try {
                        sQLiteDatabaseC = grn.C();
                        sQLiteDatabaseC.beginTransaction();
                        Iterator<j17> it = this.i.iterator();
                        while (it.hasNext()) {
                            sQLiteDatabaseC.delete("table_exception_cache", "_id =?", new String[]{String.valueOf(it.next().a)});
                        }
                        sQLiteDatabaseC.setTransactionSuccessful();
                        g17Var = g17.this;
                    } catch (Exception unused) {
                        g17Var = g17.this;
                    } catch (Throwable th) {
                        g17.this.f(sQLiteDatabaseC);
                        throw th;
                    }
                    g17Var.f(sQLiteDatabaseC);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static class b {
        public static final g17 a = new g17();
    }

    public static g17 g() {
        return b.a;
    }

    public final void d(Cursor cursor) {
        if (cursor != null) {
            try {
                if (cursor.isClosed()) {
                    return;
                }
                cursor.close();
            } catch (Throwable unused) {
            }
        }
    }

    public final void e(ContentValues contentValues, j17 j17Var, j17 j17Var2) {
        contentValues.clear();
        contentValues.put("module_id", Long.valueOf(j17Var.b));
        contentValues.put("event_time", Long.valueOf(j17Var.eventTime));
        contentValues.put("exception", j17Var.exception);
        contentValues.put(DBDataCollection.COUNT, Long.valueOf(j17Var.count + (j17Var2 == null ? 0L : j17Var2.count)));
        contentValues.put("module_version", j17Var.moduleVersion);
        contentValues.put("md5", j17Var.md5);
        contentValues.put("kv_properties", j17Var.kvProperties);
    }

    public final void f(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable unused) {
            }
        }
    }

    public void h(List<j17> list) {
        Throwable th;
        SQLiteDatabase sQLiteDatabaseC;
        if (list == null || list.isEmpty()) {
            return;
        }
        synchronized (a) {
            Cursor cursor = null;
            try {
                try {
                    sQLiteDatabaseC = grn.C();
                    try {
                        sQLiteDatabaseC.beginTransaction();
                        ContentValues contentValues = new ContentValues();
                        Cursor cursorQuery = null;
                        for (j17 j17Var : list) {
                            try {
                                String[] strArr = {String.valueOf(j17Var.b), j17Var.md5};
                                cursorQuery = sQLiteDatabaseC.query("table_exception_cache", null, "module_id =? AND md5 =? ", strArr, null, null, null);
                                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                                    e(contentValues, j17Var, null);
                                    sQLiteDatabaseC.insert("table_exception_cache", null, contentValues);
                                } else {
                                    e(contentValues, j17Var, j17.a(cursorQuery));
                                    sQLiteDatabaseC.update("table_exception_cache", contentValues, "module_id =? AND md5 =? ", strArr);
                                }
                                d(cursorQuery);
                            } catch (Exception unused) {
                                cursor = cursorQuery;
                                d(cursor);
                                f(sQLiteDatabaseC);
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = cursorQuery;
                                d(cursor);
                                f(sQLiteDatabaseC);
                                throw th;
                            }
                        }
                        sQLiteDatabaseC.setTransactionSuccessful();
                        d(cursorQuery);
                    } catch (Exception unused2) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } finally {
                }
            } catch (Exception unused3) {
                sQLiteDatabaseC = null;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabaseC = null;
            }
            f(sQLiteDatabaseC);
        }
    }

    public a i() {
        return new a();
    }
}
