package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepHeartRateStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class h4j implements y3j {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSleepHeartRateStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSleepHeartRateStat> c = new b();

    public class a extends EntityInsertAdapter<DBSleepHeartRateStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSleepHeartRateStat dBSleepHeartRateStat) {
            if (dBSleepHeartRateStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepHeartRateStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSleepHeartRateStat.getDate());
            sQLiteStatement.mo4745bindLong(3, dBSleepHeartRateStat.getMinHeartRate());
            sQLiteStatement.mo4745bindLong(4, dBSleepHeartRateStat.getMaxHeartRate());
            sQLiteStatement.mo4745bindLong(5, dBSleepHeartRateStat.getReasonableRangeLow());
            sQLiteStatement.mo4745bindLong(6, dBSleepHeartRateStat.getReasonableRangeHigh());
            sQLiteStatement.mo4745bindLong(7, dBSleepHeartRateStat.getWarningNumber());
            sQLiteStatement.mo4745bindLong(8, dBSleepHeartRateStat.getAvgSleepHeartRate());
            sQLiteStatement.mo4745bindLong(9, dBSleepHeartRateStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(10, dBSleepHeartRateStat.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSleepHeartRateStat` (`ssoid`,`date`,`min_hr`,`max_hr`,`reasonable_range_low`,`reasonable_range_high`,`warning_number`,`avg_sleep_heart_rate`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSleepHeartRateStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSleepHeartRateStat dBSleepHeartRateStat) {
            if (dBSleepHeartRateStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepHeartRateStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSleepHeartRateStat.getDate());
            sQLiteStatement.mo4745bindLong(3, dBSleepHeartRateStat.getMinHeartRate());
            sQLiteStatement.mo4745bindLong(4, dBSleepHeartRateStat.getMaxHeartRate());
            sQLiteStatement.mo4745bindLong(5, dBSleepHeartRateStat.getReasonableRangeLow());
            sQLiteStatement.mo4745bindLong(6, dBSleepHeartRateStat.getReasonableRangeHigh());
            sQLiteStatement.mo4745bindLong(7, dBSleepHeartRateStat.getWarningNumber());
            sQLiteStatement.mo4745bindLong(8, dBSleepHeartRateStat.getAvgSleepHeartRate());
            sQLiteStatement.mo4745bindLong(9, dBSleepHeartRateStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(10, dBSleepHeartRateStat.getModifiedTimestamp());
            if (dBSleepHeartRateStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBSleepHeartRateStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(12, dBSleepHeartRateStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSleepHeartRateStat` SET `ssoid` = ?,`date` = ?,`min_hr` = ?,`max_hr` = ?,`reasonable_range_low` = ?,`reasonable_range_high` = ?,`warning_number` = ?,`avg_sleep_heart_rate` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public h4j(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List d(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepHeartRateStat where ssoid = ? and max_hr > 0 and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_low");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_high");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSleepHeartRateStat.WARNING_NUMBER);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_sleep_heart_rate");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                arrayList.add(new DBSleepHeartRateStat(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i5;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBSleepHeartRateStat i(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select ssoid, 0 as date, min(sleep_heart_rate_range_low) as min_hr, max(sleep_heart_rate_range_high) as max_hr, min(heart_rate_reasonable_range_low) as reasonable_range_low, max(heart_rate_reasonable_range_high) as reasonable_range_high, avg(avg_sleep_heart_rate) as avg_sleep_heart_rate, 0 as warning_number, sync_status, 0 as modified_timestamp from DBSleepIndex where ssoid = ? and data_created_timestamp between ? and ? order by data_created_timestamp asc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            DBSleepHeartRateStat dBSleepHeartRateStat = null;
            if (sQLiteStatementPrepare.step()) {
                dBSleepHeartRateStat = new DBSleepHeartRateStat(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), (int) sQLiteStatementPrepare.getLong(1), (int) sQLiteStatementPrepare.getLong(2), (int) sQLiteStatementPrepare.getLong(3), (int) sQLiteStatementPrepare.getLong(4), (int) sQLiteStatementPrepare.getLong(5), (int) sQLiteStatementPrepare.getLong(7), (int) sQLiteStatementPrepare.getLong(6), (int) sQLiteStatementPrepare.getLong(8), sQLiteStatementPrepare.getLong(9));
            }
            sQLiteStatementPrepare.close();
            return dBSleepHeartRateStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List k(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, date, min_hr, max_hr, reasonable_range_low, reasonable_range_high,warning_number, avg_sleep_heart_rate, sync_status, modified_timestamp from DBSleepHeartRateStat where ssoid = ? and sync_status = 0 and max_hr > 0 and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int i5 = 3;
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            int i6 = 4;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            int i7 = 5;
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            int i8 = 6;
            sQLiteStatementPrepare.mo4745bindLong(6, i4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBSleepHeartRateStat(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), (int) sQLiteStatementPrepare.getLong(1), (int) sQLiteStatementPrepare.getLong(2), (int) sQLiteStatementPrepare.getLong(i5), (int) sQLiteStatementPrepare.getLong(i6), (int) sQLiteStatementPrepare.getLong(i7), (int) sQLiteStatementPrepare.getLong(i8), (int) sQLiteStatementPrepare.getLong(7), (int) sQLiteStatementPrepare.getLong(8), sQLiteStatementPrepare.getLong(9)));
                i5 = 3;
                i6 = 4;
                i7 = 5;
                i8 = 6;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long m(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSleepHeartRateStat where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List n(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepHeartRateStat where ssoid = ? and max_hr > 0 and date between ? and ? order by  case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            sQLiteStatementPrepare.mo4745bindLong(6, i4);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_low");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_high");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSleepHeartRateStat.WARNING_NUMBER);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_sleep_heart_rate");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                arrayList.add(new DBSleepHeartRateStat(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow3 = i6;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List o(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            Iterator it = list.iterator();
            int i = 2;
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    sQLiteStatementPrepare.mo4746bindNull(i);
                } else {
                    sQLiteStatementPrepare.mo4745bindLong(i, r3.intValue());
                }
                i++;
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_low");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reasonable_range_high");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSleepHeartRateStat.WARNING_NUMBER);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_sleep_heart_rate");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                arrayList.add(new DBSleepHeartRateStat(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow3 = i3;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> r() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.y3j
    public List<Long> a(final List<DBSleepHeartRateStat> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.c4j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.t(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y3j
    public DBSleepHeartRateStat b(final String str, final long j, final long j2) {
        return (DBSleepHeartRateStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.e4j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h4j.i(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y3j
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.d4j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h4j.m(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.y3j
    public List<DBSleepHeartRateStat> e(final String str, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.a4j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h4j.d(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y3j
    public List<DBSleepHeartRateStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.g4j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h4j.k(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y3j
    public List<DBSleepHeartRateStat> g(final String str, final int i, final int i2, final int i3, final int i4) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.b4j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h4j.n(str, i, i2, i3, i4, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y3j
    public List<DBSleepHeartRateStat> j(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.z3j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.s(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y3j
    public List<DBSleepHeartRateStat> l(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBSleepHeartRateStat where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list.size());
        sb.append(") and sync_status = 0");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.f4j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h4j.o(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    public final DBSleepHeartRateStat q(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "min_hr");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_hr");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "reasonable_range_low");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "reasonable_range_high");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSleepHeartRateStat.WARNING_NUMBER);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "avg_sleep_heart_rate");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        String text = null;
        if (columnIndex != -1 && !sQLiteStatement.isNull(columnIndex)) {
            text = sQLiteStatement.getText(columnIndex);
        }
        return new DBSleepHeartRateStat(text, columnIndex2 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex2), columnIndex3 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex3), columnIndex4 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex4), columnIndex5 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex5), columnIndex6 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex6), columnIndex7 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex7), columnIndex8 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex8), columnIndex9 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex9), columnIndex10 == -1 ? 0L : sQLiteStatement.getLong(columnIndex10));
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
