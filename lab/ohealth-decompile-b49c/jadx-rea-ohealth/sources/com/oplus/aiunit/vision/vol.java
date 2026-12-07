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
import com.heytap.databaseengineservice.db.table.stress.DBStressDataStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class vol implements fol {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBStressDataStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBStressDataStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBStressDataStat> d = new c();

    public class a extends EntityInsertAdapter<DBStressDataStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBStressDataStat dBStressDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBStressDataStat.getStressDataStatId());
            if (dBStressDataStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBStressDataStat.getClientDataId());
            }
            if (dBStressDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBStressDataStat.getSsoid());
            }
            if (dBStressDataStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBStressDataStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBStressDataStat.getDate());
            if (dBStressDataStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBStressDataStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(7, dBStressDataStat.getMaxStress());
            sQLiteStatement.mo4745bindLong(8, dBStressDataStat.getMinStress());
            sQLiteStatement.mo4745bindLong(9, dBStressDataStat.getAverageStress());
            sQLiteStatement.mo4745bindLong(10, dBStressDataStat.getMaxStressTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBStressDataStat.getRelaxStressTotalTime());
            sQLiteStatement.mo4745bindLong(12, dBStressDataStat.getNormalStressTotalTime());
            sQLiteStatement.mo4745bindLong(13, dBStressDataStat.getMiddleStressTotalTime());
            sQLiteStatement.mo4745bindLong(14, dBStressDataStat.getHighStressTotalTime());
            if (dBStressDataStat.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBStressDataStat.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(16, dBStressDataStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(17, dBStressDataStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(18, dBStressDataStat.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBStressDataStatTable` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`date`,`timezone`,`max_hr`,`min_hr`,`average_hr`,`max_stress_timestamp`,`relax_stress_total_time`,`normal_stress_total_time`,`middle_stress_total_time`,`high_stress_total_time`,`metadata`,`sync_status`,`modified_timestamp`,`updated`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBStressDataStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBStressDataStat dBStressDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBStressDataStat.getStressDataStatId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBStressDataStatTable` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBStressDataStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBStressDataStat dBStressDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBStressDataStat.getStressDataStatId());
            if (dBStressDataStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBStressDataStat.getClientDataId());
            }
            if (dBStressDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBStressDataStat.getSsoid());
            }
            if (dBStressDataStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBStressDataStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBStressDataStat.getDate());
            if (dBStressDataStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBStressDataStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(7, dBStressDataStat.getMaxStress());
            sQLiteStatement.mo4745bindLong(8, dBStressDataStat.getMinStress());
            sQLiteStatement.mo4745bindLong(9, dBStressDataStat.getAverageStress());
            sQLiteStatement.mo4745bindLong(10, dBStressDataStat.getMaxStressTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBStressDataStat.getRelaxStressTotalTime());
            sQLiteStatement.mo4745bindLong(12, dBStressDataStat.getNormalStressTotalTime());
            sQLiteStatement.mo4745bindLong(13, dBStressDataStat.getMiddleStressTotalTime());
            sQLiteStatement.mo4745bindLong(14, dBStressDataStat.getHighStressTotalTime());
            if (dBStressDataStat.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBStressDataStat.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(16, dBStressDataStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(17, dBStressDataStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(18, dBStressDataStat.getUpdated());
            sQLiteStatement.mo4745bindLong(19, dBStressDataStat.getStressDataStatId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBStressDataStatTable` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`date` = ?,`timezone` = ?,`max_hr` = ?,`min_hr` = ?,`average_hr` = ?,`max_stress_timestamp` = ?,`relax_stress_total_time` = ?,`normal_stress_total_time` = ?,`middle_stress_total_time` = ?,`high_stress_total_time` = ?,`metadata` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `_id` = ?";
        }
    }

    public vol(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ DBStressDataStat B(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBStressDataStatTable where ssoid = ? and date = ?");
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
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "average_hr");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_stress_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.RELAX_STRESS_TOTAL_TIME);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.NORMAL_STRESS_TOTAL_TIME);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.MIDDLE_STRESS_TOTAL_TIME);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.HIGH_STRESS_TOTAL_TIME);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            DBStressDataStat dBStressDataStat = null;
            if (sQLiteStatementPrepare.step()) {
                DBStressDataStat dBStressDataStat2 = new DBStressDataStat();
                dBStressDataStat2.setStressDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBStressDataStat2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBStressDataStat2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBStressDataStat2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBStressDataStat2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBStressDataStat2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBStressDataStat2.setMaxStress((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBStressDataStat2.setMinStress((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBStressDataStat2.setAverageStress((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBStressDataStat2.setMaxStressTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBStressDataStat2.setRelaxStressTotalTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBStressDataStat2.setNormalStressTotalTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBStressDataStat2.setMiddleStressTotalTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBStressDataStat2.setHighStressTotalTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBStressDataStat2.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15));
                dBStressDataStat2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBStressDataStat2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
                dBStressDataStat2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBStressDataStat = dBStressDataStat2;
            }
            sQLiteStatementPrepare.close();
            return dBStressDataStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List D(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select 0 as _id, client_data_id, ssoid, device_unique_id, date, timezone, max_hr, min_hr, average_hr, max_stress_timestamp, relax_stress_total_time, normal_stress_total_time, middle_stress_total_time, high_stress_total_time, metadata, sync_status, modified_timestamp, updated from DBStressDataStatTable where ssoid = ? and date between ? and ? order by date desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            sQLiteStatementPrepare.mo4745bindLong(4, i3);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBStressDataStat dBStressDataStat = new DBStressDataStat();
                dBStressDataStat.setStressDataStatId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBStressDataStat.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBStressDataStat.setSsoid(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBStressDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBStressDataStat.setDate((int) sQLiteStatementPrepare.getLong(4));
                dBStressDataStat.setTimezone(sQLiteStatementPrepare.isNull(5) ? null : sQLiteStatementPrepare.getText(5));
                dBStressDataStat.setMaxStress((int) sQLiteStatementPrepare.getLong(6));
                dBStressDataStat.setMinStress((int) sQLiteStatementPrepare.getLong(7));
                dBStressDataStat.setAverageStress((int) sQLiteStatementPrepare.getLong(8));
                dBStressDataStat.setMaxStressTimestamp(sQLiteStatementPrepare.getLong(9));
                dBStressDataStat.setRelaxStressTotalTime((int) sQLiteStatementPrepare.getLong(10));
                dBStressDataStat.setNormalStressTotalTime((int) sQLiteStatementPrepare.getLong(11));
                dBStressDataStat.setMiddleStressTotalTime((int) sQLiteStatementPrepare.getLong(12));
                dBStressDataStat.setHighStressTotalTime((int) sQLiteStatementPrepare.getLong(13));
                if (!sQLiteStatementPrepare.isNull(14)) {
                    text = sQLiteStatementPrepare.getText(14);
                }
                dBStressDataStat.setMetadata(text);
                dBStressDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(15));
                dBStressDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(16));
                dBStressDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(17));
                arrayList.add(dBStressDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> F() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Integer p(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBStressDataStatTable where ssoid = ?");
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

    public static /* synthetic */ List r(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i = 2;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i, r3.intValue());
                    }
                    i++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "average_hr");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_stress_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.RELAX_STRESS_TOTAL_TIME);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.NORMAL_STRESS_TOTAL_TIME);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.MIDDLE_STRESS_TOTAL_TIME);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.HIGH_STRESS_TOTAL_TIME);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBStressDataStat dBStressDataStat = new DBStressDataStat();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBStressDataStat.setStressDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBStressDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBStressDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBStressDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBStressDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBStressDataStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBStressDataStat.setMaxStress((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBStressDataStat.setMinStress((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBStressDataStat.setAverageStress((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBStressDataStat.setMaxStressTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBStressDataStat.setRelaxStressTotalTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBStressDataStat.setNormalStressTotalTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBStressDataStat.setMiddleStressTotalTime((int) sQLiteStatementPrepare.getLong(i2));
                int i6 = columnIndexOrThrow4;
                dBStressDataStat.setHighStressTotalTime((int) sQLiteStatementPrepare.getLong(i3));
                int i7 = columnIndexOrThrow15;
                dBStressDataStat.setMetadata(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow16;
                columnIndexOrThrow15 = i7;
                dBStressDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i8));
                int i9 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i8;
                dBStressDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow18;
                int i11 = columnIndexOrThrow5;
                dBStressDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBStressDataStat);
                columnIndexOrThrow5 = i11;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow18 = i10;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow14 = i3;
                arrayList = arrayList2;
                columnIndexOrThrow4 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long t(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBStressDataStatTable where ssoid = ?");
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

    public static /* synthetic */ Integer v(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(date) from DBStressDataStatTable where ssoid = ? and date <= ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List w(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, device_unique_id, client_data_id, date, max_hr, min_hr, average_hr, max_stress_timestamp, relax_stress_total_time, normal_stress_total_time, middle_stress_total_time, high_stress_total_time, metadata, sync_status, timezone, updated, modified_timestamp from DBStressDataStatTable where ssoid = ? and (sync_status = 0 or updated = 1) and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            sQLiteStatementPrepare.mo4745bindLong(6, i4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBStressDataStat dBStressDataStat = new DBStressDataStat();
                dBStressDataStat.setStressDataStatId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBStressDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBStressDataStat.setClientDataId(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBStressDataStat.setDate((int) sQLiteStatementPrepare.getLong(3));
                dBStressDataStat.setMaxStress((int) sQLiteStatementPrepare.getLong(4));
                dBStressDataStat.setMinStress((int) sQLiteStatementPrepare.getLong(5));
                dBStressDataStat.setAverageStress((int) sQLiteStatementPrepare.getLong(6));
                dBStressDataStat.setMaxStressTimestamp(sQLiteStatementPrepare.getLong(7));
                dBStressDataStat.setRelaxStressTotalTime((int) sQLiteStatementPrepare.getLong(8));
                dBStressDataStat.setNormalStressTotalTime((int) sQLiteStatementPrepare.getLong(9));
                dBStressDataStat.setMiddleStressTotalTime((int) sQLiteStatementPrepare.getLong(10));
                dBStressDataStat.setHighStressTotalTime((int) sQLiteStatementPrepare.getLong(11));
                dBStressDataStat.setMetadata(sQLiteStatementPrepare.isNull(12) ? null : sQLiteStatementPrepare.getText(12));
                dBStressDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(13));
                if (!sQLiteStatementPrepare.isNull(14)) {
                    text = sQLiteStatementPrepare.getText(14);
                }
                dBStressDataStat.setTimezone(text);
                dBStressDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(15));
                dBStressDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(16));
                arrayList.add(dBStressDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer x(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBStressDataStatTable where ssoid = ?");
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

    public static /* synthetic */ Integer y(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select min(date) from DBStressDataStatTable where ssoid = ? and date >= ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List z(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBStressDataStatTable where ssoid = ? and date between ? and ? order by date desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "average_hr");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_stress_timestamp");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.RELAX_STRESS_TOTAL_TIME);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.NORMAL_STRESS_TOTAL_TIME);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.MIDDLE_STRESS_TOTAL_TIME);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBStressDataStatTable.HIGH_STRESS_TOTAL_TIME);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBStressDataStat dBStressDataStat = new DBStressDataStat();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBStressDataStat.setStressDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBStressDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBStressDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBStressDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBStressDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBStressDataStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBStressDataStat.setMaxStress((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBStressDataStat.setMinStress((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBStressDataStat.setAverageStress((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBStressDataStat.setMaxStressTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBStressDataStat.setRelaxStressTotalTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBStressDataStat.setNormalStressTotalTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBStressDataStat.setMiddleStressTotalTime((int) sQLiteStatementPrepare.getLong(i3));
                int i7 = columnIndexOrThrow4;
                dBStressDataStat.setHighStressTotalTime((int) sQLiteStatementPrepare.getLong(i4));
                int i8 = columnIndexOrThrow15;
                dBStressDataStat.setMetadata(sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8));
                int i9 = columnIndexOrThrow16;
                columnIndexOrThrow15 = i8;
                dBStressDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i9));
                int i10 = columnIndexOrThrow17;
                columnIndexOrThrow16 = i9;
                dBStressDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow18;
                int i12 = columnIndexOrThrow5;
                dBStressDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBStressDataStat);
                columnIndexOrThrow5 = i12;
                columnIndexOrThrow17 = i10;
                columnIndexOrThrow18 = i11;
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow14 = i4;
                arrayList = arrayList2;
                columnIndexOrThrow4 = i7;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final DBStressDataStat E(@NonNull SQLiteStatement sQLiteStatement) {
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

    public final /* synthetic */ List G(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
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

    public final /* synthetic */ Long H(DBStressDataStat dBStressDataStat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBStressDataStat));
    }

    public final /* synthetic */ List I(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer J(DBStressDataStat dBStressDataStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBStressDataStat));
    }

    public final /* synthetic */ Integer K(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.fol
    public List<Long> a(final List<DBStressDataStat> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.kol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.I(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fol
    public int b(final List<DBStressDataStat> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.iol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.K(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.fol
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vol.t(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.fol
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.uol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vol.p(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.fol
    public List<DBStressDataStat> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vol.z(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fol
    public List<DBStressDataStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.jol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vol.w(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fol
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vol.x(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.fol
    public List<DBStressDataStat> h(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBStressDataStatTable where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and (sync_status = 0 or updated = 1)");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vol.r(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fol
    public int i(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vol.y(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.fol
    public Long j(final DBStressDataStat dBStressDataStat) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.tol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.H(dBStressDataStat, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fol
    public int k(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.mol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vol.v(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.fol
    public List<DBStressDataStat> l(final int i, final int i2, final int i3, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vol.D(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fol
    public DBStressDataStat m(final String str, final int i) {
        return (DBStressDataStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.sol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vol.B(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fol
    public List<DBStressDataStat> n(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ool
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.G(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.fol
    public int o(final DBStressDataStat dBStressDataStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.pol
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.J(dBStressDataStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }
}
