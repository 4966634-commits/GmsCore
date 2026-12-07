package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class woj implements ooj {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSnoreOsaModel> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSnoreOsaModel> c = new b();

    public class a extends EntityInsertAdapter<DBSnoreOsaModel> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSnoreOsaModel dBSnoreOsaModel) {
            if (dBSnoreOsaModel.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreOsaModel.getSsoid());
            }
            if (dBSnoreOsaModel.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSnoreOsaModel.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(3, dBSnoreOsaModel.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBSnoreOsaModel.getRecordStartTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBSnoreOsaModel.getRecordEndTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBSnoreOsaModel.getTotalSignalLen());
            sQLiteStatement.mo4745bindLong(7, dBSnoreOsaModel.getCurFrameSnoreNum());
            sQLiteStatement.mo4745bindLong(8, dBSnoreOsaModel.getLastFrameSnoreNum());
            if (dBSnoreOsaModel.getFeatures() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBSnoreOsaModel.getFeatures());
            }
            sQLiteStatement.mo4745bindLong(10, dBSnoreOsaModel.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBSnoreOsaModel.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBSnoreOsaModel.getDisplay());
            sQLiteStatement.mo4745bindLong(13, dBSnoreOsaModel.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSnoreOsaModel` (`ssoid`,`data_client`,`data_created_timestamp`,`record_start_timestamp`,`record_end_timestamp`,`total_signal_len`,`cur_frame_snore_num`,`last_frame_snore_num`,`features`,`sync_status`,`modified_timestamp`,`display`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSnoreOsaModel> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSnoreOsaModel dBSnoreOsaModel) {
            if (dBSnoreOsaModel.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSnoreOsaModel.getSsoid());
            }
            if (dBSnoreOsaModel.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSnoreOsaModel.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(3, dBSnoreOsaModel.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBSnoreOsaModel.getRecordStartTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBSnoreOsaModel.getRecordEndTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBSnoreOsaModel.getTotalSignalLen());
            sQLiteStatement.mo4745bindLong(7, dBSnoreOsaModel.getCurFrameSnoreNum());
            sQLiteStatement.mo4745bindLong(8, dBSnoreOsaModel.getLastFrameSnoreNum());
            if (dBSnoreOsaModel.getFeatures() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBSnoreOsaModel.getFeatures());
            }
            sQLiteStatement.mo4745bindLong(10, dBSnoreOsaModel.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBSnoreOsaModel.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBSnoreOsaModel.getDisplay());
            sQLiteStatement.mo4745bindLong(13, dBSnoreOsaModel.getUpdated());
            if (dBSnoreOsaModel.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBSnoreOsaModel.getSsoid());
            }
            if (dBSnoreOsaModel.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBSnoreOsaModel.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(16, dBSnoreOsaModel.getDataCreatedTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSnoreOsaModel` SET `ssoid` = ?,`data_client` = ?,`data_created_timestamp` = ?,`record_start_timestamp` = ?,`record_end_timestamp` = ?,`total_signal_len` = ?,`cur_frame_snore_num` = ?,`last_frame_snore_num` = ?,`features` = ?,`sync_status` = ?,`modified_timestamp` = ?,`display` = ?,`updated` = ? WHERE `ssoid` = ? AND `data_client` = ? AND `data_created_timestamp` = ?";
        }
    }

    public woj(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List g(String str, long j, long j2, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreOsaModel where ssoid = ? and data_created_timestamp between ? and ? and display = ? order by  case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            long j3 = i2;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            sQLiteStatementPrepare.mo4745bindLong(7, i3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_signal_len");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaModel.CUR_FRAME_SNORE_NUM);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaModel.LAST_FRAME_SNORE_NUM);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "features");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                arrayList.add(new DBSnoreOsaModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13)));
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

    public static /* synthetic */ List i(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreOsaModel where ssoid = ? and data_created_timestamp between ? and ? and display = ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            long j3 = i2;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_signal_len");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaModel.CUR_FRAME_SNORE_NUM);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaModel.LAST_FRAME_SNORE_NUM);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "features");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                arrayList.add(new DBSnoreOsaModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13)));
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

    public static /* synthetic */ Long j(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSnoreOsaModel where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ List m(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSnoreOsaModel where ssoid = ? and data_created_timestamp >= ? and ? order by data_created_timestamp desc");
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
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_signal_len");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaModel.CUR_FRAME_SNORE_NUM);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaModel.LAST_FRAME_SNORE_NUM);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "features");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                arrayList.add(new DBSnoreOsaModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow), sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2), sQLiteStatementPrepare.getLong(columnIndexOrThrow3), sQLiteStatementPrepare.getLong(columnIndexOrThrow4), sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10), sQLiteStatementPrepare.getLong(columnIndexOrThrow11), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13)));
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List n(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, data_client, data_created_timestamp, record_start_timestamp, record_end_timestamp, total_signal_len, cur_frame_snore_num, last_frame_snore_num, features, sync_status, modified_timestamp, display, updated from DBSnoreOsaModel where ssoid = ? and (sync_status = 0 or updated = 1) and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
                arrayList.add(new DBSnoreOsaModel(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3), sQLiteStatementPrepare.getLong(2), sQLiteStatementPrepare.getLong(i4), sQLiteStatementPrepare.getLong(i5), (int) sQLiteStatementPrepare.getLong(i6), (int) sQLiteStatementPrepare.getLong(6), (int) sQLiteStatementPrepare.getLong(7), sQLiteStatementPrepare.isNull(8) ? null : sQLiteStatementPrepare.getText(8), (int) sQLiteStatementPrepare.getLong(9), sQLiteStatementPrepare.getLong(10), (int) sQLiteStatementPrepare.getLong(11), (int) sQLiteStatementPrepare.getLong(12)));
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

    @NonNull
    public static List<Class<?>> o() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.ooj
    public List<Long> a(final List<DBSnoreOsaModel> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.roj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ooj
    public int b(final List<DBSnoreOsaModel> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.uoj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ooj
    public List<DBSnoreOsaModel> c(final String str, final long j, final long j2, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.poj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return woj.g(str, j, j2, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ooj
    public List<DBSnoreOsaModel> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.toj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return woj.n(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ooj
    public List<DBSnoreOsaModel> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.soj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return woj.m(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ooj
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.voj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return woj.j(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.ooj
    public List<DBSnoreOsaModel> l(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qoj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return woj.i(str, j, j2, i, i2, (SQLiteConnection) obj);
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
