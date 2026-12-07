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
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineDetail;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class gvl implements wul {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSunshineDetail> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSunshineDetail> c = new b();

    public class a extends EntityInsertAdapter<DBSunshineDetail> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSunshineDetail dBSunshineDetail) {
            if (dBSunshineDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSunshineDetail.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSunshineDetail.getDataCreatedTimestamp());
            if (dBSunshineDetail.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSunshineDetail.getDataClient());
            }
            if (dBSunshineDetail.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSunshineDetail.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(5, dBSunshineDetail.getSunBathing());
            sQLiteStatement.mo4745bindLong(6, dBSunshineDetail.getLightIntensity());
            sQLiteStatement.mo4745bindLong(7, dBSunshineDetail.getVitaminDIngestion());
            sQLiteStatement.mo4745bindLong(8, dBSunshineDetail.getDisplay());
            sQLiteStatement.mo4745bindLong(9, dBSunshineDetail.getSyncStatus());
            sQLiteStatement.mo4745bindLong(10, dBSunshineDetail.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSunshineDetail` (`ssoid`,`data_created_timestamp`,`data_client`,`client_model`,`sun_bathing`,`light_intensity`,`vitamin_d_ingestion`,`display`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSunshineDetail> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSunshineDetail dBSunshineDetail) {
            if (dBSunshineDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSunshineDetail.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSunshineDetail.getDataCreatedTimestamp());
            if (dBSunshineDetail.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSunshineDetail.getDataClient());
            }
            if (dBSunshineDetail.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSunshineDetail.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(5, dBSunshineDetail.getSunBathing());
            sQLiteStatement.mo4745bindLong(6, dBSunshineDetail.getLightIntensity());
            sQLiteStatement.mo4745bindLong(7, dBSunshineDetail.getVitaminDIngestion());
            sQLiteStatement.mo4745bindLong(8, dBSunshineDetail.getDisplay());
            sQLiteStatement.mo4745bindLong(9, dBSunshineDetail.getSyncStatus());
            sQLiteStatement.mo4745bindLong(10, dBSunshineDetail.getModifiedTimestamp());
            if (dBSunshineDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBSunshineDetail.getSsoid());
            }
            if (dBSunshineDetail.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBSunshineDetail.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(13, dBSunshineDetail.getDataCreatedTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSunshineDetail` SET `ssoid` = ?,`data_created_timestamp` = ?,`data_client` = ?,`client_model` = ?,`sun_bathing` = ?,`light_intensity` = ?,`vitamin_d_ingestion` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `data_client` = ? AND `data_created_timestamp` = ?";
        }
    }

    public gvl(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer h(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSunshineDetail where ssoid = ?");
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
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSunshineDetail where ssoid = ? and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineDetail.SUN_BATHING);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineDetail.LIGHT_INTENSITY);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vitamin_d_ingestion");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                arrayList.add(new DBSunshineDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.getLong(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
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

    public static /* synthetic */ Long l(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSunshineDetail where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ Long m(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSunshineDetail where ssoid = ?");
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

    public static /* synthetic */ List p(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, data_client, client_model, data_created_timestamp, sun_bathing, light_intensity, vitamin_d_ingestion, display, sync_status, modified_timestamp from DBSunshineDetail where ssoid = ? and sync_status = 0 and vitamin_d_ingestion = 0 and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
            sQLiteStatementPrepare.mo4745bindLong(6, i2);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(new DBSunshineDetail(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.getLong(i4), sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3), sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2), (int) sQLiteStatementPrepare.getLong(i5), (int) sQLiteStatementPrepare.getLong(i6), (int) sQLiteStatementPrepare.getLong(6), (int) sQLiteStatementPrepare.getLong(7), (int) sQLiteStatementPrepare.getLong(8), sQLiteStatementPrepare.getLong(9)));
                i3 = 1;
                i4 = 3;
                i5 = 4;
                i6 = 5;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List q(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSunshineDetail where ssoid = ? and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineDetail.SUN_BATHING);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSunshineDetail.LIGHT_INTENSITY);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vitamin_d_ingestion");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                arrayList.add(new DBSunshineDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.getLong(columnIndexOrThrow2), sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3), sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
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

    @NonNull
    public static List<Class<?>> t() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.wul
    public List<Long> a(final List<DBSunshineDetail> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.avl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.u(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wul
    public int b(final List<DBSunshineDetail> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.fvl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.wul
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bvl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gvl.m(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.wul
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.cvl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gvl.h(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.wul
    public List<DBSunshineDetail> e(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.yul
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wul
    public List<DBSunshineDetail> f(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zul
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gvl.k(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wul
    public List<DBSunshineDetail> g(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.dvl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gvl.p(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wul
    public List<DBSunshineDetail> i(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xul
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gvl.q(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.wul
    public long j(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.evl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gvl.l(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    public final DBSunshineDetail s(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_created_timestamp");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_client");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_model");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSunshineDetail.SUN_BATHING);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSunshineDetail.LIGHT_INTENSITY);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "vitamin_d_ingestion");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        String text = null;
        String text2 = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        long j = columnIndex2 == -1 ? 0L : sQLiteStatement.getLong(columnIndex2);
        String text3 = (columnIndex3 == -1 || sQLiteStatement.isNull(columnIndex3)) ? null : sQLiteStatement.getText(columnIndex3);
        if (columnIndex4 != -1 && !sQLiteStatement.isNull(columnIndex4)) {
            text = sQLiteStatement.getText(columnIndex4);
        }
        return new DBSunshineDetail(text2, j, text3, text, columnIndex5 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex5), columnIndex6 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex6), columnIndex7 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex7), columnIndex8 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex8), columnIndex9 != -1 ? (int) sQLiteStatement.getLong(columnIndex9) : 0, columnIndex10 != -1 ? sQLiteStatement.getLong(columnIndex10) : 0L);
    }

    public final /* synthetic */ List u(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List v(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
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

    public final /* synthetic */ Integer w(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }
}
