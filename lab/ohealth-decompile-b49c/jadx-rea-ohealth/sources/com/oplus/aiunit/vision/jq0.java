package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilDetail;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class jq0 implements bq0 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBAtrialFibrilDetail> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBAtrialFibrilDetail> c = new b();

    public class a extends EntityInsertAdapter<DBAtrialFibrilDetail> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBAtrialFibrilDetail dBAtrialFibrilDetail) {
            if (dBAtrialFibrilDetail.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBAtrialFibrilDetail.getClientDataId());
            }
            if (dBAtrialFibrilDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBAtrialFibrilDetail.getSsoid());
            }
            if (dBAtrialFibrilDetail.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBAtrialFibrilDetail.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(4, dBAtrialFibrilDetail.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBAtrialFibrilDetail.getAtrialFibrilStatus());
            sQLiteStatement.mo4745bindLong(6, dBAtrialFibrilDetail.getReliability());
            sQLiteStatement.mo4745bindLong(7, dBAtrialFibrilDetail.getWarnFlag());
            if (dBAtrialFibrilDetail.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBAtrialFibrilDetail.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(9, dBAtrialFibrilDetail.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBAtrialFibrilDetail.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBAtrialFibrilDetail.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBAtrialFibrilDetail.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBAtrialFibrilDetail` (`client_data_id`,`ssoid`,`device_unique_id`,`data_created_timestamp`,`atrial_fibril_status`,`reliability`,`warn_flag`,`metadata`,`display`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBAtrialFibrilDetail> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBAtrialFibrilDetail dBAtrialFibrilDetail) {
            if (dBAtrialFibrilDetail.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBAtrialFibrilDetail.getClientDataId());
            }
            if (dBAtrialFibrilDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBAtrialFibrilDetail.getSsoid());
            }
            if (dBAtrialFibrilDetail.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBAtrialFibrilDetail.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(4, dBAtrialFibrilDetail.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBAtrialFibrilDetail.getAtrialFibrilStatus());
            sQLiteStatement.mo4745bindLong(6, dBAtrialFibrilDetail.getReliability());
            sQLiteStatement.mo4745bindLong(7, dBAtrialFibrilDetail.getWarnFlag());
            if (dBAtrialFibrilDetail.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBAtrialFibrilDetail.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(9, dBAtrialFibrilDetail.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBAtrialFibrilDetail.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBAtrialFibrilDetail.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBAtrialFibrilDetail.getUpdated());
            if (dBAtrialFibrilDetail.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBAtrialFibrilDetail.getSsoid());
            }
            if (dBAtrialFibrilDetail.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBAtrialFibrilDetail.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(15, dBAtrialFibrilDetail.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(16, dBAtrialFibrilDetail.getWarnFlag());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBAtrialFibrilDetail` SET `client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`data_created_timestamp` = ?,`atrial_fibril_status` = ?,`reliability` = ?,`warn_flag` = ?,`metadata` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ? AND `warn_flag` = ?";
        }
    }

    public jq0(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List c(String str, long j, long j2, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBAtrialFibrilDetail where ssoid = ? and data_created_timestamp between ? and ? and display = ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.AtrialFibril.ATRIAL_FIBRIL_STATUS);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reliability");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.AtrialFibril.WARN_FLAG);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBAtrialFibrilDetail dBAtrialFibrilDetail = new DBAtrialFibrilDetail();
                dBAtrialFibrilDetail.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBAtrialFibrilDetail.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBAtrialFibrilDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBAtrialFibrilDetail.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBAtrialFibrilDetail.setAtrialFibrilStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBAtrialFibrilDetail.setReliability((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBAtrialFibrilDetail.setWarnFlag((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBAtrialFibrilDetail.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBAtrialFibrilDetail.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBAtrialFibrilDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBAtrialFibrilDetail.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBAtrialFibrilDetail.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBAtrialFibrilDetail);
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

    public static /* synthetic */ List d(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBAtrialFibrilDetail where ssoid = ? and data_created_timestamp >= ? and data_created_timestamp <= ? order by data_created_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.AtrialFibril.ATRIAL_FIBRIL_STATUS);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reliability");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.AtrialFibril.WARN_FLAG);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBAtrialFibrilDetail dBAtrialFibrilDetail = new DBAtrialFibrilDetail();
                dBAtrialFibrilDetail.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBAtrialFibrilDetail.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBAtrialFibrilDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                dBAtrialFibrilDetail.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBAtrialFibrilDetail.setAtrialFibrilStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBAtrialFibrilDetail.setReliability((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBAtrialFibrilDetail.setWarnFlag((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBAtrialFibrilDetail.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBAtrialFibrilDetail.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBAtrialFibrilDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBAtrialFibrilDetail.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBAtrialFibrilDetail.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBAtrialFibrilDetail);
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

    public static /* synthetic */ Long g(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBAtrialFibrilDetail where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ List i(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBAtrialFibrilDetail where ssoid = ? and data_created_timestamp between ? and ? and display = ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.AtrialFibril.ATRIAL_FIBRIL_STATUS);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reliability");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.AtrialFibril.WARN_FLAG);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBAtrialFibrilDetail dBAtrialFibrilDetail = new DBAtrialFibrilDetail();
                dBAtrialFibrilDetail.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBAtrialFibrilDetail.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBAtrialFibrilDetail.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBAtrialFibrilDetail.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBAtrialFibrilDetail.setAtrialFibrilStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBAtrialFibrilDetail.setReliability((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBAtrialFibrilDetail.setWarnFlag((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBAtrialFibrilDetail.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBAtrialFibrilDetail.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBAtrialFibrilDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBAtrialFibrilDetail.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBAtrialFibrilDetail.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBAtrialFibrilDetail);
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

    public static /* synthetic */ List k(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, client_data_id, device_unique_id, atrial_fibril_status, reliability, warn_flag, data_created_timestamp, display, modified_timestamp, sync_status, updated from DBAtrialFibrilDetail where ssoid = ? and (sync_status = 0 or updated = 1) and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
                DBAtrialFibrilDetail dBAtrialFibrilDetail = new DBAtrialFibrilDetail();
                String text = null;
                dBAtrialFibrilDetail.setSsoid(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                dBAtrialFibrilDetail.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                if (!sQLiteStatementPrepare.isNull(2)) {
                    text = sQLiteStatementPrepare.getText(2);
                }
                dBAtrialFibrilDetail.setDeviceUniqueId(text);
                dBAtrialFibrilDetail.setAtrialFibrilStatus((int) sQLiteStatementPrepare.getLong(3));
                dBAtrialFibrilDetail.setReliability((int) sQLiteStatementPrepare.getLong(4));
                dBAtrialFibrilDetail.setWarnFlag((int) sQLiteStatementPrepare.getLong(5));
                dBAtrialFibrilDetail.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(6));
                dBAtrialFibrilDetail.setDisplay((int) sQLiteStatementPrepare.getLong(7));
                dBAtrialFibrilDetail.setModifiedTimestamp(sQLiteStatementPrepare.getLong(8));
                dBAtrialFibrilDetail.setSyncStatus((int) sQLiteStatementPrepare.getLong(9));
                dBAtrialFibrilDetail.setUpdated((int) sQLiteStatementPrepare.getLong(10));
                arrayList.add(dBAtrialFibrilDetail);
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

    @Override // com.oplus.aiunit.vision.bq0
    public List<Long> a(final List<DBAtrialFibrilDetail> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.dq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.bq0
    public int b(final List<DBAtrialFibrilDetail> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.eq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.bq0
    public List<DBAtrialFibrilDetail> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jq0.k(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.bq0
    public List<DBAtrialFibrilDetail> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.cq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jq0.d(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.bq0
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.iq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jq0.g(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.bq0
    public List<DBAtrialFibrilDetail> l(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jq0.i(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.bq0
    public List<DBAtrialFibrilDetail> m(final String str, final long j, final long j2, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jq0.c(str, j, j2, i, i2, i3, (SQLiteConnection) obj);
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
