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
import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilWarn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class xq0 implements pq0 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBAtrialFibrilWarn> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBAtrialFibrilWarn> c = new b();

    public class a extends EntityInsertAdapter<DBAtrialFibrilWarn> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBAtrialFibrilWarn dBAtrialFibrilWarn) {
            if (dBAtrialFibrilWarn.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBAtrialFibrilWarn.getClientDataId());
            }
            if (dBAtrialFibrilWarn.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBAtrialFibrilWarn.getSsoid());
            }
            if (dBAtrialFibrilWarn.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBAtrialFibrilWarn.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(4, dBAtrialFibrilWarn.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBAtrialFibrilWarn.getAtrialFibrilStatus());
            sQLiteStatement.mo4745bindLong(6, dBAtrialFibrilWarn.getReliability());
            sQLiteStatement.mo4745bindLong(7, dBAtrialFibrilWarn.getWarnFlag());
            if (dBAtrialFibrilWarn.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBAtrialFibrilWarn.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(9, dBAtrialFibrilWarn.getSyncStatus());
            sQLiteStatement.mo4745bindLong(10, dBAtrialFibrilWarn.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBAtrialFibrilWarn.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBAtrialFibrilWarn` (`client_data_id`,`ssoid`,`device_unique_id`,`data_created_timestamp`,`atrial_fibril_status`,`reliability`,`warn_flag`,`metadata`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBAtrialFibrilWarn> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBAtrialFibrilWarn dBAtrialFibrilWarn) {
            if (dBAtrialFibrilWarn.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBAtrialFibrilWarn.getClientDataId());
            }
            if (dBAtrialFibrilWarn.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBAtrialFibrilWarn.getSsoid());
            }
            if (dBAtrialFibrilWarn.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBAtrialFibrilWarn.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(4, dBAtrialFibrilWarn.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBAtrialFibrilWarn.getAtrialFibrilStatus());
            sQLiteStatement.mo4745bindLong(6, dBAtrialFibrilWarn.getReliability());
            sQLiteStatement.mo4745bindLong(7, dBAtrialFibrilWarn.getWarnFlag());
            if (dBAtrialFibrilWarn.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBAtrialFibrilWarn.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(9, dBAtrialFibrilWarn.getSyncStatus());
            sQLiteStatement.mo4745bindLong(10, dBAtrialFibrilWarn.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBAtrialFibrilWarn.getUpdated());
            if (dBAtrialFibrilWarn.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBAtrialFibrilWarn.getSsoid());
            }
            if (dBAtrialFibrilWarn.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBAtrialFibrilWarn.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(14, dBAtrialFibrilWarn.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(15, dBAtrialFibrilWarn.getAtrialFibrilStatus());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBAtrialFibrilWarn` SET `client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`data_created_timestamp` = ?,`atrial_fibril_status` = ?,`reliability` = ?,`warn_flag` = ?,`metadata` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ? AND `atrial_fibril_status` = ?";
        }
    }

    public xq0(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Long h(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBAtrialFibrilWarn where ssoid = ?");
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

    public static /* synthetic */ List i(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBAtrialFibrilWarn where ssoid = ? and data_created_timestamp >= ? and data_created_timestamp <= ? order by data_created_timestamp desc");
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
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBAtrialFibrilWarn dBAtrialFibrilWarn = new DBAtrialFibrilWarn();
                String text = null;
                dBAtrialFibrilWarn.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBAtrialFibrilWarn.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBAtrialFibrilWarn.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                dBAtrialFibrilWarn.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBAtrialFibrilWarn.setAtrialFibrilStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBAtrialFibrilWarn.setReliability((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBAtrialFibrilWarn.setWarnFlag((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow8)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                }
                dBAtrialFibrilWarn.setMetadata(text);
                dBAtrialFibrilWarn.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBAtrialFibrilWarn.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBAtrialFibrilWarn.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBAtrialFibrilWarn);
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

    public static /* synthetic */ List l(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBAtrialFibrilWarn where ssoid = ? and data_created_timestamp between ? and ? and warn_flag = ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc");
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
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBAtrialFibrilWarn dBAtrialFibrilWarn = new DBAtrialFibrilWarn();
                String text = null;
                dBAtrialFibrilWarn.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBAtrialFibrilWarn.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBAtrialFibrilWarn.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBAtrialFibrilWarn.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBAtrialFibrilWarn.setAtrialFibrilStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBAtrialFibrilWarn.setReliability((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBAtrialFibrilWarn.setWarnFlag((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow8)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                }
                dBAtrialFibrilWarn.setMetadata(text);
                dBAtrialFibrilWarn.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBAtrialFibrilWarn.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBAtrialFibrilWarn.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBAtrialFibrilWarn);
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

    public static /* synthetic */ List m(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, client_data_id, device_unique_id, atrial_fibril_status, reliability, warn_flag, data_created_timestamp, modified_timestamp, sync_status, updated from DBAtrialFibrilWarn where ssoid = ? and (sync_status = 0 or updated = 1) and warn_flag between 0 and 2 and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
                DBAtrialFibrilWarn dBAtrialFibrilWarn = new DBAtrialFibrilWarn();
                String text = null;
                dBAtrialFibrilWarn.setSsoid(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                dBAtrialFibrilWarn.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                if (!sQLiteStatementPrepare.isNull(2)) {
                    text = sQLiteStatementPrepare.getText(2);
                }
                dBAtrialFibrilWarn.setDeviceUniqueId(text);
                dBAtrialFibrilWarn.setAtrialFibrilStatus((int) sQLiteStatementPrepare.getLong(3));
                dBAtrialFibrilWarn.setReliability((int) sQLiteStatementPrepare.getLong(4));
                dBAtrialFibrilWarn.setWarnFlag((int) sQLiteStatementPrepare.getLong(5));
                dBAtrialFibrilWarn.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(6));
                dBAtrialFibrilWarn.setModifiedTimestamp(sQLiteStatementPrepare.getLong(7));
                dBAtrialFibrilWarn.setSyncStatus((int) sQLiteStatementPrepare.getLong(8));
                dBAtrialFibrilWarn.setUpdated((int) sQLiteStatementPrepare.getLong(9));
                arrayList.add(dBAtrialFibrilWarn);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List n(String str, long j, long j2, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBAtrialFibrilWarn where ssoid = ? and data_created_timestamp between ? and ? and warn_flag = ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBAtrialFibrilWarn dBAtrialFibrilWarn = new DBAtrialFibrilWarn();
                String text = null;
                dBAtrialFibrilWarn.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBAtrialFibrilWarn.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBAtrialFibrilWarn.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBAtrialFibrilWarn.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBAtrialFibrilWarn.setAtrialFibrilStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBAtrialFibrilWarn.setReliability((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBAtrialFibrilWarn.setWarnFlag((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow8)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                }
                dBAtrialFibrilWarn.setMetadata(text);
                dBAtrialFibrilWarn.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBAtrialFibrilWarn.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBAtrialFibrilWarn.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBAtrialFibrilWarn);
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

    @NonNull
    public static List<Class<?>> o() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.pq0
    public List<Long> a(final List<DBAtrialFibrilWarn> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pq0
    public int b(final List<DBAtrialFibrilWarn> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.qq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.pq0
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xq0.h(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.pq0
    public List<DBAtrialFibrilWarn> d(final int i, final String str, final long j, final long j2, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.uq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xq0.n(str, j, j2, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pq0
    public List<DBAtrialFibrilWarn> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xq0.m(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pq0
    public List<DBAtrialFibrilWarn> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.sq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xq0.i(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pq0
    public List<DBAtrialFibrilWarn> g(final int i, final String str, final long j, final long j2, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tq0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xq0.l(str, j, j2, i, i2, (SQLiteConnection) obj);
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
