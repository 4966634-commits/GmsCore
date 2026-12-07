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
import com.heytap.databaseengineservice.db.table.relax.DBRelax;
import com.heytap.databaseengineservice.db.table.relax.DBRelaxStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class qsg implements fsg {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBRelax> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBRelax> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBRelax> d = new c();

    public class a extends EntityInsertAdapter<DBRelax> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBRelax dBRelax) {
            if (dBRelax.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBRelax.getClientDataId());
            }
            if (dBRelax.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBRelax.getSsoid());
            }
            if (dBRelax.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBRelax.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(4, dBRelax.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBRelax.getRelaxDuration());
            sQLiteStatement.mo4745bindLong(6, dBRelax.getMaxHeartRate());
            sQLiteStatement.mo4745bindLong(7, dBRelax.getMinHeartRate());
            sQLiteStatement.mo4745bindLong(8, dBRelax.getStressValue());
            if (dBRelax.getPhysicalMental() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4745bindLong(9, dBRelax.getPhysicalMental().intValue());
            }
            if (dBRelax.getPhysicalMentalState() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4745bindLong(10, dBRelax.getPhysicalMentalState().intValue());
            }
            sQLiteStatement.mo4745bindLong(11, dBRelax.getType());
            sQLiteStatement.mo4745bindLong(12, dBRelax.getSubType());
            if (dBRelax.getHeartRateDetail() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBRelax.getHeartRateDetail());
            }
            sQLiteStatement.mo4745bindLong(14, dBRelax.getVersion());
            if (dBRelax.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBRelax.getExtension());
            }
            sQLiteStatement.mo4745bindLong(16, dBRelax.getDisplay());
            sQLiteStatement.mo4745bindLong(17, dBRelax.getSyncStatus());
            sQLiteStatement.mo4745bindLong(18, dBRelax.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(19, dBRelax.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBRelax` (`client_data_id`,`ssoid`,`device_unique_id`,`start_timestamp`,`relax_duration`,`max_hr`,`min_hr`,`stress_value`,`physical_mental`,`physical_mental_state`,`type`,`sub_type`,`hr_detail`,`version`,`extension`,`display`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBRelax> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBRelax dBRelax) {
            if (dBRelax.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBRelax.getSsoid());
            }
            if (dBRelax.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBRelax.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBRelax.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBRelax` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `start_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBRelax> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBRelax dBRelax) {
            if (dBRelax.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBRelax.getClientDataId());
            }
            if (dBRelax.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBRelax.getSsoid());
            }
            if (dBRelax.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBRelax.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(4, dBRelax.getStartTimestamp());
            sQLiteStatement.mo4745bindLong(5, dBRelax.getRelaxDuration());
            sQLiteStatement.mo4745bindLong(6, dBRelax.getMaxHeartRate());
            sQLiteStatement.mo4745bindLong(7, dBRelax.getMinHeartRate());
            sQLiteStatement.mo4745bindLong(8, dBRelax.getStressValue());
            if (dBRelax.getPhysicalMental() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4745bindLong(9, dBRelax.getPhysicalMental().intValue());
            }
            if (dBRelax.getPhysicalMentalState() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4745bindLong(10, dBRelax.getPhysicalMentalState().intValue());
            }
            sQLiteStatement.mo4745bindLong(11, dBRelax.getType());
            sQLiteStatement.mo4745bindLong(12, dBRelax.getSubType());
            if (dBRelax.getHeartRateDetail() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBRelax.getHeartRateDetail());
            }
            sQLiteStatement.mo4745bindLong(14, dBRelax.getVersion());
            if (dBRelax.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBRelax.getExtension());
            }
            sQLiteStatement.mo4745bindLong(16, dBRelax.getDisplay());
            sQLiteStatement.mo4745bindLong(17, dBRelax.getSyncStatus());
            sQLiteStatement.mo4745bindLong(18, dBRelax.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(19, dBRelax.getUpdated());
            if (dBRelax.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBRelax.getSsoid());
            }
            if (dBRelax.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBRelax.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(22, dBRelax.getStartTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBRelax` SET `client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`start_timestamp` = ?,`relax_duration` = ?,`max_hr` = ?,`min_hr` = ?,`stress_value` = ?,`physical_mental` = ?,`physical_mental_state` = ?,`type` = ?,`sub_type` = ?,`hr_detail` = ?,`version` = ?,`extension` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `start_timestamp` = ?";
        }
    }

    public qsg(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer j(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBRelax where ssoid = ?");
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

    public static /* synthetic */ Long l(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBRelax where ssoid = ?");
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

    public static /* synthetic */ List m(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBRelax where ssoid = ? and start_timestamp >= ? and start_timestamp <= ? order by start_timestamp desc");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "relax_duration");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL_STATE);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_type");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.HR_DETAIL);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBRelax dBRelax = new DBRelax();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBRelax.setClientDataId(text);
                dBRelax.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBRelax.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                dBRelax.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBRelax.setRelaxDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBRelax.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBRelax.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBRelax.setStressValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBRelax.setPhysicalMental(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBRelax.setPhysicalMentalState(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBRelax.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBRelax.setSubType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBRelax.setHeartRateDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBRelax.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i4 = columnIndexOrThrow15;
                dBRelax.setExtension(sQLiteStatementPrepare.isNull(i4) ? null : sQLiteStatementPrepare.getText(i4));
                int i5 = columnIndexOrThrow16;
                int i6 = columnIndexOrThrow4;
                int i7 = columnIndexOrThrow5;
                dBRelax.setDisplay((int) sQLiteStatementPrepare.getLong(i5));
                int i8 = columnIndexOrThrow17;
                dBRelax.setSyncStatus((int) sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i8;
                dBRelax.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow19;
                dBRelax.setUpdated((int) sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBRelax);
                columnIndexOrThrow5 = i7;
                columnIndexOrThrow19 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i3;
                columnIndexOrThrow16 = i5;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow18 = i9;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow = i;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List o(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBRelax where ssoid = ? and start_timestamp between ? and ? and display = 1 and type = ? order by start_timestamp desc");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "relax_duration");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL_STATE);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_type");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.HR_DETAIL);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBRelax dBRelax = new DBRelax();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBRelax.setClientDataId(text);
                dBRelax.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBRelax.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBRelax.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBRelax.setRelaxDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBRelax.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBRelax.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBRelax.setStressValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBRelax.setPhysicalMental(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBRelax.setPhysicalMentalState(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBRelax.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBRelax.setSubType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBRelax.setHeartRateDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBRelax.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i5 = columnIndexOrThrow15;
                dBRelax.setExtension(sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5));
                int i6 = columnIndexOrThrow16;
                int i7 = columnIndexOrThrow4;
                int i8 = columnIndexOrThrow5;
                dBRelax.setDisplay((int) sQLiteStatementPrepare.getLong(i6));
                int i9 = columnIndexOrThrow17;
                dBRelax.setSyncStatus((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i9;
                dBRelax.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow19;
                dBRelax.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBRelax);
                columnIndexOrThrow5 = i8;
                columnIndexOrThrow19 = i11;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow16 = i6;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow18 = i10;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List p(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBRelax where ssoid = ? and start_timestamp between ? and ? order by start_timestamp desc limit ?");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "relax_duration");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL_STATE);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_type");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.HR_DETAIL);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBRelax dBRelax = new DBRelax();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBRelax.setClientDataId(text);
                dBRelax.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBRelax.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBRelax.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBRelax.setRelaxDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBRelax.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBRelax.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBRelax.setStressValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBRelax.setPhysicalMental(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBRelax.setPhysicalMentalState(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBRelax.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBRelax.setSubType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBRelax.setHeartRateDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBRelax.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i5 = columnIndexOrThrow15;
                dBRelax.setExtension(sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5));
                int i6 = columnIndexOrThrow16;
                int i7 = columnIndexOrThrow4;
                int i8 = columnIndexOrThrow5;
                dBRelax.setDisplay((int) sQLiteStatementPrepare.getLong(i6));
                int i9 = columnIndexOrThrow17;
                dBRelax.setSyncStatus((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i9;
                dBRelax.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow19;
                dBRelax.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBRelax);
                columnIndexOrThrow5 = i8;
                columnIndexOrThrow19 = i11;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow16 = i6;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow18 = i10;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow = i2;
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
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select client_data_id, '' as ssoid, device_unique_id, start_timestamp, relax_duration, max_hr, min_hr, stress_value, physical_mental, physical_mental_state, type, sub_type, hr_detail, version, extension, display, sync_status, modified_timestamp, updated from DBRelax where ssoid = ? and (sync_status = 0 or updated = 1) and type > 0 and sub_type > 0 and start_timestamp between ? and ? order by case when ? = 1 then start_timestamp end desc, case when ? = 0 then start_timestamp end asc limit ?");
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
                DBRelax dBRelax = new DBRelax();
                String text = null;
                dBRelax.setClientDataId(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                dBRelax.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBRelax.setDeviceUniqueId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBRelax.setStartTimestamp(sQLiteStatementPrepare.getLong(3));
                dBRelax.setRelaxDuration((int) sQLiteStatementPrepare.getLong(4));
                dBRelax.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(5));
                dBRelax.setMinHeartRate((int) sQLiteStatementPrepare.getLong(6));
                dBRelax.setStressValue((int) sQLiteStatementPrepare.getLong(7));
                dBRelax.setPhysicalMental(sQLiteStatementPrepare.isNull(8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(8)));
                dBRelax.setPhysicalMentalState(sQLiteStatementPrepare.isNull(9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(9)));
                dBRelax.setType((int) sQLiteStatementPrepare.getLong(10));
                dBRelax.setSubType((int) sQLiteStatementPrepare.getLong(11));
                dBRelax.setHeartRateDetail(sQLiteStatementPrepare.isNull(12) ? null : sQLiteStatementPrepare.getText(12));
                dBRelax.setVersion((int) sQLiteStatementPrepare.getLong(13));
                if (!sQLiteStatementPrepare.isNull(14)) {
                    text = sQLiteStatementPrepare.getText(14);
                }
                dBRelax.setExtension(text);
                dBRelax.setDisplay((int) sQLiteStatementPrepare.getLong(15));
                dBRelax.setSyncStatus((int) sQLiteStatementPrepare.getLong(16));
                dBRelax.setModifiedTimestamp(sQLiteStatementPrepare.getLong(17));
                dBRelax.setUpdated((int) sQLiteStatementPrepare.getLong(18));
                arrayList.add(dBRelax);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List s(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBRelax where ssoid = ? and start_timestamp between ? and ? and display != 2 order by start_timestamp desc");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "relax_duration");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_value");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.PHYSICAL_MENTAL_STATE);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_type");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBRelaxTable.HR_DETAIL);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBRelax dBRelax = new DBRelax();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBRelax.setClientDataId(text);
                dBRelax.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBRelax.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                dBRelax.setStartTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBRelax.setRelaxDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBRelax.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBRelax.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBRelax.setStressValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBRelax.setPhysicalMental(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBRelax.setPhysicalMentalState(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBRelax.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBRelax.setSubType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBRelax.setHeartRateDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBRelax.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i4 = columnIndexOrThrow15;
                dBRelax.setExtension(sQLiteStatementPrepare.isNull(i4) ? null : sQLiteStatementPrepare.getText(i4));
                int i5 = columnIndexOrThrow16;
                int i6 = columnIndexOrThrow4;
                int i7 = columnIndexOrThrow5;
                dBRelax.setDisplay((int) sQLiteStatementPrepare.getLong(i5));
                int i8 = columnIndexOrThrow17;
                dBRelax.setSyncStatus((int) sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow18;
                columnIndexOrThrow17 = i8;
                dBRelax.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow19;
                dBRelax.setUpdated((int) sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBRelax);
                columnIndexOrThrow5 = i7;
                columnIndexOrThrow19 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i3;
                columnIndexOrThrow16 = i5;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow18 = i9;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow = i;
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
    public static List<Class<?>> v() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.fsg
    public List<Long> a(final List<DBRelax> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.isg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.w(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fsg
    public int b(final List<DBRelax> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.gsg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.y(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.fsg
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.psg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qsg.l(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.fsg
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.osg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qsg.j(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.fsg
    public List<DBRelax> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nsg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qsg.r(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fsg
    public List<DBRelax> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hsg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qsg.m(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fsg
    public List<DBRelax> g(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lsg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qsg.o(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fsg
    public List<DBRelaxStat> h(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ksg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.x(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fsg
    public List<DBRelax> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.msg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qsg.p(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fsg
    public List<DBRelax> k(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.jsg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qsg.s(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    public final DBRelaxStat u(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "type");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "total_duration");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBRelaxStatTable.TOTAL_COUNTS);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "extension");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBRelaxStat dBRelaxStat = new DBRelaxStat();
        if (columnIndex != -1) {
            dBRelaxStat.setRelaxStatDataId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBRelaxStat.setSsoid(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBRelaxStat.setDate((int) sQLiteStatement.getLong(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBRelaxStat.setTimezone(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBRelaxStat.setType((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBRelaxStat.setTotalDuration(sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBRelaxStat.setTotalCounts((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBRelaxStat.setExtension(sQLiteStatement.isNull(columnIndex8) ? null : sQLiteStatement.getText(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBRelaxStat.setDisplay((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBRelaxStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBRelaxStat.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBRelaxStat.setUpdated((int) sQLiteStatement.getLong(columnIndex12));
        }
        return dBRelaxStat;
    }

    public final /* synthetic */ List w(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List x(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(u(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer y(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
