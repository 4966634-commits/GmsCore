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
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class ks1 implements vr1 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBBloodOxygenSaturation> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBBloodOxygenSaturation> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBBloodOxygenSaturation> d = new c();

    public class a extends EntityInsertAdapter<DBBloodOxygenSaturation> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodOxygenSaturation dBBloodOxygenSaturation) {
            sQLiteStatement.mo4745bindLong(1, dBBloodOxygenSaturation.getBloodOxygenSaturationId());
            if (dBBloodOxygenSaturation.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBBloodOxygenSaturation.getClientDataId());
            }
            if (dBBloodOxygenSaturation.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBBloodOxygenSaturation.getSsoid());
            }
            if (dBBloodOxygenSaturation.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBBloodOxygenSaturation.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBBloodOxygenSaturation.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBBloodOxygenSaturation.getBloodOxygenSaturationType());
            sQLiteStatement.mo4745bindLong(7, dBBloodOxygenSaturation.getBloodOxygenSaturationValue());
            sQLiteStatement.mo4745bindLong(8, dBBloodOxygenSaturation.getDisplay());
            sQLiteStatement.mo4745bindLong(9, dBBloodOxygenSaturation.getSyncStatus());
            sQLiteStatement.mo4745bindLong(10, dBBloodOxygenSaturation.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBBloodOxygenSaturation.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBBloodOxygenSaturation` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`data_created_timestamp`,`blood_oxygen_saturation_type`,`blood_oxygen_saturation_value`,`display`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBBloodOxygenSaturation> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodOxygenSaturation dBBloodOxygenSaturation) {
            if (dBBloodOxygenSaturation.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBBloodOxygenSaturation.getSsoid());
            }
            if (dBBloodOxygenSaturation.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBBloodOxygenSaturation.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBBloodOxygenSaturation.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBBloodOxygenSaturation.getBloodOxygenSaturationType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBBloodOxygenSaturation` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ? AND `blood_oxygen_saturation_type` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBBloodOxygenSaturation> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodOxygenSaturation dBBloodOxygenSaturation) {
            sQLiteStatement.mo4745bindLong(1, dBBloodOxygenSaturation.getBloodOxygenSaturationId());
            if (dBBloodOxygenSaturation.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBBloodOxygenSaturation.getClientDataId());
            }
            if (dBBloodOxygenSaturation.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBBloodOxygenSaturation.getSsoid());
            }
            if (dBBloodOxygenSaturation.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBBloodOxygenSaturation.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBBloodOxygenSaturation.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(6, dBBloodOxygenSaturation.getBloodOxygenSaturationType());
            sQLiteStatement.mo4745bindLong(7, dBBloodOxygenSaturation.getBloodOxygenSaturationValue());
            sQLiteStatement.mo4745bindLong(8, dBBloodOxygenSaturation.getDisplay());
            sQLiteStatement.mo4745bindLong(9, dBBloodOxygenSaturation.getSyncStatus());
            sQLiteStatement.mo4745bindLong(10, dBBloodOxygenSaturation.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBBloodOxygenSaturation.getUpdated());
            if (dBBloodOxygenSaturation.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBBloodOxygenSaturation.getSsoid());
            }
            if (dBBloodOxygenSaturation.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBBloodOxygenSaturation.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(14, dBBloodOxygenSaturation.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(15, dBBloodOxygenSaturation.getBloodOxygenSaturationType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBBloodOxygenSaturation` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`data_created_timestamp` = ?,`blood_oxygen_saturation_type` = ?,`blood_oxygen_saturation_value` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ? AND `blood_oxygen_saturation_type` = ?";
        }
    }

    public ks1(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List A(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, '' as ssoid, client_data_id, device_unique_id, blood_oxygen_saturation_type, blood_oxygen_saturation_value, data_created_timestamp, display, modified_timestamp, sync_status, updated from DBBloodOxygenSaturation where ssoid = ? and (sync_status = 0 or updated = 1) and data_created_timestamp between ? and ? and blood_oxygen_saturation_type >= 0 and blood_oxygen_saturation_type <= 10 order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
                DBBloodOxygenSaturation dBBloodOxygenSaturation = new DBBloodOxygenSaturation();
                dBBloodOxygenSaturation.setBloodOxygenSaturationId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBBloodOxygenSaturation.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBBloodOxygenSaturation.setClientDataId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                if (!sQLiteStatementPrepare.isNull(3)) {
                    text = sQLiteStatementPrepare.getText(3);
                }
                dBBloodOxygenSaturation.setDeviceUniqueId(text);
                dBBloodOxygenSaturation.setBloodOxygenSaturationType((int) sQLiteStatementPrepare.getLong(4));
                dBBloodOxygenSaturation.setBloodOxygenSaturationValue((int) sQLiteStatementPrepare.getLong(5));
                dBBloodOxygenSaturation.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(6));
                dBBloodOxygenSaturation.setDisplay((int) sQLiteStatementPrepare.getLong(7));
                dBBloodOxygenSaturation.setModifiedTimestamp(sQLiteStatementPrepare.getLong(8));
                dBBloodOxygenSaturation.setSyncStatus((int) sQLiteStatementPrepare.getLong(9));
                dBBloodOxygenSaturation.setUpdated((int) sQLiteStatementPrepare.getLong(10));
                arrayList.add(dBBloodOxygenSaturation);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer B(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBBloodOxygenSaturation where ssoid = ?");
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

    @NonNull
    public static List<Class<?>> D() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Integer c(String str, String str2, long j, long j2, int[] iArr, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int i = 4;
            if (iArr == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                for (int i2 : iArr) {
                    sQLiteStatementPrepare.mo4745bindLong(i, i2);
                    i++;
                }
            }
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List p(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodOxygenSaturation where ssoid = ? and data_created_timestamp between ? and ? order by data_created_timestamp desc limit ?");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBBloodOxygenSaturation dBBloodOxygenSaturation = new DBBloodOxygenSaturation();
                dBBloodOxygenSaturation.setBloodOxygenSaturationId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBBloodOxygenSaturation.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBBloodOxygenSaturation.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBBloodOxygenSaturation.setDeviceUniqueId(text);
                dBBloodOxygenSaturation.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodOxygenSaturation.setBloodOxygenSaturationType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBBloodOxygenSaturation.setBloodOxygenSaturationValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodOxygenSaturation.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodOxygenSaturation.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodOxygenSaturation.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodOxygenSaturation.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBBloodOxygenSaturation);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List q(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodOxygenSaturation where ssoid = ? and display = ? order by data_created_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBBloodOxygenSaturation dBBloodOxygenSaturation = new DBBloodOxygenSaturation();
                dBBloodOxygenSaturation.setBloodOxygenSaturationId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBBloodOxygenSaturation.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBBloodOxygenSaturation.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBBloodOxygenSaturation.setDeviceUniqueId(text);
                dBBloodOxygenSaturation.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodOxygenSaturation.setBloodOxygenSaturationType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBBloodOxygenSaturation.setBloodOxygenSaturationValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodOxygenSaturation.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodOxygenSaturation.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodOxygenSaturation.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodOxygenSaturation.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBBloodOxygenSaturation);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long r(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBBloodOxygenSaturation where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ List s(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodOxygenSaturation where ssoid = ? and data_created_timestamp >= ? and data_created_timestamp <= ? order by data_created_timestamp desc");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBBloodOxygenSaturation dBBloodOxygenSaturation = new DBBloodOxygenSaturation();
                dBBloodOxygenSaturation.setBloodOxygenSaturationId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBBloodOxygenSaturation.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBBloodOxygenSaturation.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBBloodOxygenSaturation.setDeviceUniqueId(text);
                dBBloodOxygenSaturation.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodOxygenSaturation.setBloodOxygenSaturationType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBBloodOxygenSaturation.setBloodOxygenSaturationValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodOxygenSaturation.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodOxygenSaturation.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodOxygenSaturation.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodOxygenSaturation.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBBloodOxygenSaturation);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List t(String str, String str2, long j, long j2, int i, List list, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int i5 = 5;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i5);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i5, r7.intValue());
                    }
                    i5++;
                }
            }
            long j3 = i3;
            sQLiteStatementPrepare.mo4745bindLong(i2 + 5, j3);
            sQLiteStatementPrepare.mo4745bindLong(i2 + 6, j3);
            sQLiteStatementPrepare.mo4745bindLong(i2 + 7, i4);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBBloodOxygenSaturation dBBloodOxygenSaturation = new DBBloodOxygenSaturation();
                dBBloodOxygenSaturation.setBloodOxygenSaturationId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBBloodOxygenSaturation.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBBloodOxygenSaturation.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBBloodOxygenSaturation.setDeviceUniqueId(text);
                dBBloodOxygenSaturation.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodOxygenSaturation.setBloodOxygenSaturationType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBBloodOxygenSaturation.setBloodOxygenSaturationValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodOxygenSaturation.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodOxygenSaturation.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodOxygenSaturation.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodOxygenSaturation.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBBloodOxygenSaturation);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer v(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBBloodOxygenSaturation where ssoid = ?");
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

    public static /* synthetic */ List w(String str, String str2, long j, long j2, int i, List list, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int i4 = 5;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i4);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i4, r8.intValue());
                    }
                    i4++;
                }
            }
            long j3 = i3;
            sQLiteStatementPrepare.mo4745bindLong(i2 + 5, j3);
            sQLiteStatementPrepare.mo4745bindLong(i2 + 6, j3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_TYPE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationTable.BLOOD_OXYGEN_SATURATION_VALUE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBBloodOxygenSaturation dBBloodOxygenSaturation = new DBBloodOxygenSaturation();
                dBBloodOxygenSaturation.setBloodOxygenSaturationId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                String text = null;
                dBBloodOxygenSaturation.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBBloodOxygenSaturation.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                dBBloodOxygenSaturation.setDeviceUniqueId(text);
                dBBloodOxygenSaturation.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodOxygenSaturation.setBloodOxygenSaturationType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBBloodOxygenSaturation.setBloodOxygenSaturationValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodOxygenSaturation.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodOxygenSaturation.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodOxygenSaturation.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodOxygenSaturation.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                arrayList.add(dBBloodOxygenSaturation);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBBloodOxygenSaturationDataStat x(String str, int i, String str2, long j, long j2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, i);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                Iterator it = list.iterator();
                int i2 = 5;
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i2);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i2, r9.intValue());
                    }
                    i2++;
                }
            }
            DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat2 = new DBBloodOxygenSaturationDataStat();
                dBBloodOxygenSaturationDataStat2.setBloodOxygenSaturationDataStatId(sQLiteStatementPrepare.getLong(0));
                dBBloodOxygenSaturationDataStat2.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                if (!sQLiteStatementPrepare.isNull(2)) {
                    text = sQLiteStatementPrepare.getText(2);
                }
                dBBloodOxygenSaturationDataStat2.setDeviceUniqueId(text);
                dBBloodOxygenSaturationDataStat2.setDate((int) sQLiteStatementPrepare.getLong(3));
                dBBloodOxygenSaturationDataStat2.setMaxBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(4));
                dBBloodOxygenSaturationDataStat2.setBloodOxygenSaturationDrop((int) sQLiteStatementPrepare.getLong(5));
                dBBloodOxygenSaturationDataStat2.setLowBloodOxygenSaturationTotalTime(sQLiteStatementPrepare.getLong(6));
                dBBloodOxygenSaturationDataStat2.setLowBloodOxygenSaturationDay((int) sQLiteStatementPrepare.getLong(7));
                dBBloodOxygenSaturationDataStat2.setMinBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(8));
                dBBloodOxygenSaturationDataStat2.setAverageBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(9));
                dBBloodOxygenSaturationDataStat2.setSyncStatus((int) sQLiteStatementPrepare.getLong(10));
                dBBloodOxygenSaturationDataStat2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(11));
                dBBloodOxygenSaturationDataStat2.setUpdated((int) sQLiteStatementPrepare.getLong(12));
                dBBloodOxygenSaturationDataStat = dBBloodOxygenSaturationDataStat2;
            }
            sQLiteStatementPrepare.close();
            return dBBloodOxygenSaturationDataStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final DBBloodOxygenSaturationDataStat C(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBBloodOxygenSaturationDataStatTable.MAX_BLOOD_OXYGEN_SATURATION);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBBloodOxygenSaturationDataStatTable.MIN_BLOOD_OXYGEN_SATURATION);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBBloodOxygenSaturationDataStatTable.AVERAGE_BLOOD_OXYGEN_SATURATION);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBBloodOxygenSaturationDataStatTable.BLOOD_OXYGEN_SATURATION_DROP);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_TOTAL_TIME);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_DAY);
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "metadata");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat = new DBBloodOxygenSaturationDataStat();
        if (columnIndex != -1) {
            dBBloodOxygenSaturationDataStat.setBloodOxygenSaturationDataStatId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBBloodOxygenSaturationDataStat.setClientDataId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBBloodOxygenSaturationDataStat.setSsoid(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBBloodOxygenSaturationDataStat.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBBloodOxygenSaturationDataStat.setDate((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBBloodOxygenSaturationDataStat.setTimezone(sQLiteStatement.isNull(columnIndex6) ? null : sQLiteStatement.getText(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBBloodOxygenSaturationDataStat.setMaxBloodOxygenSaturation((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBBloodOxygenSaturationDataStat.setMinBloodOxygenSaturation((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBBloodOxygenSaturationDataStat.setAverageBloodOxygenSaturation((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBBloodOxygenSaturationDataStat.setBloodOxygenSaturationDrop((int) sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBBloodOxygenSaturationDataStat.setLowBloodOxygenSaturationTotalTime(sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBBloodOxygenSaturationDataStat.setLowBloodOxygenSaturationDay((int) sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBBloodOxygenSaturationDataStat.setMetadata(sQLiteStatement.isNull(columnIndex13) ? null : sQLiteStatement.getText(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBBloodOxygenSaturationDataStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBBloodOxygenSaturationDataStat.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBBloodOxygenSaturationDataStat.setUpdated((int) sQLiteStatement.getLong(columnIndex16));
        }
        return dBBloodOxygenSaturationDataStat;
    }

    public final /* synthetic */ List E(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ DBBloodOxygenSaturationDataStat F(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            return sQLiteStatementPrepare.step() ? C(sQLiteStatementPrepare) : null;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer G(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.vr1
    public List<Long> a(final List<DBBloodOxygenSaturation> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.bs1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.E(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vr1
    public int b(final List<DBBloodOxygenSaturation> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.js1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.G(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.vr1
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.zr1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ks1.v(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.vr1
    public List<DBBloodOxygenSaturation> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.is1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ks1.A(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vr1
    public List<DBBloodOxygenSaturation> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gs1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ks1.s(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vr1
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.cs1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ks1.B(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.vr1
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.as1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ks1.r(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.vr1
    public List<DBBloodOxygenSaturation> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xr1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ks1.p(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vr1
    public int j(final String str, final long j, final long j2, final int[] iArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("select count(*) from DBBloodOxygenSaturation where ssoid = ");
        sb.append("?");
        sb.append(" and data_created_timestamp between ");
        sb.append("?");
        sb.append(" and ");
        sb.append("?");
        sb.append(" and display = 1 and blood_oxygen_saturation_type in (");
        StringUtil.appendPlaceholders(sb, iArr == null ? 1 : iArr.length);
        sb.append(") and blood_oxygen_saturation_value < 90");
        final String string = sb.toString();
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wr1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ks1.c(string, str, j, j2, iArr, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.vr1
    public DBBloodOxygenSaturationDataStat k(final String str, final long j, final long j2, final int i, final List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select _id, ssoid, device_unique_id, ");
        sb.append("?");
        sb.append(" as date, max(blood_oxygen_saturation_value) as max_blood_oxygen_saturation, 0 as blood_oxygen_saturation_drop, 0 as low_blood_oxygen_saturation_total_time, 0 as low_blood_oxygen_saturation_day,  min(blood_oxygen_saturation_value) as min_blood_oxygen_saturation, avg(blood_oxygen_saturation_value) as average_blood_oxygen_saturation, sync_status, 0 as modified_timestamp, updated from DBBloodOxygenSaturation where ssoid = ");
        sb.append("?");
        sb.append(" and data_created_timestamp >= ");
        sb.append("?");
        sb.append(" and data_created_timestamp <= ");
        sb.append("?");
        sb.append("  and blood_oxygen_saturation_type in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and display = 1 order by data_created_timestamp desc limit 1");
        final String string = sb.toString();
        return (DBBloodOxygenSaturationDataStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ds1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ks1.x(string, i, str, j, j2, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vr1
    public List<DBBloodOxygenSaturation> l(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.es1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ks1.q(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vr1
    public List<DBBloodOxygenSaturation> m(final String str, final long j, final long j2, final int i, final int i2, final List<Integer> list, final int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBBloodOxygenSaturation where ssoid = ");
        sb.append("?");
        sb.append(" and data_created_timestamp between ");
        sb.append("?");
        sb.append(" and ");
        sb.append("?");
        sb.append(" and display = ");
        sb.append("?");
        sb.append(" and blood_oxygen_saturation_type in (");
        final int size = list == null ? 1 : list.size();
        StringUtil.appendPlaceholders(sb, size);
        sb.append(") order by case when ");
        sb.append("?");
        sb.append(" = 1 then data_created_timestamp end desc, case when ");
        sb.append("?");
        sb.append(" = 0 then data_created_timestamp end asc limit ");
        sb.append("?");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hs1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ks1.t(string, str, j, j2, i, list, size, i3, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vr1
    public List<DBBloodOxygenSaturation> n(final String str, final long j, final long j2, final int i, final List<Integer> list, final int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBBloodOxygenSaturation where ssoid = ");
        sb.append("?");
        sb.append(" and data_created_timestamp between ");
        sb.append("?");
        sb.append(" and ");
        sb.append("?");
        sb.append(" and display = ");
        sb.append("?");
        sb.append(" and blood_oxygen_saturation_type in (");
        final int size = list == null ? 1 : list.size();
        StringUtil.appendPlaceholders(sb, size);
        sb.append(") order by case when ");
        sb.append("?");
        sb.append(" = 1 then data_created_timestamp end desc, case when ");
        sb.append("?");
        sb.append(" = 0 then data_created_timestamp end asc");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fs1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ks1.w(string, str, j, j2, i, list, size, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vr1
    public DBBloodOxygenSaturationDataStat o(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (DBBloodOxygenSaturationDataStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.yr1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.F(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }
}
