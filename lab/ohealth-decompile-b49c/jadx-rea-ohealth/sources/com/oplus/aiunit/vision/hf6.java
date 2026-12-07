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
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBDisturbSleepStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class hf6 implements ye6 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBDisturbSleepStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBDisturbSleepStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBDisturbSleepStat> d = new c();

    public class a extends EntityInsertAdapter<DBDisturbSleepStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBDisturbSleepStat dBDisturbSleepStat) {
            if (dBDisturbSleepStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBDisturbSleepStat.getSsoid());
            }
            if (dBDisturbSleepStat.getPackageName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBDisturbSleepStat.getPackageName());
            }
            if (dBDisturbSleepStat.getAppName() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBDisturbSleepStat.getAppName());
            }
            sQLiteStatement.mo4745bindLong(4, dBDisturbSleepStat.getTotalDuration());
            sQLiteStatement.mo4745bindLong(5, dBDisturbSleepStat.getLunchCount());
            sQLiteStatement.mo4745bindLong(6, dBDisturbSleepStat.getDate());
            if (dBDisturbSleepStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBDisturbSleepStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(8, dBDisturbSleepStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(9, dBDisturbSleepStat.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBDisturbSleepStat` (`ssoid`,`package_name`,`app_name`,`use_time`,`lunch_count`,`date`,`timezone`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBDisturbSleepStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBDisturbSleepStat dBDisturbSleepStat) {
            if (dBDisturbSleepStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBDisturbSleepStat.getSsoid());
            }
            if (dBDisturbSleepStat.getPackageName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBDisturbSleepStat.getPackageName());
            }
            sQLiteStatement.mo4745bindLong(3, dBDisturbSleepStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBDisturbSleepStat` WHERE `ssoid` = ? AND `package_name` = ? AND `date` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBDisturbSleepStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBDisturbSleepStat dBDisturbSleepStat) {
            if (dBDisturbSleepStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBDisturbSleepStat.getSsoid());
            }
            if (dBDisturbSleepStat.getPackageName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBDisturbSleepStat.getPackageName());
            }
            if (dBDisturbSleepStat.getAppName() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBDisturbSleepStat.getAppName());
            }
            sQLiteStatement.mo4745bindLong(4, dBDisturbSleepStat.getTotalDuration());
            sQLiteStatement.mo4745bindLong(5, dBDisturbSleepStat.getLunchCount());
            sQLiteStatement.mo4745bindLong(6, dBDisturbSleepStat.getDate());
            if (dBDisturbSleepStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBDisturbSleepStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(8, dBDisturbSleepStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(9, dBDisturbSleepStat.getModifiedTimestamp());
            if (dBDisturbSleepStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBDisturbSleepStat.getSsoid());
            }
            if (dBDisturbSleepStat.getPackageName() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBDisturbSleepStat.getPackageName());
            }
            sQLiteStatement.mo4745bindLong(12, dBDisturbSleepStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBDisturbSleepStat` SET `ssoid` = ?,`package_name` = ?,`app_name` = ?,`use_time` = ?,`lunch_count` = ?,`date` = ?,`timezone` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `package_name` = ? AND `date` = ?";
        }
    }

    public hf6(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List b(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select *from DBDisturbSleepStat where ssoid = ? and sync_status = 0");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.PACKAGE_NAME);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.APP_NAME);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.USE_TIME);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.LUNCH_COUNT);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBDisturbSleepStat dBDisturbSleepStat = new DBDisturbSleepStat();
                String text = null;
                dBDisturbSleepStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBDisturbSleepStat.setPackageName(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBDisturbSleepStat.setAppName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBDisturbSleepStat.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBDisturbSleepStat.setLunchCount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBDisturbSleepStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                dBDisturbSleepStat.setTimezone(text);
                dBDisturbSleepStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBDisturbSleepStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBDisturbSleepStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer e(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBDisturbSleepStat where ssoid = ?");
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

    public static /* synthetic */ Object f(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBDisturbSleepStat where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return null;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List m(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBDisturbSleepStat where ssoid = ? and date between ? and ? order by date desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            sQLiteStatementPrepare.mo4745bindLong(4, i3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.PACKAGE_NAME);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.APP_NAME);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.USE_TIME);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DisturbSleep.LUNCH_COUNT);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBDisturbSleepStat dBDisturbSleepStat = new DBDisturbSleepStat();
                String text = null;
                dBDisturbSleepStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBDisturbSleepStat.setPackageName(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBDisturbSleepStat.setAppName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBDisturbSleepStat.setTotalDuration(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBDisturbSleepStat.setLunchCount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBDisturbSleepStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                dBDisturbSleepStat.setTimezone(text);
                dBDisturbSleepStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBDisturbSleepStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                arrayList.add(dBDisturbSleepStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer n(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer o(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select max(date) from DBDisturbSleepStat where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> r() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ye6
    public List<Long> a(final List<DBDisturbSleepStat> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.cf6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.t(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ye6
    public void d(final String str) {
        DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.gf6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hf6.f(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ye6
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.af6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hf6.e(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ye6
    public List<DBDisturbSleepStat> h(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.df6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hf6.b(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ye6
    public List<DBDisturbSleepStat> i(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ze6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.s(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ye6
    public int j(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ff6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hf6.o(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ye6
    public int k(SimpleSQLiteQuery simpleSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(simpleSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bf6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hf6.n(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ye6
    public List<DBDisturbSleepStat> l(final int i, final int i2, final int i3, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ef6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hf6.m(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    public final DBDisturbSleepStat q(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DisturbSleep.PACKAGE_NAME);
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DisturbSleep.APP_NAME);
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DisturbSleep.USE_TIME);
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DisturbSleep.LUNCH_COUNT);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        DBDisturbSleepStat dBDisturbSleepStat = new DBDisturbSleepStat();
        if (columnIndex != -1) {
            dBDisturbSleepStat.setSsoid(sQLiteStatement.isNull(columnIndex) ? null : sQLiteStatement.getText(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBDisturbSleepStat.setPackageName(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBDisturbSleepStat.setAppName(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBDisturbSleepStat.setTotalDuration(sQLiteStatement.getLong(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBDisturbSleepStat.setLunchCount((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBDisturbSleepStat.setDate((int) sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBDisturbSleepStat.setTimezone(sQLiteStatement.isNull(columnIndex7) ? null : sQLiteStatement.getText(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBDisturbSleepStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBDisturbSleepStat.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex9));
        }
        return dBDisturbSleepStat;
    }

    public final /* synthetic */ List s(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(q(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List t(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }
}
