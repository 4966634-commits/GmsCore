package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.snore.DBHrvData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class aj9 implements oi9 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHrvData> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHrvData> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHrvData> d = new c();

    public class a extends EntityInsertAdapter<DBHrvData> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHrvData dBHrvData) {
            if (dBHrvData.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHrvData.getClientDataId());
            }
            if (dBHrvData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHrvData.getSsoid());
            }
            if (dBHrvData.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHrvData.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(4, dBHrvData.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBHrvData.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBHrvData.getHrvType());
            sQLiteStatement.mo4745bindLong(7, dBHrvData.getHrvValue());
            if (dBHrvData.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBHrvData.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(9, dBHrvData.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBHrvData.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBHrvData.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBHrvData.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHrvTable` (`client_data_id`,`ssoid`,`device_unique_id`,`start_timestamp`,`end_timestamp`,`hrv_type`,`hrv_value`,`metadata`,`display`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHrvData> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHrvData dBHrvData) {
            if (dBHrvData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHrvData.getSsoid());
            }
            if (dBHrvData.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHrvData.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBHrvData.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBHrvData.getHrvType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHrvTable` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `start_timestamp` = ? AND `hrv_type` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHrvData> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHrvData dBHrvData) {
            if (dBHrvData.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHrvData.getClientDataId());
            }
            if (dBHrvData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHrvData.getSsoid());
            }
            if (dBHrvData.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHrvData.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(4, dBHrvData.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBHrvData.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBHrvData.getHrvType());
            sQLiteStatement.mo4745bindLong(7, dBHrvData.getHrvValue());
            if (dBHrvData.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBHrvData.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(9, dBHrvData.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBHrvData.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBHrvData.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBHrvData.getUpdated());
            if (dBHrvData.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBHrvData.getSsoid());
            }
            if (dBHrvData.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBHrvData.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(15, dBHrvData.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(16, dBHrvData.getHrvType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHrvTable` SET `client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`start_timestamp` = ?,`end_timestamp` = ?,`hrv_type` = ?,`hrv_value` = ?,`metadata` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `start_timestamp` = ? AND `hrv_type` = ?";
        }
    }

    public aj9(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List l(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHrvTable where ssoid = ? and start_timestamp between ? and ? and display = ? group by start_timestamp order by start_timestamp asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHrvData dBHrvData = new DBHrvData();
                dBHrvData.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBHrvData.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHrvData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                dBHrvData.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBHrvData.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHrvData.setHrvType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHrvData.setHrvValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHrvData.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBHrvData.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHrvData.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHrvData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHrvData.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBHrvData);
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

    public static /* synthetic */ Integer m(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBHrvTable where ssoid = ?");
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

    public static /* synthetic */ List o(String str, String str2, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHrvTable where ssoid = ? and device_unique_id = ? and start_timestamp between ? and ? and display = ? order by start_timestamp asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            sQLiteStatementPrepare.mo4745bindLong(5, i);
            sQLiteStatementPrepare.mo4745bindLong(6, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHrvData dBHrvData = new DBHrvData();
                dBHrvData.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBHrvData.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHrvData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i3 = columnIndexOrThrow;
                int i4 = columnIndexOrThrow2;
                dBHrvData.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBHrvData.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHrvData.setHrvType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHrvData.setHrvValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHrvData.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBHrvData.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHrvData.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHrvData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHrvData.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBHrvData);
                columnIndexOrThrow = i3;
                columnIndexOrThrow2 = i4;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List p(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHrvTable where ssoid = ? and start_timestamp between ? and ? and display = ? order by start_timestamp asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            sQLiteStatementPrepare.mo4745bindLong(5, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHrvData dBHrvData = new DBHrvData();
                dBHrvData.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBHrvData.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHrvData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBHrvData.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBHrvData.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHrvData.setHrvType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHrvData.setHrvValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHrvData.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBHrvData.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHrvData.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHrvData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHrvData.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBHrvData);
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

    public static /* synthetic */ List q(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, client_data_id, device_unique_id, start_timestamp, end_timestamp, hrv_type, hrv_value, metadata, display, sync_status, updated, modified_timestamp from DBHrvTable where ssoid = ? and (sync_status = 0 or updated = 1) and start_timestamp between ? and ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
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
                DBHrvData dBHrvData = new DBHrvData();
                String text = null;
                dBHrvData.setSsoid(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                dBHrvData.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBHrvData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBHrvData.setStartTimestamp(sQLiteStatementPrepare.getLong(3));
                dBHrvData.setEndTimestamp(sQLiteStatementPrepare.getLong(4));
                dBHrvData.setHrvType((int) sQLiteStatementPrepare.getLong(5));
                dBHrvData.setHrvValue((int) sQLiteStatementPrepare.getLong(6));
                if (!sQLiteStatementPrepare.isNull(7)) {
                    text = sQLiteStatementPrepare.getText(7);
                }
                dBHrvData.setMetadata(text);
                dBHrvData.setDisplay((int) sQLiteStatementPrepare.getLong(8));
                dBHrvData.setSyncStatus((int) sQLiteStatementPrepare.getLong(9));
                dBHrvData.setUpdated((int) sQLiteStatementPrepare.getLong(10));
                dBHrvData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(11));
                arrayList.add(dBHrvData);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long r(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHrvTable where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ List s(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHrvTable where ssoid = ? and start_timestamp between ? and ? order by start_timestamp desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHrvData dBHrvData = new DBHrvData();
                dBHrvData.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBHrvData.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHrvData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                dBHrvData.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBHrvData.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHrvData.setHrvType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHrvData.setHrvValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHrvData.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBHrvData.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHrvData.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHrvData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHrvData.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBHrvData);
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

    public static /* synthetic */ List t(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHrvTable where ssoid = ? and start_timestamp >= ? and end_timestamp <= ? order by start_timestamp desc");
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
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHrvData dBHrvData = new DBHrvData();
                dBHrvData.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBHrvData.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHrvData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                dBHrvData.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBHrvData.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHrvData.setHrvType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHrvData.setHrvValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHrvData.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBHrvData.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHrvData.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHrvData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHrvData.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBHrvData);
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

    public static /* synthetic */ List u(String str, String str2, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHrvTable where ssoid = ? and device_unique_id = ? and start_timestamp between ? and ? and display = ? group by start_timestamp order by start_timestamp asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            sQLiteStatementPrepare.mo4745bindLong(5, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHrvTable.HRV_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHrvData dBHrvData = new DBHrvData();
                dBHrvData.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBHrvData.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHrvData.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i2 = columnIndexOrThrow;
                int i3 = columnIndexOrThrow2;
                dBHrvData.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBHrvData.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHrvData.setHrvType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHrvData.setHrvValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHrvData.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBHrvData.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHrvData.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHrvData.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHrvData.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList.add(dBHrvData);
                columnIndexOrThrow = i2;
                columnIndexOrThrow2 = i3;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> w() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.oi9
    public List<Long> a(final List<DBHrvData> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.si9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.oi9
    public int b(final List<DBHrvData> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.yi9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.y(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.oi9
    public List<DBHrvData> c(final String str, final String str2, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ui9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aj9.o(str, str2, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.oi9
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.zi9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aj9.m(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.oi9
    public List<DBHrvData> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wi9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aj9.q(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.oi9
    public List<DBHrvData> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ti9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aj9.t(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.oi9
    public List<DBHrvData> g(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ri9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aj9.l(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.oi9
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qi9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aj9.r(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.oi9
    public List<DBHrvData> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xi9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aj9.s(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.oi9
    public List<DBHrvData> j(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vi9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aj9.p(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.oi9
    public List<DBHrvData> k(final String str, final String str2, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.pi9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return aj9.u(str, str2, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List x(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer y(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
