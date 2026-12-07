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
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class et1 implements os1 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBBloodOxygenSaturationDataStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBBloodOxygenSaturationDataStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBBloodOxygenSaturationDataStat> d = new c();

    public class a extends EntityInsertAdapter<DBBloodOxygenSaturationDataStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBBloodOxygenSaturationDataStat.getBloodOxygenSaturationDataStatId());
            if (dBBloodOxygenSaturationDataStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBBloodOxygenSaturationDataStat.getClientDataId());
            }
            if (dBBloodOxygenSaturationDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBBloodOxygenSaturationDataStat.getSsoid());
            }
            if (dBBloodOxygenSaturationDataStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBBloodOxygenSaturationDataStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBBloodOxygenSaturationDataStat.getDate());
            if (dBBloodOxygenSaturationDataStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBBloodOxygenSaturationDataStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(7, dBBloodOxygenSaturationDataStat.getMaxBloodOxygenSaturation());
            sQLiteStatement.mo4745bindLong(8, dBBloodOxygenSaturationDataStat.getMinBloodOxygenSaturation());
            sQLiteStatement.mo4745bindLong(9, dBBloodOxygenSaturationDataStat.getAverageBloodOxygenSaturation());
            sQLiteStatement.mo4745bindLong(10, dBBloodOxygenSaturationDataStat.getBloodOxygenSaturationDrop());
            sQLiteStatement.mo4745bindLong(11, dBBloodOxygenSaturationDataStat.getLowBloodOxygenSaturationTotalTime());
            sQLiteStatement.mo4745bindLong(12, dBBloodOxygenSaturationDataStat.getLowBloodOxygenSaturationDay());
            if (dBBloodOxygenSaturationDataStat.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBBloodOxygenSaturationDataStat.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(14, dBBloodOxygenSaturationDataStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(15, dBBloodOxygenSaturationDataStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(16, dBBloodOxygenSaturationDataStat.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBBloodOxygenSaturationDataStat` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`date`,`timezone`,`max_blood_oxygen_saturation`,`min_blood_oxygen_saturation`,`average_blood_oxygen_saturation`,`blood_oxygen_saturation_drop`,`low_blood_oxygen_saturation_total_time`,`low_blood_oxygen_saturation_day`,`metadata`,`sync_status`,`modified_timestamp`,`updated`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBBloodOxygenSaturationDataStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBBloodOxygenSaturationDataStat.getBloodOxygenSaturationDataStatId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBBloodOxygenSaturationDataStat` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBBloodOxygenSaturationDataStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBBloodOxygenSaturationDataStat.getBloodOxygenSaturationDataStatId());
            if (dBBloodOxygenSaturationDataStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBBloodOxygenSaturationDataStat.getClientDataId());
            }
            if (dBBloodOxygenSaturationDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBBloodOxygenSaturationDataStat.getSsoid());
            }
            if (dBBloodOxygenSaturationDataStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBBloodOxygenSaturationDataStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBBloodOxygenSaturationDataStat.getDate());
            if (dBBloodOxygenSaturationDataStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBBloodOxygenSaturationDataStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(7, dBBloodOxygenSaturationDataStat.getMaxBloodOxygenSaturation());
            sQLiteStatement.mo4745bindLong(8, dBBloodOxygenSaturationDataStat.getMinBloodOxygenSaturation());
            sQLiteStatement.mo4745bindLong(9, dBBloodOxygenSaturationDataStat.getAverageBloodOxygenSaturation());
            sQLiteStatement.mo4745bindLong(10, dBBloodOxygenSaturationDataStat.getBloodOxygenSaturationDrop());
            sQLiteStatement.mo4745bindLong(11, dBBloodOxygenSaturationDataStat.getLowBloodOxygenSaturationTotalTime());
            sQLiteStatement.mo4745bindLong(12, dBBloodOxygenSaturationDataStat.getLowBloodOxygenSaturationDay());
            if (dBBloodOxygenSaturationDataStat.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBBloodOxygenSaturationDataStat.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(14, dBBloodOxygenSaturationDataStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(15, dBBloodOxygenSaturationDataStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(16, dBBloodOxygenSaturationDataStat.getUpdated());
            sQLiteStatement.mo4745bindLong(17, dBBloodOxygenSaturationDataStat.getBloodOxygenSaturationDataStatId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBBloodOxygenSaturationDataStat` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`date` = ?,`timezone` = ?,`max_blood_oxygen_saturation` = ?,`min_blood_oxygen_saturation` = ?,`average_blood_oxygen_saturation` = ?,`blood_oxygen_saturation_drop` = ?,`low_blood_oxygen_saturation_total_time` = ?,`low_blood_oxygen_saturation_day` = ?,`metadata` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `_id` = ?";
        }
    }

    public et1(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List B(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, date, max_blood_oxygen_saturation, min_blood_oxygen_saturation, average_blood_oxygen_saturation, blood_oxygen_saturation_drop, low_blood_oxygen_saturation_total_time, low_blood_oxygen_saturation_day, metadata, sync_status, timezone, updated, modified_timestamp from DBBloodOxygenSaturationDataStat where ssoid = ? and (sync_status = 0 or updated = 1) and date between ? and ? and min_blood_oxygen_saturation > 0 and max_blood_oxygen_saturation >= min_blood_oxygen_saturation order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
                DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat = new DBBloodOxygenSaturationDataStat();
                dBBloodOxygenSaturationDataStat.setBloodOxygenSaturationDataStatId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBBloodOxygenSaturationDataStat.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBBloodOxygenSaturationDataStat.setDate((int) sQLiteStatementPrepare.getLong(2));
                dBBloodOxygenSaturationDataStat.setMaxBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(3));
                dBBloodOxygenSaturationDataStat.setMinBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(4));
                dBBloodOxygenSaturationDataStat.setAverageBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(5));
                dBBloodOxygenSaturationDataStat.setBloodOxygenSaturationDrop((int) sQLiteStatementPrepare.getLong(6));
                dBBloodOxygenSaturationDataStat.setLowBloodOxygenSaturationTotalTime(sQLiteStatementPrepare.getLong(7));
                dBBloodOxygenSaturationDataStat.setLowBloodOxygenSaturationDay((int) sQLiteStatementPrepare.getLong(8));
                dBBloodOxygenSaturationDataStat.setMetadata(sQLiteStatementPrepare.isNull(9) ? null : sQLiteStatementPrepare.getText(9));
                dBBloodOxygenSaturationDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(10));
                if (!sQLiteStatementPrepare.isNull(11)) {
                    text = sQLiteStatementPrepare.getText(11);
                }
                dBBloodOxygenSaturationDataStat.setTimezone(text);
                dBBloodOxygenSaturationDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(12));
                dBBloodOxygenSaturationDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(13));
                arrayList.add(dBBloodOxygenSaturationDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long D(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBBloodOxygenSaturationDataStat where ssoid = ?");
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

    @NonNull
    public static List<Class<?>> F() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List q(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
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
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.MAX_BLOOD_OXYGEN_SATURATION);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.MIN_BLOOD_OXYGEN_SATURATION);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.AVERAGE_BLOOD_OXYGEN_SATURATION);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.BLOOD_OXYGEN_SATURATION_DROP);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_TOTAL_TIME);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_DAY);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat = new DBBloodOxygenSaturationDataStat();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBBloodOxygenSaturationDataStat.setBloodOxygenSaturationDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBBloodOxygenSaturationDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBBloodOxygenSaturationDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBBloodOxygenSaturationDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBBloodOxygenSaturationDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodOxygenSaturationDataStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBBloodOxygenSaturationDataStat.setMaxBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodOxygenSaturationDataStat.setMinBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodOxygenSaturationDataStat.setAverageBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodOxygenSaturationDataStat.setBloodOxygenSaturationDrop((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodOxygenSaturationDataStat.setLowBloodOxygenSaturationTotalTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBBloodOxygenSaturationDataStat.setLowBloodOxygenSaturationDay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBBloodOxygenSaturationDataStat.setMetadata(sQLiteStatementPrepare.isNull(i2) ? null : sQLiteStatementPrepare.getText(i2));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBBloodOxygenSaturationDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i3));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                dBBloodOxygenSaturationDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i6));
                int i8 = columnIndexOrThrow16;
                int i9 = columnIndexOrThrow5;
                dBBloodOxygenSaturationDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i8));
                arrayList2.add(dBBloodOxygenSaturationDataStat);
                columnIndexOrThrow5 = i9;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow14 = i3;
                columnIndexOrThrow3 = i5;
                arrayList = arrayList2;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow2 = i4;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer r(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBBloodOxygenSaturationDataStat where ssoid = ?");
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

    public static /* synthetic */ Integer s(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBBloodOxygenSaturationDataStat where ssoid = ?");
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

    public static /* synthetic */ Integer u(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select min(date) from DBBloodOxygenSaturationDataStat where ssoid = ? and date >= ?");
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

    public static /* synthetic */ DBBloodOxygenSaturationDataStat w(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodOxygenSaturationDataStat where ssoid = ? and date = ? and min_blood_oxygen_saturation > 0 and max_blood_oxygen_saturation >= min_blood_oxygen_saturation");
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
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.MAX_BLOOD_OXYGEN_SATURATION);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.MIN_BLOOD_OXYGEN_SATURATION);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.AVERAGE_BLOOD_OXYGEN_SATURATION);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.BLOOD_OXYGEN_SATURATION_DROP);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_TOTAL_TIME);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_DAY);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat = null;
            if (sQLiteStatementPrepare.step()) {
                DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat2 = new DBBloodOxygenSaturationDataStat();
                dBBloodOxygenSaturationDataStat2.setBloodOxygenSaturationDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBBloodOxygenSaturationDataStat2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBBloodOxygenSaturationDataStat2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBBloodOxygenSaturationDataStat2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBBloodOxygenSaturationDataStat2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodOxygenSaturationDataStat2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBBloodOxygenSaturationDataStat2.setMaxBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodOxygenSaturationDataStat2.setMinBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodOxygenSaturationDataStat2.setAverageBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodOxygenSaturationDataStat2.setBloodOxygenSaturationDrop((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodOxygenSaturationDataStat2.setLowBloodOxygenSaturationTotalTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBBloodOxygenSaturationDataStat2.setLowBloodOxygenSaturationDay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBBloodOxygenSaturationDataStat2.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBBloodOxygenSaturationDataStat2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBBloodOxygenSaturationDataStat2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBBloodOxygenSaturationDataStat2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBBloodOxygenSaturationDataStat = dBBloodOxygenSaturationDataStat2;
            }
            sQLiteStatementPrepare.close();
            return dBBloodOxygenSaturationDataStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer x(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(date) from DBBloodOxygenSaturationDataStat where ssoid = ? and date <= ?");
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

    public static /* synthetic */ List y(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select 0 as _id, client_data_id, ssoid, device_unique_id, date, timezone, max_blood_oxygen_saturation, min_blood_oxygen_saturation, average_blood_oxygen_saturation, blood_oxygen_saturation_drop, low_blood_oxygen_saturation_total_time, low_blood_oxygen_saturation_day, metadata, sync_status, modified_timestamp, updated from DBBloodOxygenSaturationDataStat where ssoid = ? and date between ? and ? order by date desc limit ?");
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
                DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat = new DBBloodOxygenSaturationDataStat();
                dBBloodOxygenSaturationDataStat.setBloodOxygenSaturationDataStatId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBBloodOxygenSaturationDataStat.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBBloodOxygenSaturationDataStat.setSsoid(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBBloodOxygenSaturationDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBBloodOxygenSaturationDataStat.setDate((int) sQLiteStatementPrepare.getLong(4));
                dBBloodOxygenSaturationDataStat.setTimezone(sQLiteStatementPrepare.isNull(5) ? null : sQLiteStatementPrepare.getText(5));
                dBBloodOxygenSaturationDataStat.setMaxBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(6));
                dBBloodOxygenSaturationDataStat.setMinBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(7));
                dBBloodOxygenSaturationDataStat.setAverageBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(8));
                dBBloodOxygenSaturationDataStat.setBloodOxygenSaturationDrop((int) sQLiteStatementPrepare.getLong(9));
                dBBloodOxygenSaturationDataStat.setLowBloodOxygenSaturationTotalTime(sQLiteStatementPrepare.getLong(10));
                dBBloodOxygenSaturationDataStat.setLowBloodOxygenSaturationDay((int) sQLiteStatementPrepare.getLong(11));
                if (!sQLiteStatementPrepare.isNull(12)) {
                    text = sQLiteStatementPrepare.getText(12);
                }
                dBBloodOxygenSaturationDataStat.setMetadata(text);
                dBBloodOxygenSaturationDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(13));
                dBBloodOxygenSaturationDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(14));
                dBBloodOxygenSaturationDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(15));
                arrayList.add(dBBloodOxygenSaturationDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List z(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodOxygenSaturationDataStat where ssoid = ? and date between ? and ? and min_blood_oxygen_saturation > 0 and max_blood_oxygen_saturation >= min_blood_oxygen_saturation order by date desc");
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
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.MAX_BLOOD_OXYGEN_SATURATION);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.MIN_BLOOD_OXYGEN_SATURATION);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.AVERAGE_BLOOD_OXYGEN_SATURATION);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.BLOOD_OXYGEN_SATURATION_DROP);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_TOTAL_TIME);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBBloodOxygenSaturationDataStatTable.LOW_BLOOD_OXYGEN_SATURATION_DAY);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat = new DBBloodOxygenSaturationDataStat();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBBloodOxygenSaturationDataStat.setBloodOxygenSaturationDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBBloodOxygenSaturationDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBBloodOxygenSaturationDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBBloodOxygenSaturationDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBBloodOxygenSaturationDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodOxygenSaturationDataStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBBloodOxygenSaturationDataStat.setMaxBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodOxygenSaturationDataStat.setMinBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodOxygenSaturationDataStat.setAverageBloodOxygenSaturation((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodOxygenSaturationDataStat.setBloodOxygenSaturationDrop((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodOxygenSaturationDataStat.setLowBloodOxygenSaturationTotalTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBBloodOxygenSaturationDataStat.setLowBloodOxygenSaturationDay((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBBloodOxygenSaturationDataStat.setMetadata(sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBBloodOxygenSaturationDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i4));
                int i7 = columnIndexOrThrow15;
                int i8 = columnIndexOrThrow4;
                dBBloodOxygenSaturationDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i7));
                int i9 = columnIndexOrThrow16;
                int i10 = columnIndexOrThrow5;
                dBBloodOxygenSaturationDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                arrayList2.add(dBBloodOxygenSaturationDataStat);
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow14 = i4;
                columnIndexOrThrow3 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow2 = i5;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final DBBloodOxygenSaturationDataStat E(@NonNull SQLiteStatement sQLiteStatement) {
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

    public final /* synthetic */ Long H(DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBBloodOxygenSaturationDataStat));
    }

    public final /* synthetic */ List I(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer J(DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBBloodOxygenSaturationDataStat));
    }

    public final /* synthetic */ Integer K(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.os1
    public List<Long> a(final List<DBBloodOxygenSaturationDataStat> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.us1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.I(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.os1
    public int b(final List<DBBloodOxygenSaturationDataStat> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ts1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.K(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.os1
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ct1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return et1.D(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.os1
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.qs1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return et1.s(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.os1
    public List<DBBloodOxygenSaturationDataStat> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zs1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return et1.z(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.os1
    public List<DBBloodOxygenSaturationDataStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.rs1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return et1.B(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.os1
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.at1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return et1.r(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.os1
    public List<DBBloodOxygenSaturationDataStat> h(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBBloodOxygenSaturationDataStat where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and (sync_status = 0 or updated = 1)");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ss1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return et1.q(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.os1
    public int i(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.vs1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return et1.u(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.os1
    public int k(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ws1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return et1.x(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.os1
    public List<DBBloodOxygenSaturationDataStat> l(final int i, final int i2, final int i3, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.dt1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return et1.y(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.os1
    public DBBloodOxygenSaturationDataStat m(final String str, final int i) {
        return (DBBloodOxygenSaturationDataStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ps1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return et1.w(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.os1
    public Long n(final DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ys1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.H(dBBloodOxygenSaturationDataStat, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.os1
    public int o(final DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.bt1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.J(dBBloodOxygenSaturationDataStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.os1
    public List<DBBloodOxygenSaturationDataStat> p(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xs1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.G(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }
}
