package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBOvulation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class l0e implements a0e {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBOvulation> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBOvulation> c = new b();

    public class a extends EntityInsertAdapter<DBOvulation> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBOvulation dBOvulation) {
            if (dBOvulation.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBOvulation.getSsoid());
            }
            if (dBOvulation.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBOvulation.getDataClient());
            }
            if (dBOvulation.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBOvulation.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(4, dBOvulation.getOvulaDate());
            sQLiteStatement.mo4745bindLong(5, dBOvulation.getOvulationPreType());
            sQLiteStatement.mo4745bindLong(6, dBOvulation.getOvulaDateAlgorTime());
            sQLiteStatement.mo4745bindLong(7, dBOvulation.getOvulaBeginDate());
            sQLiteStatement.mo4745bindLong(8, dBOvulation.getOvulaEndDate());
            sQLiteStatement.mo4745bindLong(9, dBOvulation.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBOvulation.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBOvulation.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBOvulation` (`ssoid`,`data_client`,`client_model`,`ovula_date`,`ovulation_pre_type`,`ovula_date_algor_time`,`ovula_begin_date`,`ovula_end_date`,`display`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBOvulation> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBOvulation dBOvulation) {
            if (dBOvulation.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBOvulation.getSsoid());
            }
            if (dBOvulation.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBOvulation.getDataClient());
            }
            if (dBOvulation.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBOvulation.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(4, dBOvulation.getOvulaDate());
            sQLiteStatement.mo4745bindLong(5, dBOvulation.getOvulationPreType());
            sQLiteStatement.mo4745bindLong(6, dBOvulation.getOvulaDateAlgorTime());
            sQLiteStatement.mo4745bindLong(7, dBOvulation.getOvulaBeginDate());
            sQLiteStatement.mo4745bindLong(8, dBOvulation.getOvulaEndDate());
            sQLiteStatement.mo4745bindLong(9, dBOvulation.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBOvulation.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBOvulation.getModifiedTimestamp());
            if (dBOvulation.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBOvulation.getSsoid());
            }
            if (dBOvulation.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBOvulation.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(14, dBOvulation.getOvulationPreType());
            sQLiteStatement.mo4745bindLong(15, dBOvulation.getOvulaDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBOvulation` SET `ssoid` = ?,`data_client` = ?,`client_model` = ?,`ovula_date` = ?,`ovulation_pre_type` = ?,`ovula_date_algor_time` = ?,`ovula_begin_date` = ?,`ovula_end_date` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `data_client` = ? AND `ovulation_pre_type` = ? AND `ovula_date` = ?";
        }
    }

    public l0e(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List h(String str, int i, int i2, int i3, int i4, int i5, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOvulation where ssoid = ? and ovula_date between ? and ? and display != ? order by case when ? = 1 then ovula_date end desc, case when ? = 0 then ovula_date end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            sQLiteStatementPrepare.mo4745bindLong(4, i3);
            long j = i4;
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            sQLiteStatementPrepare.mo4745bindLong(6, j);
            sQLiteStatementPrepare.mo4745bindLong(7, i5);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_DATE);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULATION_PRE_TYPE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_DATE_ALGOR_TIME);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_BEGIN_DATE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_END_DATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                arrayList.add(new DBOvulation(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), sQLiteStatementPrepare.getLong(columnIndexOrThrow11)));
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow3 = i7;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer i(String str, long j, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM DBOvulation WHERE ssoid = ? AND ovula_date_algor_time <= ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.step();
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List n(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, data_client, client_model, ovula_date, ovulation_pre_type, ovula_date_algor_time, ovula_begin_date, ovula_end_date, display, sync_status, modified_timestamp from DBOvulation where ssoid = ? and sync_status = 0 and ovula_date between ? and ? order by case when ? = 1 then ovula_date end desc, case when ? = 0 then ovula_date end asc limit ?");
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
                arrayList.add(new DBOvulation(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1), sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2), (int) sQLiteStatementPrepare.getLong(i5), (int) sQLiteStatementPrepare.getLong(i6), sQLiteStatementPrepare.getLong(i7), (int) sQLiteStatementPrepare.getLong(i8), (int) sQLiteStatementPrepare.getLong(7), (int) sQLiteStatementPrepare.getLong(8), (int) sQLiteStatementPrepare.getLong(9), sQLiteStatementPrepare.getLong(10)));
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

    public static /* synthetic */ Long o(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBOvulation where ssoid = ?");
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

    public static /* synthetic */ Integer p(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM DBOvulation WHERE ssoid = ?");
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

    public static /* synthetic */ List r(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_DATE);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULATION_PRE_TYPE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_DATE_ALGOR_TIME);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_BEGIN_DATE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_END_DATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                arrayList.add(new DBOvulation(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), sQLiteStatementPrepare.getLong(columnIndexOrThrow11)));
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

    public static /* synthetic */ List s(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOvulation where ssoid = ? and ovula_date between ? and ? and display != ? order by case when ? = 1 then ovula_date end desc, case when ? = 0 then ovula_date end asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            sQLiteStatementPrepare.mo4745bindLong(4, i3);
            long j = i4;
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            sQLiteStatementPrepare.mo4745bindLong(6, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_DATE);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULATION_PRE_TYPE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_DATE_ALGOR_TIME);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_BEGIN_DATE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBOvulation.OVULA_END_DATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                arrayList.add(new DBOvulation(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), sQLiteStatementPrepare.getLong(columnIndexOrThrow11)));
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

    @NonNull
    public static List<Class<?>> u() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.a0e
    public List<Long> a(final List<DBOvulation> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.g0e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a0e
    public int b(final List<DBOvulation> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.b0e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.a0e
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.e0e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l0e.o(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.a0e
    public long d(final DBOvulation dBOvulation) {
        dBOvulation.getClass();
        return ((Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.f0e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(dBOvulation, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.a0e
    public List<DBOvulation> e(final String str, final int i, final int i2, final int i3, final int i4, final int i5) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.c0e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l0e.h(str, i, i2, i3, i4, i5, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a0e
    public List<DBOvulation> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.k0e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l0e.n(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a0e
    public List<DBOvulation> g(final String str, final int i, final int i2, final int i3, final int i4) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.d0e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l0e.s(str, i, i2, i3, i4, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.a0e
    public int j(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.i0e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l0e.p(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.a0e
    public int k(final String str, final long j) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.h0e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l0e.i(str, j, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.a0e
    public List<DBOvulation> l(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOvulation where ssoid = ");
        sb.append("?");
        sb.append(" and ovula_date in (");
        StringUtil.appendPlaceholders(sb, list.size());
        sb.append(") and sync_status = 0");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.j0e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l0e.r(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Long v(DBOvulation dBOvulation, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBOvulation));
    }

    public final /* synthetic */ List w(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer x(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }
}
