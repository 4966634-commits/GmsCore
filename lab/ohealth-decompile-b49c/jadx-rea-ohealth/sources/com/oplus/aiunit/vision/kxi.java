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
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class kxi implements twi {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSleep> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSleep> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSleep> d = new c();

    public class a extends EntityInsertAdapter<DBSleep> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSleep dBSleep) {
            sQLiteStatement.mo4745bindLong(1, dBSleep.getSleepDataId());
            if (dBSleep.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleep.getClientDataId());
            }
            if (dBSleep.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSleep.getSsoid());
            }
            if (dBSleep.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSleep.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBSleep.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBSleep.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBSleep.getSleepType());
            sQLiteStatement.mo4745bindLong(8, dBSleep.getSleepState());
            sQLiteStatement.mo4745bindLong(9, dBSleep.getAlgOriginData());
            if (dBSleep.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBSleep.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(11, dBSleep.getDataVersion());
            sQLiteStatement.mo4745bindLong(12, dBSleep.getDisplay());
            sQLiteStatement.mo4745bindLong(13, dBSleep.getSyncStatus());
            sQLiteStatement.mo4745bindLong(14, dBSleep.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(15, dBSleep.getUpdated());
            if (dBSleep.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4745bindLong(16, dBSleep.getDeviceType().intValue());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSleepTable` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`start_time`,`end_time`,`sleep_type`,`sleep_state`,`alg_origin_state`,`metadata`,`data_version`,`display`,`sync_status`,`modified_timestamp`,`updated`,`device_type`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSleep> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSleep dBSleep) {
            if (dBSleep.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleep.getSsoid());
            }
            if (dBSleep.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleep.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSleep.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBSleep.getSleepType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSleepTable` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `start_time` = ? AND `sleep_type` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSleep> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSleep dBSleep) {
            sQLiteStatement.mo4745bindLong(1, dBSleep.getSleepDataId());
            if (dBSleep.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleep.getClientDataId());
            }
            if (dBSleep.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSleep.getSsoid());
            }
            if (dBSleep.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBSleep.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBSleep.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBSleep.getEndTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBSleep.getSleepType());
            sQLiteStatement.mo4745bindLong(8, dBSleep.getSleepState());
            sQLiteStatement.mo4745bindLong(9, dBSleep.getAlgOriginData());
            if (dBSleep.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBSleep.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(11, dBSleep.getDataVersion());
            sQLiteStatement.mo4745bindLong(12, dBSleep.getDisplay());
            sQLiteStatement.mo4745bindLong(13, dBSleep.getSyncStatus());
            sQLiteStatement.mo4745bindLong(14, dBSleep.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(15, dBSleep.getUpdated());
            if (dBSleep.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4745bindLong(16, dBSleep.getDeviceType().intValue());
            }
            if (dBSleep.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBSleep.getSsoid());
            }
            if (dBSleep.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBSleep.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(19, dBSleep.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(20, dBSleep.getSleepType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSleepTable` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`start_time` = ?,`end_time` = ?,`sleep_type` = ?,`sleep_state` = ?,`alg_origin_state` = ?,`metadata` = ?,`data_version` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ?,`device_type` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `start_time` = ? AND `sleep_type` = ?";
        }
    }

    public kxi(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List A(String str, String str2, long j, long j2, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        int i4;
        int i5;
        Integer numValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepTable where ssoid = ? and device_unique_id = ? and start_time between ? and ? and display = ? order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc limit ?");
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
            long j3 = i2;
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            sQLiteStatementPrepare.mo4745bindLong(7, j3);
            sQLiteStatementPrepare.mo4745bindLong(8, i3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_STATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.ALG_ORIGIN_STATE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleep dBSleep = new DBSleep();
                int i6 = columnIndexOrThrow13;
                int i7 = columnIndexOrThrow14;
                dBSleep.setSleepDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleep.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleep.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleep.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i8 = columnIndexOrThrow;
                int i9 = columnIndexOrThrow2;
                dBSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleep.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSleep.setSleepType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleep.setSleepState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleep.setAlgOriginData((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleep.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBSleep.setDataVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleep.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(i6));
                dBSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i7));
                int i10 = columnIndexOrThrow15;
                dBSleep.setUpdated((int) sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i11)) {
                    i4 = columnIndexOrThrow3;
                    i5 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i4 = columnIndexOrThrow3;
                    i5 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i11));
                }
                dBSleep.setDeviceType(numValueOf);
                arrayList2.add(dBSleep);
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow13 = i6;
                columnIndexOrThrow16 = i11;
                arrayList = arrayList2;
                columnIndexOrThrow15 = i10;
                columnIndexOrThrow14 = i7;
                columnIndexOrThrow = i8;
                columnIndexOrThrow2 = i9;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List B(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        Integer numValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepTable where ssoid = ? and start_time between ? and ? and display = ? group by start_time order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_STATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.ALG_ORIGIN_STATE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleep dBSleep = new DBSleep();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBSleep.setSleepDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleep.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleep.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleep.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleep.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSleep.setSleepType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleep.setSleepState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleep.setAlgOriginData((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleep.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBSleep.setDataVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleep.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(i4));
                dBSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i5));
                int i8 = columnIndexOrThrow15;
                dBSleep.setUpdated((int) sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i9)) {
                    i3 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i3 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i9));
                }
                dBSleep.setDeviceType(numValueOf);
                arrayList2.add(dBSleep);
                columnIndexOrThrow4 = i3;
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow16 = i9;
                arrayList = arrayList2;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow14 = i5;
                columnIndexOrThrow2 = i6;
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

    public static /* synthetic */ List C(String str, long j, long j2, String str2, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        int i4;
        Integer numValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepTable where ssoid = ? and start_time between ? and ? and device_type = ? order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                sQLiteStatementPrepare.mo4747bindText(4, str2);
            }
            long j3 = i;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            sQLiteStatementPrepare.mo4745bindLong(7, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_STATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.ALG_ORIGIN_STATE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleep dBSleep = new DBSleep();
                int i5 = columnIndexOrThrow13;
                int i6 = columnIndexOrThrow14;
                dBSleep.setSleepDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleep.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleep.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleep.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i7 = columnIndexOrThrow;
                int i8 = columnIndexOrThrow2;
                dBSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleep.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSleep.setSleepType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleep.setSleepState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleep.setAlgOriginData((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleep.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBSleep.setDataVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleep.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(i5));
                dBSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i6));
                int i9 = columnIndexOrThrow15;
                dBSleep.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i10)) {
                    i3 = columnIndexOrThrow3;
                    i4 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i3 = columnIndexOrThrow3;
                    i4 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i10));
                }
                dBSleep.setDeviceType(numValueOf);
                arrayList2.add(dBSleep);
                columnIndexOrThrow3 = i3;
                columnIndexOrThrow4 = i4;
                columnIndexOrThrow13 = i5;
                columnIndexOrThrow16 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow14 = i6;
                columnIndexOrThrow = i7;
                columnIndexOrThrow2 = i8;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long D(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSleepTable where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ List E(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        int i3;
        Integer numValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepTable where ssoid = ? and start_time between ? and ? order by start_time desc limit ?");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_STATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.ALG_ORIGIN_STATE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleep dBSleep = new DBSleep();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBSleep.setSleepDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleep.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleep.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleep.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleep.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSleep.setSleepType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleep.setSleepState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleep.setAlgOriginData((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleep.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBSleep.setDataVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleep.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(i4));
                int i8 = columnIndexOrThrow4;
                dBSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i5));
                int i9 = columnIndexOrThrow15;
                int i10 = columnIndexOrThrow5;
                dBSleep.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i11 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i11)) {
                    i2 = i4;
                    i3 = i9;
                    numValueOf = null;
                } else {
                    i2 = i4;
                    i3 = i9;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i11));
                }
                dBSleep.setDeviceType(numValueOf);
                arrayList2.add(dBSleep);
                columnIndexOrThrow3 = i7;
                columnIndexOrThrow16 = i11;
                columnIndexOrThrow14 = i5;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow15 = i3;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> G() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List q(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, '' as ssoid, client_data_id, device_unique_id, start_time, end_time, sleep_type, sleep_state, alg_origin_state, metadata, data_version, device_type, display, sync_status, updated, modified_timestamp from DBSleepTable where ssoid = ? and (sync_status = 0 or updated = 1) and start_time between ? and ? order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc limit ?");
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
                DBSleep dBSleep = new DBSleep();
                dBSleep.setSleepDataId(sQLiteStatementPrepare.getLong(0));
                Integer numValueOf = null;
                dBSleep.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBSleep.setClientDataId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBSleep.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(4));
                dBSleep.setEndTimestamp(sQLiteStatementPrepare.getLong(5));
                dBSleep.setSleepType((int) sQLiteStatementPrepare.getLong(6));
                dBSleep.setSleepState((int) sQLiteStatementPrepare.getLong(7));
                dBSleep.setAlgOriginData((int) sQLiteStatementPrepare.getLong(8));
                dBSleep.setMetadata(sQLiteStatementPrepare.isNull(9) ? null : sQLiteStatementPrepare.getText(9));
                dBSleep.setDataVersion((int) sQLiteStatementPrepare.getLong(10));
                if (!sQLiteStatementPrepare.isNull(11)) {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(11));
                }
                dBSleep.setDeviceType(numValueOf);
                dBSleep.setDisplay((int) sQLiteStatementPrepare.getLong(12));
                dBSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(13));
                dBSleep.setUpdated((int) sQLiteStatementPrepare.getLong(14));
                dBSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(15));
                arrayList.add(dBSleep);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer r(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSleepTable where ssoid = ?");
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

    public static /* synthetic */ List t(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select ssoid from DBSleepTable where ssoid is not null and ssoid != '' and display = 1 group by ssoid");
        try {
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public static /* synthetic */ Integer u(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSleepTable where ssoid = ?");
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

    public static /* synthetic */ List v(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        int i;
        int i2;
        Integer numValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepTable where ssoid = ? and start_time >= ? and end_time <= ? and (device_type is null or device_type != 0) order by start_time desc");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_STATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.ALG_ORIGIN_STATE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleep dBSleep = new DBSleep();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBSleep.setSleepDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleep.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleep.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleep.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleep.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSleep.setSleepType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleep.setSleepState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleep.setAlgOriginData((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleep.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBSleep.setDataVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleep.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(i3));
                columnIndexOrThrow14 = i4;
                int i7 = columnIndexOrThrow4;
                dBSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i8 = columnIndexOrThrow15;
                int i9 = columnIndexOrThrow5;
                dBSleep.setUpdated((int) sQLiteStatementPrepare.getLong(i8));
                int i10 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i10)) {
                    i = i3;
                    i2 = i8;
                    numValueOf = null;
                } else {
                    i = i3;
                    i2 = i8;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i10));
                }
                dBSleep.setDeviceType(numValueOf);
                arrayList2.add(dBSleep);
                arrayList = arrayList2;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow13 = i;
                columnIndexOrThrow5 = i9;
                columnIndexOrThrow15 = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List w(String str, long j, long j2, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        int i4;
        Integer numValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepTable where ssoid = ? and start_time between ? and ? and display = ? order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc limit ?");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_STATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.ALG_ORIGIN_STATE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleep dBSleep = new DBSleep();
                int i5 = columnIndexOrThrow13;
                int i6 = columnIndexOrThrow14;
                dBSleep.setSleepDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleep.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleep.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleep.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i7 = columnIndexOrThrow2;
                int i8 = columnIndexOrThrow3;
                dBSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleep.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSleep.setSleepType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleep.setSleepState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleep.setAlgOriginData((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleep.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBSleep.setDataVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleep.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(i5));
                dBSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i6));
                int i9 = columnIndexOrThrow15;
                dBSleep.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i10)) {
                    i4 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i4 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i10));
                }
                dBSleep.setDeviceType(numValueOf);
                arrayList2.add(dBSleep);
                columnIndexOrThrow4 = i4;
                columnIndexOrThrow13 = i5;
                columnIndexOrThrow16 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow14 = i6;
                columnIndexOrThrow2 = i7;
                columnIndexOrThrow3 = i8;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List x(String str, String str2, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        int i4;
        Integer numValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepTable where ssoid = ? and device_unique_id = ? and start_time between ? and ? and display = ? group by start_time order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc");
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
            long j3 = i2;
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            sQLiteStatementPrepare.mo4745bindLong(7, j3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_STATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.ALG_ORIGIN_STATE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleep dBSleep = new DBSleep();
                int i5 = columnIndexOrThrow13;
                int i6 = columnIndexOrThrow14;
                dBSleep.setSleepDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleep.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleep.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleep.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i7 = columnIndexOrThrow;
                int i8 = columnIndexOrThrow2;
                dBSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleep.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSleep.setSleepType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleep.setSleepState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleep.setAlgOriginData((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleep.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBSleep.setDataVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleep.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(i5));
                dBSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i6));
                int i9 = columnIndexOrThrow15;
                dBSleep.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i10)) {
                    i3 = columnIndexOrThrow3;
                    i4 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i3 = columnIndexOrThrow3;
                    i4 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i10));
                }
                dBSleep.setDeviceType(numValueOf);
                arrayList2.add(dBSleep);
                columnIndexOrThrow3 = i3;
                columnIndexOrThrow4 = i4;
                columnIndexOrThrow13 = i5;
                columnIndexOrThrow16 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow14 = i6;
                columnIndexOrThrow = i7;
                columnIndexOrThrow2 = i8;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List y(String str, long j, long j2, String str2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        int i3;
        Integer numValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepTable where ssoid = ? and start_time between ? and ? and device_type = ? group by start_time order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                sQLiteStatementPrepare.mo4747bindText(4, str2);
            }
            long j3 = i;
            sQLiteStatementPrepare.mo4745bindLong(5, j3);
            sQLiteStatementPrepare.mo4745bindLong(6, j3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_STATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.ALG_ORIGIN_STATE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleep dBSleep = new DBSleep();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBSleep.setSleepDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleep.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleep.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleep.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i6 = columnIndexOrThrow;
                int i7 = columnIndexOrThrow2;
                dBSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleep.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSleep.setSleepType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleep.setSleepState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleep.setAlgOriginData((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleep.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBSleep.setDataVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleep.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(i4));
                dBSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i5));
                int i8 = columnIndexOrThrow15;
                dBSleep.setUpdated((int) sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i9)) {
                    i2 = columnIndexOrThrow3;
                    i3 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i2 = columnIndexOrThrow3;
                    i3 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i9));
                }
                dBSleep.setDeviceType(numValueOf);
                arrayList2.add(dBSleep);
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow4 = i3;
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow16 = i9;
                arrayList = arrayList2;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow14 = i5;
                columnIndexOrThrow = i6;
                columnIndexOrThrow2 = i7;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List z(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        int i3;
        Integer numValueOf;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepTable where ssoid = ? and start_time between ? and ? and (device_type is null or device_type != 0) group by start_time order by case when ? = 1 then start_time end desc, case when ? = 0 then start_time end asc");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "start_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "end_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.SLEEP_STATE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepTable.ALG_ORIGIN_STATE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleep dBSleep = new DBSleep();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBSleep.setSleepDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBSleep.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleep.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBSleep.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBSleep.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBSleep.setEndTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBSleep.setSleepType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBSleep.setSleepState((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBSleep.setAlgOriginData((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBSleep.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBSleep.setDataVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleep.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBSleep.setSyncStatus((int) sQLiteStatementPrepare.getLong(i4));
                int i8 = columnIndexOrThrow4;
                dBSleep.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i5));
                int i9 = columnIndexOrThrow15;
                int i10 = columnIndexOrThrow5;
                dBSleep.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                int i11 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i11)) {
                    i2 = i4;
                    i3 = i9;
                    numValueOf = null;
                } else {
                    i2 = i4;
                    i3 = i9;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i11));
                }
                dBSleep.setDeviceType(numValueOf);
                arrayList2.add(dBSleep);
                columnIndexOrThrow3 = i7;
                columnIndexOrThrow16 = i11;
                columnIndexOrThrow14 = i5;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow15 = i3;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final /* synthetic */ List H(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer I(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<Long> a(final List<DBSleep> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.uwi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.H(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twi
    public int b(final List<DBSleep> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.xwi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.I(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<DBSleep> c(final String str, final String str2, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bxi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.x(str, str2, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twi
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.zwi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.u(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<DBSleep> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wwi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.q(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<DBSleep> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gxi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.v(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twi
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.fxi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.r(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.twi
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.axi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.D(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<DBSleep> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ywi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.E(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<String> j() {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.dxi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.t((SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<DBSleep> k(final String str, final String str2, final long j, final long j2, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ixi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.A(str, str2, j, j2, i, i3, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<DBSleep> l(final String str, final long j, final long j2, final int i, final int i2, final String str2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hxi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.C(str, j, j2, str2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<DBSleep> m(final String str, final long j, final long j2, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.cxi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.w(str, j, j2, i, i3, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<DBSleep> n(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vwi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.z(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<DBSleep> o(final String str, final long j, final long j2, final int i, final String str2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.exi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.y(str, j, j2, str2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.twi
    public List<DBSleep> p(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.jxi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kxi.B(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }
}
