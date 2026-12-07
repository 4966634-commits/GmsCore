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
import com.heytap.databaseengineservice.db.table.DBHeartRateWarning;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class za9 implements ma9 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHeartRateWarning> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHeartRateWarning> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHeartRateWarning> d = new c();

    public class a extends EntityInsertAdapter<DBHeartRateWarning> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHeartRateWarning dBHeartRateWarning) {
            sQLiteStatement.mo4745bindLong(1, dBHeartRateWarning.getHeartRateWarningId());
            if (dBHeartRateWarning.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHeartRateWarning.getClientDataId());
            }
            if (dBHeartRateWarning.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHeartRateWarning.getSsoid());
            }
            if (dBHeartRateWarning.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHeartRateWarning.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBHeartRateWarning.getWarningType());
            sQLiteStatement.mo4745bindLong(6, dBHeartRateWarning.getWarningHeartRateType());
            sQLiteStatement.mo4745bindLong(7, dBHeartRateWarning.getMinHeartRate());
            sQLiteStatement.mo4745bindLong(8, dBHeartRateWarning.getMaxHeartRate());
            sQLiteStatement.mo4745bindLong(9, dBHeartRateWarning.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(10, dBHeartRateWarning.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBHeartRateWarning.getMinHeartRateThreshold());
            sQLiteStatement.mo4745bindLong(12, dBHeartRateWarning.getMaxHeartRateThreshold());
            sQLiteStatement.mo4745bindLong(13, dBHeartRateWarning.getSyncStatus());
            sQLiteStatement.mo4745bindLong(14, dBHeartRateWarning.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(15, dBHeartRateWarning.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHeartRateWarning` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`warning_type`,`warning_heart_rate_type`,`min_heart_rate`,`max_heart_rate`,`start_timestamp`,`end_timestamp`,`min_heart_rate_threshold`,`max_heart_rate_threshold`,`sync_status`,`modified_timestamp`,`updated`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHeartRateWarning> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHeartRateWarning dBHeartRateWarning) {
            sQLiteStatement.mo4745bindLong(1, dBHeartRateWarning.getHeartRateWarningId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHeartRateWarning` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHeartRateWarning> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHeartRateWarning dBHeartRateWarning) {
            sQLiteStatement.mo4745bindLong(1, dBHeartRateWarning.getHeartRateWarningId());
            if (dBHeartRateWarning.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHeartRateWarning.getClientDataId());
            }
            if (dBHeartRateWarning.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHeartRateWarning.getSsoid());
            }
            if (dBHeartRateWarning.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHeartRateWarning.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBHeartRateWarning.getWarningType());
            sQLiteStatement.mo4745bindLong(6, dBHeartRateWarning.getWarningHeartRateType());
            sQLiteStatement.mo4745bindLong(7, dBHeartRateWarning.getMinHeartRate());
            sQLiteStatement.mo4745bindLong(8, dBHeartRateWarning.getMaxHeartRate());
            sQLiteStatement.mo4745bindLong(9, dBHeartRateWarning.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(10, dBHeartRateWarning.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBHeartRateWarning.getMinHeartRateThreshold());
            sQLiteStatement.mo4745bindLong(12, dBHeartRateWarning.getMaxHeartRateThreshold());
            sQLiteStatement.mo4745bindLong(13, dBHeartRateWarning.getSyncStatus());
            sQLiteStatement.mo4745bindLong(14, dBHeartRateWarning.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(15, dBHeartRateWarning.getUpdated());
            sQLiteStatement.mo4745bindLong(16, dBHeartRateWarning.getHeartRateWarningId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHeartRateWarning` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`warning_type` = ?,`warning_heart_rate_type` = ?,`min_heart_rate` = ?,`max_heart_rate` = ?,`start_timestamp` = ?,`end_timestamp` = ?,`min_heart_rate_threshold` = ?,`max_heart_rate_threshold` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `_id` = ?";
        }
    }

    public za9(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List m(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHeartRateWarning where ssoid = ? and (sync_status = 0 or updated = 1) and start_timestamp between ? and ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.WARNING_TYPE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.WARNING_HEART_RATE_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_heart_rate");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE_THRESHOLD);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MAX_HEART_RATE_THRESHOLD);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHeartRateWarning dBHeartRateWarning = new DBHeartRateWarning();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBHeartRateWarning.setHeartRateWarningId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBHeartRateWarning.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRateWarning.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBHeartRateWarning.setDeviceUniqueId(text);
                dBHeartRateWarning.setWarningType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHeartRateWarning.setWarningHeartRateType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHeartRateWarning.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRateWarning.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRateWarning.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHeartRateWarning.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRateWarning.setMinHeartRateThreshold((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRateWarning.setMaxHeartRateThreshold((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = i3;
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBHeartRateWarning.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                int i7 = columnIndexOrThrow4;
                dBHeartRateWarning.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i4));
                int i8 = columnIndexOrThrow15;
                int i9 = columnIndexOrThrow5;
                dBHeartRateWarning.setUpdated((int) sQLiteStatementPrepare.getLong(i8));
                arrayList2.add(dBHeartRateWarning);
                columnIndexOrThrow5 = i9;
                columnIndexOrThrow14 = i4;
                columnIndexOrThrow15 = i8;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow3 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long o(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select count(start_timestamp) from DBHeartRateWarning where ssoid = ? and start_timestamp between ? and ? and warning_heart_rate_type = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer q(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBHeartRateWarning where ssoid = ?");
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

    public static /* synthetic */ List r(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHeartRateWarning where ssoid = ? and start_timestamp >= ? and start_timestamp <= ? group by start_timestamp order by start_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.WARNING_TYPE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.WARNING_HEART_RATE_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_heart_rate");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE_THRESHOLD);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MAX_HEART_RATE_THRESHOLD);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHeartRateWarning dBHeartRateWarning = new DBHeartRateWarning();
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                dBHeartRateWarning.setHeartRateWarningId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBHeartRateWarning.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRateWarning.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBHeartRateWarning.setDeviceUniqueId(text);
                dBHeartRateWarning.setWarningType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHeartRateWarning.setWarningHeartRateType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHeartRateWarning.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRateWarning.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRateWarning.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHeartRateWarning.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRateWarning.setMinHeartRateThreshold((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRateWarning.setMaxHeartRateThreshold((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = i;
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBHeartRateWarning.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                int i5 = columnIndexOrThrow4;
                dBHeartRateWarning.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i2));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow5;
                dBHeartRateWarning.setUpdated((int) sQLiteStatementPrepare.getLong(i6));
                arrayList2.add(dBHeartRateWarning);
                columnIndexOrThrow5 = i7;
                columnIndexOrThrow14 = i2;
                columnIndexOrThrow15 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow3 = i4;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer s(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBHeartRateWarning where ssoid = ?");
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

    public static /* synthetic */ List t(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHeartRateWarning where ssoid = ? and start_timestamp between ? and ? order by start_timestamp desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.WARNING_TYPE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.WARNING_HEART_RATE_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_heart_rate");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE_THRESHOLD);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MAX_HEART_RATE_THRESHOLD);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHeartRateWarning dBHeartRateWarning = new DBHeartRateWarning();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBHeartRateWarning.setHeartRateWarningId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBHeartRateWarning.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRateWarning.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBHeartRateWarning.setDeviceUniqueId(text);
                dBHeartRateWarning.setWarningType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHeartRateWarning.setWarningHeartRateType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHeartRateWarning.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRateWarning.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRateWarning.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHeartRateWarning.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRateWarning.setMinHeartRateThreshold((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRateWarning.setMaxHeartRateThreshold((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = i2;
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBHeartRateWarning.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                int i6 = columnIndexOrThrow4;
                dBHeartRateWarning.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i3));
                int i7 = columnIndexOrThrow15;
                int i8 = columnIndexOrThrow5;
                dBHeartRateWarning.setUpdated((int) sQLiteStatementPrepare.getLong(i7));
                arrayList2.add(dBHeartRateWarning);
                columnIndexOrThrow5 = i8;
                columnIndexOrThrow14 = i3;
                columnIndexOrThrow15 = i7;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow3 = i5;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List u(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHeartRateWarning where ssoid = ? and start_timestamp between ? and ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.WARNING_TYPE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.WARNING_HEART_RATE_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_heart_rate");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE_THRESHOLD);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MAX_HEART_RATE_THRESHOLD);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHeartRateWarning dBHeartRateWarning = new DBHeartRateWarning();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBHeartRateWarning.setHeartRateWarningId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBHeartRateWarning.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRateWarning.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBHeartRateWarning.setDeviceUniqueId(text);
                dBHeartRateWarning.setWarningType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHeartRateWarning.setWarningHeartRateType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHeartRateWarning.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRateWarning.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRateWarning.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHeartRateWarning.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRateWarning.setMinHeartRateThreshold((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRateWarning.setMaxHeartRateThreshold((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = i2;
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBHeartRateWarning.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                int i6 = columnIndexOrThrow4;
                dBHeartRateWarning.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i3));
                int i7 = columnIndexOrThrow15;
                int i8 = columnIndexOrThrow5;
                dBHeartRateWarning.setUpdated((int) sQLiteStatementPrepare.getLong(i7));
                arrayList2.add(dBHeartRateWarning);
                columnIndexOrThrow5 = i8;
                columnIndexOrThrow14 = i3;
                columnIndexOrThrow15 = i7;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow3 = i5;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List v(String str, long j, long j2, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHeartRateWarning where ssoid = ? and start_timestamp between ? and ? and warning_heart_rate_type = ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.WARNING_TYPE);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.WARNING_HEART_RATE_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_heart_rate");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_timestamp");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MIN_HEART_RATE_THRESHOLD);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateWarningTable.MAX_HEART_RATE_THRESHOLD);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHeartRateWarning dBHeartRateWarning = new DBHeartRateWarning();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBHeartRateWarning.setHeartRateWarningId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBHeartRateWarning.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRateWarning.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBHeartRateWarning.setDeviceUniqueId(text);
                dBHeartRateWarning.setWarningType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHeartRateWarning.setWarningHeartRateType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHeartRateWarning.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRateWarning.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRateWarning.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHeartRateWarning.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRateWarning.setMinHeartRateThreshold((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRateWarning.setMaxHeartRateThreshold((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = i4;
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBHeartRateWarning.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                int i8 = columnIndexOrThrow4;
                dBHeartRateWarning.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i5));
                int i9 = columnIndexOrThrow15;
                int i10 = columnIndexOrThrow5;
                dBHeartRateWarning.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                arrayList2.add(dBHeartRateWarning);
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow14 = i5;
                columnIndexOrThrow15 = i9;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow3 = i7;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long w(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHeartRateWarning where ssoid = ?");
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

    public static /* synthetic */ List x(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select start_timestamp from DBHeartRateWarning where ssoid = ? and start_timestamp >= ? and start_timestamp <= ? order by start_timestamp asc");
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

    @NonNull
    public static List<Class<?>> y() {
        return Collections.EMPTY_LIST;
    }

    public final /* synthetic */ Integer A(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.ma9
    public List<Long> a(final List<DBHeartRateWarning> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ra9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.z(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ma9
    public int b(final List<DBHeartRateWarning> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ua9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.A(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ma9
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.oa9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return za9.w(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.ma9
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.xa9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return za9.s(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ma9
    public List<DBHeartRateWarning> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ya9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return za9.m(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ma9
    public List<DBHeartRateWarning> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.sa9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return za9.r(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ma9
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.na9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return za9.q(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ma9
    public List<Long> h(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.pa9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return za9.x(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ma9
    public List<DBHeartRateWarning> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wa9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return za9.t(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ma9
    public List<DBHeartRateWarning> j(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.va9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return za9.u(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ma9
    public long k(final long j, final long j2, final int i, final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ta9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return za9.o(str, j, j2, i, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.ma9
    public List<DBHeartRateWarning> l(final long j, final long j2, final int i, final int i2, final int i3, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qa9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return za9.v(str, j, j2, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List z(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }
}
