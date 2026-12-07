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
import com.heytap.databaseengineservice.db.table.DBHeartRate;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class o49 implements y39 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHeartRate> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHeartRate> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHeartRate> d = new c();

    public class a extends EntityInsertAdapter<DBHeartRate> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHeartRate dBHeartRate) {
            sQLiteStatement.mo4745bindLong(1, dBHeartRate.getHeartRateDataId());
            if (dBHeartRate.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHeartRate.getClientDataId());
            }
            if (dBHeartRate.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHeartRate.getSsoid());
            }
            if (dBHeartRate.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4745bindLong(4, dBHeartRate.getDeviceType().intValue());
            }
            if (dBHeartRate.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHeartRate.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(6, dBHeartRate.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBHeartRate.getHeartRateType());
            sQLiteStatement.mo4745bindLong(8, dBHeartRate.getHeartRateValue());
            if (dBHeartRate.getReliability() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4745bindLong(9, dBHeartRate.getReliability().intValue());
            }
            sQLiteStatement.mo4745bindLong(10, dBHeartRate.getDisplay());
            sQLiteStatement.mo4745bindLong(11, dBHeartRate.getSyncStatus());
            sQLiteStatement.mo4745bindLong(12, dBHeartRate.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(13, dBHeartRate.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHeartRate` (`_id`,`client_data_id`,`ssoid`,`device_type`,`device_unique_id`,`data_created_timestamp`,`heart_rate_type`,`heart_rate_value`,`reliability`,`display`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHeartRate> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHeartRate dBHeartRate) {
            if (dBHeartRate.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHeartRate.getSsoid());
            }
            if (dBHeartRate.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHeartRate.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBHeartRate.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(4, dBHeartRate.getHeartRateType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHeartRate` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ? AND `heart_rate_type` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHeartRate> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHeartRate dBHeartRate) {
            sQLiteStatement.mo4745bindLong(1, dBHeartRate.getHeartRateDataId());
            if (dBHeartRate.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHeartRate.getClientDataId());
            }
            if (dBHeartRate.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHeartRate.getSsoid());
            }
            if (dBHeartRate.getDeviceType() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4745bindLong(4, dBHeartRate.getDeviceType().intValue());
            }
            if (dBHeartRate.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHeartRate.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(6, dBHeartRate.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(7, dBHeartRate.getHeartRateType());
            sQLiteStatement.mo4745bindLong(8, dBHeartRate.getHeartRateValue());
            if (dBHeartRate.getReliability() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4745bindLong(9, dBHeartRate.getReliability().intValue());
            }
            sQLiteStatement.mo4745bindLong(10, dBHeartRate.getDisplay());
            sQLiteStatement.mo4745bindLong(11, dBHeartRate.getSyncStatus());
            sQLiteStatement.mo4745bindLong(12, dBHeartRate.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(13, dBHeartRate.getUpdated());
            if (dBHeartRate.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBHeartRate.getSsoid());
            }
            if (dBHeartRate.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBHeartRate.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(16, dBHeartRate.getDataCreatedTimestamp());
            sQLiteStatement.mo4745bindLong(17, dBHeartRate.getHeartRateType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHeartRate` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_type` = ?,`device_unique_id` = ?,`data_created_timestamp` = ?,`heart_rate_type` = ?,`heart_rate_value` = ?,`reliability` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ? AND `heart_rate_type` = ?";
        }
    }

    public o49(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List B(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        Integer numValueOf;
        DBHeartRate dBHeartRate;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHeartRate where ssoid = ? and data_created_timestamp between ? and ? order by  data_created_timestamp desc limit ?");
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
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateTable.HEART_RATE_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateTable.HEART_RATE_VALUE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reliability");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHeartRate dBHeartRate2 = new DBHeartRate();
                int i2 = columnIndexOrThrow13;
                ArrayList arrayList2 = arrayList;
                dBHeartRate2.setHeartRateDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBHeartRate2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRate2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    dBHeartRate = dBHeartRate2;
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                    dBHeartRate = dBHeartRate2;
                }
                dBHeartRate.setDeviceType(numValueOf);
                dBHeartRate.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBHeartRate.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHeartRate.setHeartRateType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRate.setHeartRateValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRate.setReliability(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBHeartRate.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRate.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRate.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i5 = columnIndexOrThrow4;
                dBHeartRate.setUpdated((int) sQLiteStatementPrepare.getLong(i2));
                arrayList2.add(dBHeartRate);
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow13 = i2;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i3;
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

    public static /* synthetic */ List C(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        Integer numValueOf;
        DBHeartRate dBHeartRate;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHeartRate where ssoid = ? and data_created_timestamp between ? and ? and display = ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc");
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
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateTable.HEART_RATE_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateTable.HEART_RATE_VALUE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reliability");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHeartRate dBHeartRate2 = new DBHeartRate();
                int i3 = columnIndexOrThrow13;
                ArrayList arrayList2 = arrayList;
                dBHeartRate2.setHeartRateDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBHeartRate2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRate2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    dBHeartRate = dBHeartRate2;
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                    dBHeartRate = dBHeartRate2;
                }
                dBHeartRate.setDeviceType(numValueOf);
                dBHeartRate.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBHeartRate.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHeartRate.setHeartRateType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRate.setHeartRateValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRate.setReliability(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBHeartRate.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRate.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRate.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i6 = columnIndexOrThrow4;
                dBHeartRate.setUpdated((int) sQLiteStatementPrepare.getLong(i3));
                arrayList2.add(dBHeartRate);
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow13 = i3;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i4;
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

    public static /* synthetic */ List D(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, '' as ssoid, client_data_id, device_type, device_unique_id, heart_rate_type, heart_rate_value, reliability, data_created_timestamp, display, modified_timestamp, sync_status, updated from DBHeartRate where ssoid = ? and (sync_status = 0 or updated = 1) and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
                DBHeartRate dBHeartRate = new DBHeartRate();
                dBHeartRate.setHeartRateDataId(sQLiteStatementPrepare.getLong(0));
                Integer numValueOf = null;
                dBHeartRate.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBHeartRate.setClientDataId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBHeartRate.setDeviceType(sQLiteStatementPrepare.isNull(3) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(3)));
                dBHeartRate.setDeviceUniqueId(sQLiteStatementPrepare.isNull(4) ? null : sQLiteStatementPrepare.getText(4));
                dBHeartRate.setHeartRateType((int) sQLiteStatementPrepare.getLong(5));
                dBHeartRate.setHeartRateValue((int) sQLiteStatementPrepare.getLong(6));
                if (!sQLiteStatementPrepare.isNull(7)) {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(7));
                }
                dBHeartRate.setReliability(numValueOf);
                dBHeartRate.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(8));
                dBHeartRate.setDisplay((int) sQLiteStatementPrepare.getLong(9));
                dBHeartRate.setModifiedTimestamp(sQLiteStatementPrepare.getLong(10));
                dBHeartRate.setSyncStatus((int) sQLiteStatementPrepare.getLong(11));
                dBHeartRate.setUpdated((int) sQLiteStatementPrepare.getLong(12));
                arrayList.add(dBHeartRate);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> G() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Integer q(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBHeartRate where ssoid = ?");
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

    public static /* synthetic */ List s(String str, long j, long j2, int i, int i2, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select distinct _id, ssoid, device_type, device_unique_id, data_created_timestamp, heart_rate_type, heart_rate_value, display, sync_status, modified_timestamp, updated from DBHeartRate where ssoid = ? and data_created_timestamp between ? and ? and display = ? and heart_rate_type = ? order by case when ? = 'asc' then data_created_timestamp end asc,  case when ? = 'desc' then data_created_timestamp end desc");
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
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(6);
            } else {
                sQLiteStatementPrepare.mo4747bindText(6, str2);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(7);
            } else {
                sQLiteStatementPrepare.mo4747bindText(7, str2);
            }
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHeartRate dBHeartRate = new DBHeartRate();
                dBHeartRate.setHeartRateDataId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBHeartRate.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBHeartRate.setDeviceType(sQLiteStatementPrepare.isNull(2) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(2)));
                if (!sQLiteStatementPrepare.isNull(3)) {
                    text = sQLiteStatementPrepare.getText(3);
                }
                dBHeartRate.setDeviceUniqueId(text);
                dBHeartRate.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(4));
                dBHeartRate.setHeartRateType((int) sQLiteStatementPrepare.getLong(5));
                dBHeartRate.setHeartRateValue((int) sQLiteStatementPrepare.getLong(6));
                dBHeartRate.setDisplay((int) sQLiteStatementPrepare.getLong(7));
                dBHeartRate.setSyncStatus((int) sQLiteStatementPrepare.getLong(8));
                dBHeartRate.setModifiedTimestamp(sQLiteStatementPrepare.getLong(9));
                dBHeartRate.setUpdated((int) sQLiteStatementPrepare.getLong(10));
                arrayList.add(dBHeartRate);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer t(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBHeartRate where ssoid = ?");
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

    public static /* synthetic */ Long u(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHeartRate where ssoid = ? and modified_timestamp between ? and ?");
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

    public static /* synthetic */ List v(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        Integer numValueOf;
        DBHeartRate dBHeartRate;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHeartRate where ssoid = ? and data_created_timestamp >= ? and data_created_timestamp <= ? order by data_created_timestamp desc");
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
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateTable.HEART_RATE_TYPE);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBHeartRateTable.HEART_RATE_VALUE);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "reliability");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHeartRate dBHeartRate2 = new DBHeartRate();
                int i = columnIndexOrThrow13;
                ArrayList arrayList2 = arrayList;
                dBHeartRate2.setHeartRateDataId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBHeartRate2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRate2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    dBHeartRate = dBHeartRate2;
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                    dBHeartRate = dBHeartRate2;
                }
                dBHeartRate.setDeviceType(numValueOf);
                dBHeartRate.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                dBHeartRate.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBHeartRate.setHeartRateType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRate.setHeartRateValue((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRate.setReliability(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBHeartRate.setDisplay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRate.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRate.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i4 = columnIndexOrThrow4;
                dBHeartRate.setUpdated((int) sQLiteStatementPrepare.getLong(i));
                arrayList2.add(dBHeartRate);
                columnIndexOrThrow4 = i4;
                columnIndexOrThrow13 = i;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow3 = i3;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List w(String str, long j, long j2, int i, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select distinct _id, ssoid, device_type, device_unique_id, data_created_timestamp, heart_rate_type, avg(case when heart_rate_type = '4' then heart_rate_value end) as heart_rate_value, avg(case when heart_rate_type = '5' then heart_rate_value end) as display, sync_status, modified_timestamp, updated from DBHeartRate where ssoid = ? and data_created_timestamp between ? and ? and display = ? and heart_rate_type in (4, 5) order by case when ? = 'asc' then data_created_timestamp end asc,  case when ? = 'desc' then data_created_timestamp end desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                sQLiteStatementPrepare.mo4747bindText(5, str2);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(6);
            } else {
                sQLiteStatementPrepare.mo4747bindText(6, str2);
            }
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHeartRate dBHeartRate = new DBHeartRate();
                dBHeartRate.setHeartRateDataId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBHeartRate.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBHeartRate.setDeviceType(sQLiteStatementPrepare.isNull(2) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(2)));
                if (!sQLiteStatementPrepare.isNull(3)) {
                    text = sQLiteStatementPrepare.getText(3);
                }
                dBHeartRate.setDeviceUniqueId(text);
                dBHeartRate.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(4));
                dBHeartRate.setHeartRateType((int) sQLiteStatementPrepare.getLong(5));
                dBHeartRate.setHeartRateValue((int) sQLiteStatementPrepare.getLong(6));
                dBHeartRate.setDisplay((int) sQLiteStatementPrepare.getLong(7));
                dBHeartRate.setSyncStatus((int) sQLiteStatementPrepare.getLong(8));
                dBHeartRate.setModifiedTimestamp(sQLiteStatementPrepare.getLong(9));
                dBHeartRate.setUpdated((int) sQLiteStatementPrepare.getLong(10));
                arrayList.add(dBHeartRate);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List z(String str, String str2, long j, long j2, int i, int[] iArr, int i2, String str3, SQLiteConnection sQLiteConnection) {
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
            if (iArr == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                int i3 = 5;
                for (int i4 : iArr) {
                    sQLiteStatementPrepare.mo4745bindLong(i3, i4);
                    i3++;
                }
            }
            int i5 = i2 + 5;
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(i5);
            } else {
                sQLiteStatementPrepare.mo4747bindText(i5, str3);
            }
            int i6 = i2 + 6;
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(i6);
            } else {
                sQLiteStatementPrepare.mo4747bindText(i6, str3);
            }
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBHeartRate dBHeartRate = new DBHeartRate();
                dBHeartRate.setHeartRateDataId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBHeartRate.setSsoid(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBHeartRate.setDeviceType(sQLiteStatementPrepare.isNull(2) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(2)));
                if (!sQLiteStatementPrepare.isNull(3)) {
                    text = sQLiteStatementPrepare.getText(3);
                }
                dBHeartRate.setDeviceUniqueId(text);
                dBHeartRate.setDataCreatedTimestamp(sQLiteStatementPrepare.getLong(4));
                dBHeartRate.setHeartRateType((int) sQLiteStatementPrepare.getLong(5));
                dBHeartRate.setHeartRateValue((int) sQLiteStatementPrepare.getLong(6));
                dBHeartRate.setDisplay((int) sQLiteStatementPrepare.getLong(7));
                dBHeartRate.setSyncStatus((int) sQLiteStatementPrepare.getLong(8));
                dBHeartRate.setModifiedTimestamp(sQLiteStatementPrepare.getLong(9));
                dBHeartRate.setUpdated((int) sQLiteStatementPrepare.getLong(10));
                arrayList.add(dBHeartRate);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final DBHeartRate E(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_type");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_created_timestamp");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBHeartRateTable.HEART_RATE_TYPE);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBHeartRateTable.HEART_RATE_VALUE);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "reliability");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBHeartRate dBHeartRate = new DBHeartRate();
        if (columnIndex != -1) {
            dBHeartRate.setHeartRateDataId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBHeartRate.setClientDataId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBHeartRate.setSsoid(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBHeartRate.setDeviceType(sQLiteStatement.isNull(columnIndex4) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex4)));
        }
        if (columnIndex5 != -1) {
            dBHeartRate.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex5) ? null : sQLiteStatement.getText(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBHeartRate.setDataCreatedTimestamp(sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBHeartRate.setHeartRateType((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBHeartRate.setHeartRateValue((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBHeartRate.setReliability(sQLiteStatement.isNull(columnIndex9) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex9)));
        }
        if (columnIndex10 != -1) {
            dBHeartRate.setDisplay((int) sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBHeartRate.setSyncStatus((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBHeartRate.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBHeartRate.setUpdated((int) sQLiteStatement.getLong(columnIndex13));
        }
        return dBHeartRate;
    }

    public final DBHeartRateDataStat F(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "_id");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_data_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_hr");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "min_hr");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "average_hr");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "rest_hr");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "walk_avg_hr");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sleep_base_hr");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "metadata");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBHeartRateDataStat dBHeartRateDataStat = new DBHeartRateDataStat();
        if (columnIndex != -1) {
            dBHeartRateDataStat.setHeartRateDataStatId(sQLiteStatement.getLong(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBHeartRateDataStat.setClientDataId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBHeartRateDataStat.setSsoid(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBHeartRateDataStat.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBHeartRateDataStat.setDate((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBHeartRateDataStat.setTimezone(sQLiteStatement.isNull(columnIndex6) ? null : sQLiteStatement.getText(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBHeartRateDataStat.setMaxHeartRate((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBHeartRateDataStat.setMinHeartRate((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBHeartRateDataStat.setAverageHeartRate((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBHeartRateDataStat.setRestHeartRate((int) sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBHeartRateDataStat.setWalkAvgHeartRate((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBHeartRateDataStat.setSleepBaseHeartRate((int) sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBHeartRateDataStat.setMetadata(sQLiteStatement.isNull(columnIndex13) ? null : sQLiteStatement.getText(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBHeartRateDataStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBHeartRateDataStat.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBHeartRateDataStat.setUpdated((int) sQLiteStatement.getLong(columnIndex16));
        }
        return dBHeartRateDataStat;
    }

    public final /* synthetic */ List H(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List I(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(E(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ List J(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(F(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ DBHeartRateDataStat K(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            return sQLiteStatementPrepare.step() ? F(sQLiteStatementPrepare) : null;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer L(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.y39
    public List<Long> a(final List<DBHeartRate> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.m49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.H(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y39
    public int b(final List<DBHeartRate> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.c49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.L(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.y39
    public List<DBHeartRate> c(final String str, final long j, final long j2, final int i, final String str2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.i49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o49.w(str, j, j2, i, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y39
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.d49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o49.t(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.y39
    public List<DBHeartRate> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.a49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o49.D(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y39
    public List<DBHeartRate> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.l49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o49.v(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y39
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.n49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o49.q(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.y39
    public long h(final String str, final long j, final long j2) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.e49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o49.u(str, j, j2, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.y39
    public List<DBHeartRate> i(final long j, final long j2, final int i, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.b49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o49.B(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y39
    public List<DBHeartRate> j(final String str, final long j, final long j2, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.f49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o49.C(str, j, j2, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y39
    public DBHeartRateDataStat k(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (DBHeartRateDataStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.g49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.K(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y39
    public List<DBHeartRate> l(final String str, final long j, final long j2, final int i, final int i2, final String str2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.z39
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o49.s(str, j, j2, i, i2, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y39
    public List<DBHeartRate> m(final String str, final long j, final long j2, final int i, final int[] iArr, final String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("select distinct _id, ssoid, device_type, device_unique_id, data_created_timestamp, heart_rate_type, heart_rate_value, display, sync_status, modified_timestamp, updated from DBHeartRate where ssoid = ");
        sb.append("?");
        sb.append(" and data_created_timestamp between ");
        sb.append("?");
        sb.append(" and ");
        sb.append("?");
        sb.append(" and display = ");
        sb.append("?");
        sb.append(" and heart_rate_type not in (");
        final int length = iArr == null ? 1 : iArr.length;
        StringUtil.appendPlaceholders(sb, length);
        sb.append(") group by data_created_timestamp order by case when ");
        sb.append("?");
        sb.append(" = 'asc' then data_created_timestamp end asc,  case when ");
        sb.append("?");
        sb.append(" = 'desc' then data_created_timestamp end desc");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.k49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o49.z(string, str, j, j2, i, iArr, length, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y39
    public List<DBHeartRateDataStat> n(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.h49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.J(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y39
    public List<DBHeartRate> o(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.j49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.I(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }
}
