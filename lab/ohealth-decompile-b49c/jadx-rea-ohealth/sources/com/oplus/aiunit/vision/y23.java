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
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpine;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class y23 implements o23 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBCervicalSpine> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBCervicalSpine> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBCervicalSpine> d = new c();

    public class a extends EntityInsertAdapter<DBCervicalSpine> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBCervicalSpine dBCervicalSpine) {
            if (dBCervicalSpine.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBCervicalSpine.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBCervicalSpine.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(3, dBCervicalSpine.getEndTimestamp());
            if (dBCervicalSpine.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBCervicalSpine.getDataClient());
            }
            if (dBCervicalSpine.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBCervicalSpine.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(6, dBCervicalSpine.getLowHeadSeconds());
            sQLiteStatement.mo4745bindLong(7, dBCervicalSpine.getWearSeconds());
            sQLiteStatement.mo4745bindLong(8, dBCervicalSpine.getGoodSeconds());
            sQLiteStatement.mo4745bindLong(9, dBCervicalSpine.getMildSeconds());
            sQLiteStatement.mo4745bindLong(10, dBCervicalSpine.getHeavySeconds());
            sQLiteStatement.mo4745bindLong(11, dBCervicalSpine.getLowHeadPercent());
            sQLiteStatement.mo4745bindLong(12, dBCervicalSpine.getSyncStatus());
            sQLiteStatement.mo4745bindLong(13, dBCervicalSpine.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBCervicalSpine` (`ssoid`,`start_timestamp`,`end_timestamp`,`data_client`,`client_model`,`low_head_seconds`,`wear_seconds`,`good_seconds`,`mild_seconds`,`heavy_seconds`,`low_head_percent`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBCervicalSpine> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBCervicalSpine dBCervicalSpine) {
            if (dBCervicalSpine.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBCervicalSpine.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBCervicalSpine.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBCervicalSpine` WHERE `ssoid` = ? AND `start_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBCervicalSpine> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBCervicalSpine dBCervicalSpine) {
            if (dBCervicalSpine.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBCervicalSpine.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBCervicalSpine.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(3, dBCervicalSpine.getEndTimestamp());
            if (dBCervicalSpine.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBCervicalSpine.getDataClient());
            }
            if (dBCervicalSpine.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBCervicalSpine.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(6, dBCervicalSpine.getLowHeadSeconds());
            sQLiteStatement.mo4745bindLong(7, dBCervicalSpine.getWearSeconds());
            sQLiteStatement.mo4745bindLong(8, dBCervicalSpine.getGoodSeconds());
            sQLiteStatement.mo4745bindLong(9, dBCervicalSpine.getMildSeconds());
            sQLiteStatement.mo4745bindLong(10, dBCervicalSpine.getHeavySeconds());
            sQLiteStatement.mo4745bindLong(11, dBCervicalSpine.getLowHeadPercent());
            sQLiteStatement.mo4745bindLong(12, dBCervicalSpine.getSyncStatus());
            sQLiteStatement.mo4745bindLong(13, dBCervicalSpine.getModifiedTimestamp());
            if (dBCervicalSpine.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBCervicalSpine.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(15, dBCervicalSpine.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBCervicalSpine` SET `ssoid` = ?,`start_timestamp` = ?,`end_timestamp` = ?,`data_client` = ?,`client_model` = ?,`low_head_seconds` = ?,`wear_seconds` = ?,`good_seconds` = ?,`mild_seconds` = ?,`heavy_seconds` = ?,`low_head_percent` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `start_timestamp` = ?";
        }
    }

    public y23(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer g(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBCervicalSpine where ssoid = ?");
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

    public static /* synthetic */ Long h(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBCervicalSpine where ssoid = ?");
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

    public static /* synthetic */ List m(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBCervicalSpine where ssoid = ? and start_timestamp between ? and ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.LOW_HEAD_SECONDS);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.WEAR_SECONDS);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.GOOD_SECONDS);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.MILD_SECONDS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.HEAVY_SECONDS);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.LOW_HEAD_PERCENT);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                arrayList.add(new DBCervicalSpine(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.getLong(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), sQLiteStatementPrepare.getLong(columnIndexOrThrow13)));
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow3 = i4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List n(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select start_timestamp from DBCervicalSpine where ssoid = ? and start_timestamp between ? and ? and (good_seconds + mild_seconds + heavy_seconds) > 0 group by strftime('%Y-%m-%d', datetime(start_timestamp/1000+0800*36, 'unixepoch'))");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(sQLiteStatementPrepare.isNull(0) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(0)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List q(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, start_timestamp, end_timestamp, data_client, client_model, low_head_seconds, wear_seconds, good_seconds, mild_seconds, heavy_seconds, low_head_percent, sync_status, modified_timestamp from DBCervicalSpine where ssoid = ? and sync_status = 0  and start_timestamp between ? and ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
        int i3 = 1;
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            int i4 = 3;
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            long j3 = i;
            int i5 = 4;
            sQLiteStatementPrepare.mo4745bindLong(4, j3);
            int i6 = 5;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            int i7 = 6;
            sQLiteStatementPrepare.mo4745bindLong(6, i2);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBCervicalSpine(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.getLong(i3), sQLiteStatementPrepare.getLong(2), sQLiteStatementPrepare.isNull(i4) ? null : sQLiteStatementPrepare.getText(i4), sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5), (int) sQLiteStatementPrepare.getLong(i6), (int) sQLiteStatementPrepare.getLong(i7), (int) sQLiteStatementPrepare.getLong(7), (int) sQLiteStatementPrepare.getLong(8), (int) sQLiteStatementPrepare.getLong(9), (int) sQLiteStatementPrepare.getLong(10), (int) sQLiteStatementPrepare.getLong(11), sQLiteStatementPrepare.getLong(12)));
                i3 = 1;
                i4 = 3;
                i5 = 4;
                i6 = 5;
                i7 = 6;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List r(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBCervicalSpine where ssoid = ? and start_timestamp between ? and ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.LOW_HEAD_SECONDS);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.WEAR_SECONDS);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.GOOD_SECONDS);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.MILD_SECONDS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.HEAVY_SECONDS);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBCervicalSpine.LOW_HEAD_PERCENT);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                arrayList.add(new DBCervicalSpine(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.getLong(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), sQLiteStatementPrepare.getLong(columnIndexOrThrow13)));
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
    public static List<Class<?>> t() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.o23
    public List<Long> a(final List<DBCervicalSpine> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.v23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o23
    public int b(final List<DBCervicalSpine> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.t23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.o23
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.u23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y23.h(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.o23
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.w23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y23.g(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.o23
    public List<DBCervicalSpine> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.x23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y23.q(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o23
    public List<DBCervicalSpine> f(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.s23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y23.r(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o23
    public List<DBCervicalSpine> i(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.q23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y23.m(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o23
    public List<DBCervicalSpine> o(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.p23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.u(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o23
    public List<Long> p(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.r23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y23.n(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    public final DBCervicalSpine s(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "start_timestamp");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "end_timestamp");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_client");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_model");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBCervicalSpine.LOW_HEAD_SECONDS);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBCervicalSpine.WEAR_SECONDS);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBCervicalSpine.GOOD_SECONDS);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBCervicalSpine.MILD_SECONDS);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBCervicalSpine.HEAVY_SECONDS);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBCervicalSpine.LOW_HEAD_PERCENT);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        String text = null;
        String text2 = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        long j = columnIndex2 == -1 ? 0L : sQLiteStatement.getLong(columnIndex2);
        long j2 = columnIndex3 == -1 ? 0L : sQLiteStatement.getLong(columnIndex3);
        String text3 = (columnIndex4 == -1 || sQLiteStatement.isNull(columnIndex4)) ? null : sQLiteStatement.getText(columnIndex4);
        if (columnIndex5 != -1 && !sQLiteStatement.isNull(columnIndex5)) {
            text = sQLiteStatement.getText(columnIndex5);
        }
        return new DBCervicalSpine(text2, j, j2, text3, text, columnIndex6 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex6), columnIndex7 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex7), columnIndex8 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex8), columnIndex9 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex9), columnIndex10 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex10), columnIndex11 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex11), columnIndex12 != -1 ? (int) sQLiteStatement.getLong(columnIndex12) : 0, columnIndex13 != -1 ? sQLiteStatement.getLong(columnIndex13) : 0L);
    }

    public final /* synthetic */ List u(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(s(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List v(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer w(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
