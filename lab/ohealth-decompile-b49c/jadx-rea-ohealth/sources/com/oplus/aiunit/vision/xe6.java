package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBDisturbSleep;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class xe6 implements pe6 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBDisturbSleep> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBDisturbSleep> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBDisturbSleep> d = new c();

    public class a extends EntityInsertAdapter<DBDisturbSleep> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBDisturbSleep dBDisturbSleep) {
            if (dBDisturbSleep.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBDisturbSleep.getSsoid());
            }
            if (dBDisturbSleep.getPackageName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBDisturbSleep.getPackageName());
            }
            if (dBDisturbSleep.getAppName() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBDisturbSleep.getAppName());
            }
            sQLiteStatement.mo4745bindLong(4, dBDisturbSleep.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBDisturbSleep.getUseTime());
            sQLiteStatement.mo4745bindLong(6, dBDisturbSleep.getSyncStatus());
            sQLiteStatement.mo4745bindLong(7, dBDisturbSleep.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBDisturbSleep` (`ssoid`,`package_name`,`app_name`,`start_timestamp`,`use_time`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBDisturbSleep> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBDisturbSleep dBDisturbSleep) {
            if (dBDisturbSleep.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBDisturbSleep.getSsoid());
            }
            if (dBDisturbSleep.getPackageName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBDisturbSleep.getPackageName());
            }
            sQLiteStatement.mo4745bindLong(3, dBDisturbSleep.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBDisturbSleep` WHERE `ssoid` = ? AND `package_name` = ? AND `start_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBDisturbSleep> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBDisturbSleep dBDisturbSleep) {
            if (dBDisturbSleep.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBDisturbSleep.getSsoid());
            }
            if (dBDisturbSleep.getPackageName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBDisturbSleep.getPackageName());
            }
            if (dBDisturbSleep.getAppName() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBDisturbSleep.getAppName());
            }
            sQLiteStatement.mo4745bindLong(4, dBDisturbSleep.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBDisturbSleep.getUseTime());
            sQLiteStatement.mo4745bindLong(6, dBDisturbSleep.getSyncStatus());
            sQLiteStatement.mo4745bindLong(7, dBDisturbSleep.getModifiedTimestamp());
            if (dBDisturbSleep.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBDisturbSleep.getSsoid());
            }
            if (dBDisturbSleep.getPackageName() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBDisturbSleep.getPackageName());
            }
            sQLiteStatement.mo4745bindLong(10, dBDisturbSleep.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBDisturbSleep` SET `ssoid` = ?,`package_name` = ?,`app_name` = ?,`start_timestamp` = ?,`use_time` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `package_name` = ? AND `start_timestamp` = ?";
        }
    }

    public xe6(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List f(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select *from DBDisturbSleep where ssoid = ? and sync_status = 0 and start_timestamp between ? and ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            long j3 = i;
            sQLiteStatementPrepare.mo4745bindLong(4, j3);
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.PACKAGE_NAME);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.APP_NAME);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.USE_TIME);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBDisturbSleep dBDisturbSleep = new DBDisturbSleep();
                String text = null;
                dBDisturbSleep.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBDisturbSleep.setPackageName(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                }
                dBDisturbSleep.setAppName(text);
                dBDisturbSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBDisturbSleep.setUseTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBDisturbSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBDisturbSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                arrayList.add(dBDisturbSleep);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer h(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBDisturbSleep where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.step();
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List k(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBDisturbSleep where ssoid = ? and start_timestamp between ? and ? order by start_timestamp desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.PACKAGE_NAME);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.APP_NAME);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.USE_TIME);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBDisturbSleep dBDisturbSleep = new DBDisturbSleep();
                String text = null;
                dBDisturbSleep.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBDisturbSleep.setPackageName(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                }
                dBDisturbSleep.setAppName(text);
                dBDisturbSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBDisturbSleep.setUseTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBDisturbSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBDisturbSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                arrayList.add(dBDisturbSleep);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer l(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBDisturbSleep where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.step();
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> p() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public List<Long> a(final List<DBDisturbSleep> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.te6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.r(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pe6
    public int b(final List<DBDisturbSleep> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ve6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.s(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public List<DBDisturbSleep> c(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ue6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xe6.k(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pe6
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.we6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xe6.h(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public List<DBDisturbSleep> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.se6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xe6.f(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pe6
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.re6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xe6.l(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public List<DBDisturbSleep> i(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qe6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    public final DBDisturbSleep o(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DisturbSleep.PACKAGE_NAME);
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DisturbSleep.APP_NAME);
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "start_timestamp");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DisturbSleep.USE_TIME);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        DBDisturbSleep dBDisturbSleep = new DBDisturbSleep();
        if (columnIndex != -1) {
            dBDisturbSleep.setSsoid(sQLiteStatement.isNull(columnIndex) ? null : sQLiteStatement.getText(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBDisturbSleep.setPackageName(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBDisturbSleep.setAppName(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBDisturbSleep.setStartTimestamp(sQLiteStatement.getLong(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBDisturbSleep.setUseTime((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBDisturbSleep.setSyncStatus((int) sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBDisturbSleep.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex7));
        }
        return dBDisturbSleep;
    }

    public final /* synthetic */ List q(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(o(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List r(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer s(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
