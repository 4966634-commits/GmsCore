package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBSleepRRInterval;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class t8j implements l8j {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSleepRRInterval> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSleepRRInterval> c = new b();

    public class a extends EntityInsertAdapter<DBSleepRRInterval> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSleepRRInterval dBSleepRRInterval) {
            if (dBSleepRRInterval.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepRRInterval.getSsoid());
            }
            if (dBSleepRRInterval.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepRRInterval.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(3, dBSleepRRInterval.getDataCreatedTimestamp());
            if (dBSleepRRInterval.getDataList() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSleepRRInterval.getDataList());
            }
            sQLiteStatement.mo4745bindLong(5, dBSleepRRInterval.getSyncStatus());
            sQLiteStatement.mo4745bindLong(6, dBSleepRRInterval.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSleepRRInterval` (`ssoid`,`data_client`,`data_created_timestamp`,`data_list`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSleepRRInterval> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSleepRRInterval dBSleepRRInterval) {
            if (dBSleepRRInterval.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepRRInterval.getSsoid());
            }
            if (dBSleepRRInterval.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepRRInterval.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(3, dBSleepRRInterval.getDataCreatedTimestamp());
            if (dBSleepRRInterval.getDataList() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSleepRRInterval.getDataList());
            }
            sQLiteStatement.mo4745bindLong(5, dBSleepRRInterval.getSyncStatus());
            sQLiteStatement.mo4745bindLong(6, dBSleepRRInterval.getModifiedTimestamp());
            if (dBSleepRRInterval.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBSleepRRInterval.getSsoid());
            }
            if (dBSleepRRInterval.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBSleepRRInterval.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(9, dBSleepRRInterval.getDataCreatedTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSleepRRInterval` SET `ssoid` = ?,`data_client` = ?,`data_created_timestamp` = ?,`data_list` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `data_client` = ? AND `data_created_timestamp` = ?";
        }
    }

    public t8j(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Long d(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSleepRRInterval where ssoid = ? and modified_timestamp between ? and ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List g(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepRRInterval where ssoid = ? and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSleepRRInterval.DATA_LIST);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBSleepRRInterval(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List l(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepRRInterval where ssoid = ? and data_created_timestamp between ? and ? order by  case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSleepRRInterval.DATA_LIST);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBSleepRRInterval(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List m(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepRRInterval where ssoid = ? and data_created_timestamp >= ? and ? order by data_created_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSleepRRInterval.DATA_LIST);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBSleepRRInterval(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List n(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, data_client, data_created_timestamp, data_list, sync_status, modified_timestamp from DBSleepRRInterval where ssoid = ? and sync_status = 0 and data_created_timestamp between ? and ? order by case when  ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBSleepRRInterval(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1), sQLiteStatementPrepare.getLong(2), sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3), (int) sQLiteStatementPrepare.getLong(4), sQLiteStatementPrepare.getLong(5)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> o() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.l8j
    public List<Long> a(final List<DBSleepRRInterval> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.o8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.l8j
    public int b(final List<DBSleepRRInterval> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.s8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.l8j
    public List<DBSleepRRInterval> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.p8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return t8j.n(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.l8j
    public List<DBSleepRRInterval> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.q8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return t8j.m(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.l8j
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.r8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return t8j.d(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.l8j
    public List<DBSleepRRInterval> j(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.m8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return t8j.g(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.l8j
    public List<DBSleepRRInterval> k(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.n8j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return t8j.l(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List p(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer q(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }
}
