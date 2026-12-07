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
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.stress.DBStress;
import com.heytap.databaseengineservice.db.table.stress.DBStressDataStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class yil implements lil {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBStress> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBStress> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBStress> d = new c();

    public class a extends EntityInsertAdapter<DBStress> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBStress dBStress) {
            sQLiteStatement.mo4745bindLong(1, dBStress.getStressDataId());
            if (dBStress.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBStress.getClientDataId());
            }
            if (dBStress.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBStress.getSsoid());
            }
            if (dBStress.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBStress.getDeviceUniqueId());
            }
            if (dBStress.getDeviceName() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBStress.getDeviceName());
            }
            sQLiteStatement.mo4745bindLong(6, dBStress.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBStress.getStressType());
            sQLiteStatement.mo4745bindLong(8, dBStress.getStressValue());
            sQLiteStatement.mo4745bindLong(9, dBStress.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBStress.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBStress.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBStress.getUpdated());
            if (dBStress.getSdnn() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4745bindLong(13, dBStress.getSdnn().intValue());
            }
            if (dBStress.getRmssd() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4745bindLong(14, dBStress.getRmssd().intValue());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBStressTable` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`device_name`,`data_created_timestamp`,`stress_type`,`stress_value`,`display`,`sync_status`,`modified_timestamp`,`updated`,`sdnn`,`rmssd`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBStress> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBStress dBStress) {
            if (dBStress.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBStress.getSsoid());
            }
            if (dBStress.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBStress.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBStress.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBStress.getStressType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBStressTable` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ? AND `stress_type` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBStress> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBStress dBStress) {
            sQLiteStatement.mo4745bindLong(1, dBStress.getStressDataId());
            if (dBStress.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBStress.getClientDataId());
            }
            if (dBStress.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBStress.getSsoid());
            }
            if (dBStress.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBStress.getDeviceUniqueId());
            }
            if (dBStress.getDeviceName() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBStress.getDeviceName());
            }
            sQLiteStatement.mo4745bindLong(6, dBStress.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBStress.getStressType());
            sQLiteStatement.mo4745bindLong(8, dBStress.getStressValue());
            sQLiteStatement.mo4745bindLong(9, dBStress.getDisplay());
            sQLiteStatement.mo4745bindLong(10, dBStress.getSyncStatus());
            sQLiteStatement.mo4745bindLong(11, dBStress.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBStress.getUpdated());
            if (dBStress.getSdnn() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4745bindLong(13, dBStress.getSdnn().intValue());
            }
            if (dBStress.getRmssd() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4745bindLong(14, dBStress.getRmssd().intValue());
            }
            if (dBStress.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBStress.getSsoid());
            }
            if (dBStress.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBStress.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(17, dBStress.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(18, dBStress.getStressType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBStressTable` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`device_name` = ?,`data_created_timestamp` = ?,`stress_type` = ?,`stress_value` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ?,`sdnn` = ?,`rmssd` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ? AND `stress_type` = ?";
        }
    }

    public yil(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    @NonNull
    public static List<Class<?>> A() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List m(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, '' as ssoid, client_data_id, device_unique_id, device_name, stress_type, stress_value, data_created_timestamp, display, modified_timestamp, sync_status, updated, sdnn, rmssd from DBStressTable where ssoid = ? and (sync_status = 0 or updated = 1) and data_created_timestamp between ? and ? and stress_type >= 0 order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
                DBStress dBStress = new DBStress();
                dBStress.setStressDataId(sQLiteStatementPrepare.getLong(0));
                Integer numValueOf = null;
                dBStress.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBStress.setClientDataId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBStress.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBStress.setDeviceName(sQLiteStatementPrepare.isNull(4) ? null : sQLiteStatementPrepare.getText(4));
                dBStress.setStressType((int) sQLiteStatementPrepare.getLong(5));
                dBStress.setStressValue((int) sQLiteStatementPrepare.getLong(6));
                dBStress.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(7));
                dBStress.setDisplay((int) sQLiteStatementPrepare.getLong(8));
                dBStress.setModifiedTimestamp(sQLiteStatementPrepare.getLong(9));
                dBStress.setSyncStatus((int) sQLiteStatementPrepare.getLong(10));
                dBStress.setUpdated((int) sQLiteStatementPrepare.getLong(11));
                dBStress.setSdnn(sQLiteStatementPrepare.isNull(12) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(12)));
                if (!sQLiteStatementPrepare.isNull(13)) {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(13));
                }
                dBStress.setRmssd(numValueOf);
                arrayList.add(dBStress);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer o(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBStressTable where ssoid = ?");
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

    public static /* synthetic */ List q(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        Integer numValueOf;
        DBStress dBStress;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBStressTable where ssoid = ? and data_created_timestamp between ? and ? order by data_created_timestamp desc limit ?");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressTable.STRESS_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressTable.SDNN);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressTable.RMSSD);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBStress dBStress2 = new DBStress();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBStress2.setStressDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBStress2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBStress2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBStress2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBStress2.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBStress2.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBStress2.setStressType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBStress2.setStressValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBStress2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBStress2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBStress2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBStress2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                if (sQLiteStatementPrepare.isNull(i2)) {
                    dBStress = dBStress2;
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i2));
                    dBStress = dBStress2;
                }
                dBStress.setSdnn(numValueOf);
                dBStress.setRmssd(sQLiteStatementPrepare.isNull(i3) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i3)));
                arrayList2.add(dBStress);
                columnIndexOrThrow13 = i2;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow14 = i3;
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

    public static /* synthetic */ List r(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        Integer numValueOf;
        DBStress dBStress;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBStressTable where ssoid = ? and data_created_timestamp between ? and ? and display = ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressTable.STRESS_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressTable.SDNN);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressTable.RMSSD);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBStress dBStress2 = new DBStress();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBStress2.setStressDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBStress2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBStress2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBStress2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBStress2.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBStress2.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBStress2.setStressType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBStress2.setStressValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBStress2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBStress2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBStress2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBStress2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                if (sQLiteStatementPrepare.isNull(i3)) {
                    dBStress = dBStress2;
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i3));
                    dBStress = dBStress2;
                }
                dBStress.setSdnn(numValueOf);
                dBStress.setRmssd(sQLiteStatementPrepare.isNull(i4) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i4)));
                arrayList2.add(dBStress);
                columnIndexOrThrow13 = i3;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow14 = i4;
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

    public static /* synthetic */ List t(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        Integer numValueOf;
        DBStress dBStress;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBStressTable where ssoid = ? and data_created_timestamp >= ? and data_created_timestamp <= ? order by data_created_timestamp desc");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressTable.STRESS_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressTable.SDNN);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressTable.RMSSD);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBStress dBStress2 = new DBStress();
                int i = columnIndexOrThrow13;
                int i2 = columnIndexOrThrow14;
                dBStress2.setStressDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBStress2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBStress2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBStress2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBStress2.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBStress2.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBStress2.setStressType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBStress2.setStressValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBStress2.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBStress2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBStress2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBStress2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                if (sQLiteStatementPrepare.isNull(i)) {
                    dBStress = dBStress2;
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i));
                    dBStress = dBStress2;
                }
                dBStress.setSdnn(numValueOf);
                dBStress.setRmssd(sQLiteStatementPrepare.isNull(i2) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(i2)));
                arrayList2.add(dBStress);
                columnIndexOrThrow13 = i;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow14 = i2;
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

    public static /* synthetic */ Long v(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBStressTable where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ Integer x(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBStressTable where ssoid = ?");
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

    public final /* synthetic */ List B(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List C(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(y(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ DBStressDataStat D(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            return sQLiteStatementPrepare.step() ? z(sQLiteStatementPrepare) : null;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List E(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(z(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer F(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.lil
    public List<Long> a(final List<DBStress> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.qil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.B(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lil
    public int b(final List<DBStress> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.xil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.F(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.lil
    public DBStressDataStat c(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (DBStressDataStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.uil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.D(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lil
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.nil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yil.x(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.lil
    public List<DBStress> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yil.m(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lil
    public List<DBStress> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ril
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yil.t(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lil
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.mil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yil.o(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.lil
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.oil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yil.v(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.lil
    public List<DBStress> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yil.q(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lil
    public List<DBStressDataStat> j(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.pil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.E(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lil
    public List<DBStress> k(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.til
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yil.r(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lil
    public List<DBStress> l(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.sil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.C(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    public final DBStress y(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_name");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_created_timestamp");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBStressTable.STRESS_TYPE);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "stress_value");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBStressTable.SDNN);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBStressTable.RMSSD);
        DBStress dBStress = new DBStress();
        if (columnIndex != -1) {
            dBStress.setStressDataId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBStress.setClientDataId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBStress.setSsoid(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBStress.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBStress.setDeviceName(sQLiteStatement.isNull(columnIndex5) ? null : sQLiteStatement.getText(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBStress.setDataCreatedTimestamp(sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBStress.setStressType((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBStress.setStressValue((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBStress.setDisplay((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBStress.setSyncStatus((int) sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBStress.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBStress.setUpdated((int) sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBStress.setSdnn(sQLiteStatement.isNull(columnIndex13) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex13)));
        }
        if (columnIndex14 != -1) {
            dBStress.setRmssd(sQLiteStatement.isNull(columnIndex14) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex14)));
        }
        return dBStress;
    }

    public final DBStressDataStat z(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_hr");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "min_hr");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "average_hr");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_stress_timestamp");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBStressDataStatTable.RELAX_STRESS_TOTAL_TIME);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBStressDataStatTable.NORMAL_STRESS_TOTAL_TIME);
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBStressDataStatTable.MIDDLE_STRESS_TOTAL_TIME);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBStressDataStatTable.HIGH_STRESS_TOTAL_TIME);
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "metadata");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBStressDataStat dBStressDataStat = new DBStressDataStat();
        if (columnIndex != -1) {
            dBStressDataStat.setStressDataStatId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBStressDataStat.setClientDataId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBStressDataStat.setSsoid(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBStressDataStat.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBStressDataStat.setDate((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBStressDataStat.setTimezone(sQLiteStatement.isNull(columnIndex6) ? null : sQLiteStatement.getText(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBStressDataStat.setMaxStress((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBStressDataStat.setMinStress((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBStressDataStat.setAverageStress((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBStressDataStat.setMaxStressTimestamp(sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBStressDataStat.setRelaxStressTotalTime((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBStressDataStat.setNormalStressTotalTime((int) sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBStressDataStat.setMiddleStressTotalTime((int) sQLiteStatement.getLong(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBStressDataStat.setHighStressTotalTime((int) sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBStressDataStat.setMetadata(sQLiteStatement.isNull(columnIndex15) ? null : sQLiteStatement.getText(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBStressDataStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBStressDataStat.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBStressDataStat.setUpdated((int) sQLiteStatement.getLong(columnIndex18));
        }
        return dBStressDataStat;
    }
}
