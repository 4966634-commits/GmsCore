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
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class h99 implements o89 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHeartRateDataStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHeartRateDataStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHeartRateDataStat> d = new c();

    public class a extends EntityInsertAdapter<DBHeartRateDataStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHeartRateDataStat dBHeartRateDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBHeartRateDataStat.getHeartRateDataStatId());
            if (dBHeartRateDataStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHeartRateDataStat.getClientDataId());
            }
            if (dBHeartRateDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHeartRateDataStat.getSsoid());
            }
            if (dBHeartRateDataStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHeartRateDataStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBHeartRateDataStat.getDate());
            if (dBHeartRateDataStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBHeartRateDataStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(7, dBHeartRateDataStat.getMaxHeartRate());
            sQLiteStatement.mo4745bindLong(8, dBHeartRateDataStat.getMinHeartRate());
            sQLiteStatement.mo4745bindLong(9, dBHeartRateDataStat.getAverageHeartRate());
            sQLiteStatement.mo4745bindLong(10, dBHeartRateDataStat.getRestHeartRate());
            sQLiteStatement.mo4745bindLong(11, dBHeartRateDataStat.getWalkAvgHeartRate());
            sQLiteStatement.mo4745bindLong(12, dBHeartRateDataStat.getSleepBaseHeartRate());
            if (dBHeartRateDataStat.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBHeartRateDataStat.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(14, dBHeartRateDataStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(15, dBHeartRateDataStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(16, dBHeartRateDataStat.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHeartRateDataStatTable` (`_id`,`client_data_id`,`ssoid`,`device_unique_id`,`date`,`timezone`,`max_hr`,`min_hr`,`average_hr`,`rest_hr`,`walk_avg_hr`,`sleep_base_hr`,`metadata`,`sync_status`,`modified_timestamp`,`updated`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHeartRateDataStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHeartRateDataStat dBHeartRateDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBHeartRateDataStat.getHeartRateDataStatId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHeartRateDataStatTable` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHeartRateDataStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBHeartRateDataStat dBHeartRateDataStat) {
            sQLiteStatement.mo4745bindLong(1, dBHeartRateDataStat.getHeartRateDataStatId());
            if (dBHeartRateDataStat.getClientDataId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHeartRateDataStat.getClientDataId());
            }
            if (dBHeartRateDataStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHeartRateDataStat.getSsoid());
            }
            if (dBHeartRateDataStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHeartRateDataStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(5, dBHeartRateDataStat.getDate());
            if (dBHeartRateDataStat.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBHeartRateDataStat.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(7, dBHeartRateDataStat.getMaxHeartRate());
            sQLiteStatement.mo4745bindLong(8, dBHeartRateDataStat.getMinHeartRate());
            sQLiteStatement.mo4745bindLong(9, dBHeartRateDataStat.getAverageHeartRate());
            sQLiteStatement.mo4745bindLong(10, dBHeartRateDataStat.getRestHeartRate());
            sQLiteStatement.mo4745bindLong(11, dBHeartRateDataStat.getWalkAvgHeartRate());
            sQLiteStatement.mo4745bindLong(12, dBHeartRateDataStat.getSleepBaseHeartRate());
            if (dBHeartRateDataStat.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBHeartRateDataStat.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(14, dBHeartRateDataStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(15, dBHeartRateDataStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(16, dBHeartRateDataStat.getUpdated());
            sQLiteStatement.mo4745bindLong(17, dBHeartRateDataStat.getHeartRateDataStatId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHeartRateDataStatTable` SET `_id` = ?,`client_data_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`date` = ?,`timezone` = ?,`max_hr` = ?,`min_hr` = ?,`average_hr` = ?,`rest_hr` = ?,`walk_avg_hr` = ?,`sleep_base_hr` = ?,`metadata` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `_id` = ?";
        }
    }

    public h99(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List A(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHeartRateDataStatTable where ssoid = ? and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_data_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hr");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hr");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "average_hr");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "rest_hr");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "walk_avg_hr");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_base_hr");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHeartRateDataStat dBHeartRateDataStat = new DBHeartRateDataStat();
                int i5 = columnIndexOrThrow13;
                int i6 = columnIndexOrThrow14;
                dBHeartRateDataStat.setHeartRateDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBHeartRateDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRateDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBHeartRateDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBHeartRateDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHeartRateDataStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBHeartRateDataStat.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRateDataStat.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRateDataStat.setAverageHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHeartRateDataStat.setRestHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRateDataStat.setWalkAvgHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRateDataStat.setSleepBaseHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                columnIndexOrThrow13 = i5;
                dBHeartRateDataStat.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                columnIndexOrThrow14 = i6;
                int i7 = columnIndexOrThrow2;
                int i8 = columnIndexOrThrow3;
                dBHeartRateDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i9 = columnIndexOrThrow15;
                int i10 = columnIndexOrThrow4;
                dBHeartRateDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i9));
                int i11 = columnIndexOrThrow16;
                int i12 = columnIndexOrThrow5;
                dBHeartRateDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBHeartRateDataStat);
                columnIndexOrThrow5 = i12;
                columnIndexOrThrow16 = i11;
                arrayList = arrayList2;
                columnIndexOrThrow4 = i10;
                columnIndexOrThrow3 = i8;
                columnIndexOrThrow15 = i9;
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

    public static /* synthetic */ List C(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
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
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "rest_hr");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "walk_avg_hr");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_base_hr");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHeartRateDataStat dBHeartRateDataStat = new DBHeartRateDataStat();
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBHeartRateDataStat.setHeartRateDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBHeartRateDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRateDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBHeartRateDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBHeartRateDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHeartRateDataStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBHeartRateDataStat.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRateDataStat.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRateDataStat.setAverageHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHeartRateDataStat.setRestHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRateDataStat.setWalkAvgHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRateDataStat.setSleepBaseHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBHeartRateDataStat.setMetadata(sQLiteStatementPrepare.isNull(i2) ? null : sQLiteStatementPrepare.getText(i2));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBHeartRateDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i3));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                dBHeartRateDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i6));
                int i8 = columnIndexOrThrow16;
                int i9 = columnIndexOrThrow5;
                dBHeartRateDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i8));
                arrayList2.add(dBHeartRateDataStat);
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

    public static /* synthetic */ List E(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHeartRateDataStatTable where ssoid = ? and date between ? and ?");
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
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "rest_hr");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "walk_avg_hr");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_base_hr");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBHeartRateDataStat dBHeartRateDataStat = new DBHeartRateDataStat();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBHeartRateDataStat.setHeartRateDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBHeartRateDataStat.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRateDataStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBHeartRateDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBHeartRateDataStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHeartRateDataStat.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBHeartRateDataStat.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRateDataStat.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRateDataStat.setAverageHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHeartRateDataStat.setRestHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRateDataStat.setWalkAvgHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRateDataStat.setSleepBaseHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBHeartRateDataStat.setMetadata(sQLiteStatementPrepare.isNull(i3) ? null : sQLiteStatementPrepare.getText(i3));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBHeartRateDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i4));
                int i7 = columnIndexOrThrow15;
                int i8 = columnIndexOrThrow4;
                dBHeartRateDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i7));
                int i9 = columnIndexOrThrow16;
                int i10 = columnIndexOrThrow5;
                dBHeartRateDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(i9));
                arrayList2.add(dBHeartRateDataStat);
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

    public static /* synthetic */ Integer F(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(date) from DBHeartRateDataStatTable where ssoid = ? and date <= ?");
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

    public static /* synthetic */ Integer G(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBHeartRateDataStatTable where ssoid = ?");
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

    public static /* synthetic */ List H(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select _id, client_data_id, date, max_hr, min_hr, average_hr, rest_hr, walk_avg_hr, sleep_base_hr, metadata, sync_status, timezone, updated, modified_timestamp from DBHeartRateDataStatTable where ssoid = ? and (sync_status = 0 or updated = 1) and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
                DBHeartRateDataStat dBHeartRateDataStat = new DBHeartRateDataStat();
                dBHeartRateDataStat.setHeartRateDataStatId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBHeartRateDataStat.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBHeartRateDataStat.setDate((int) sQLiteStatementPrepare.getLong(2));
                dBHeartRateDataStat.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(3));
                dBHeartRateDataStat.setMinHeartRate((int) sQLiteStatementPrepare.getLong(4));
                dBHeartRateDataStat.setAverageHeartRate((int) sQLiteStatementPrepare.getLong(5));
                dBHeartRateDataStat.setRestHeartRate((int) sQLiteStatementPrepare.getLong(6));
                dBHeartRateDataStat.setWalkAvgHeartRate((int) sQLiteStatementPrepare.getLong(7));
                dBHeartRateDataStat.setSleepBaseHeartRate((int) sQLiteStatementPrepare.getLong(8));
                dBHeartRateDataStat.setMetadata(sQLiteStatementPrepare.isNull(9) ? null : sQLiteStatementPrepare.getText(9));
                dBHeartRateDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(10));
                if (!sQLiteStatementPrepare.isNull(11)) {
                    text = sQLiteStatementPrepare.getText(11);
                }
                dBHeartRateDataStat.setTimezone(text);
                dBHeartRateDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(12));
                dBHeartRateDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(13));
                arrayList.add(dBHeartRateDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long I(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHeartRateDataStatTable where ssoid = ?");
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
    public static List<Class<?>> L() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Integer s(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBHeartRateDataStatTable where ssoid = ?");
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

    public static /* synthetic */ Integer t(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select max_hr from DBHeartRateDataStatTable where ssoid = ? order by date desc limit ?");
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

    public static /* synthetic */ List v(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select 0 as _id, client_data_id, ssoid, device_unique_id, date, timezone, max_hr, min_hr, average_hr, rest_hr, walk_avg_hr, sleep_base_hr, metadata, sync_status, modified_timestamp, updated from DBHeartRateDataStatTable where ssoid = ? and date between ? and ? order by date desc limit ?");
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
                DBHeartRateDataStat dBHeartRateDataStat = new DBHeartRateDataStat();
                dBHeartRateDataStat.setHeartRateDataStatId(sQLiteStatementPrepare.getLong(0));
                String text = null;
                dBHeartRateDataStat.setClientDataId(sQLiteStatementPrepare.isNull(1) ? null : sQLiteStatementPrepare.getText(1));
                dBHeartRateDataStat.setSsoid(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBHeartRateDataStat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3));
                dBHeartRateDataStat.setDate((int) sQLiteStatementPrepare.getLong(4));
                dBHeartRateDataStat.setTimezone(sQLiteStatementPrepare.isNull(5) ? null : sQLiteStatementPrepare.getText(5));
                dBHeartRateDataStat.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(6));
                dBHeartRateDataStat.setMinHeartRate((int) sQLiteStatementPrepare.getLong(7));
                dBHeartRateDataStat.setAverageHeartRate((int) sQLiteStatementPrepare.getLong(8));
                dBHeartRateDataStat.setRestHeartRate((int) sQLiteStatementPrepare.getLong(9));
                dBHeartRateDataStat.setWalkAvgHeartRate((int) sQLiteStatementPrepare.getLong(10));
                dBHeartRateDataStat.setSleepBaseHeartRate((int) sQLiteStatementPrepare.getLong(11));
                if (!sQLiteStatementPrepare.isNull(12)) {
                    text = sQLiteStatementPrepare.getText(12);
                }
                dBHeartRateDataStat.setMetadata(text);
                dBHeartRateDataStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(13));
                dBHeartRateDataStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(14));
                dBHeartRateDataStat.setUpdated((int) sQLiteStatementPrepare.getLong(15));
                arrayList.add(dBHeartRateDataStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer x(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select min(date) from DBHeartRateDataStatTable where ssoid = ? and date >= ?");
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

    public static /* synthetic */ Integer y(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select avg(rest_hr) from (select rest_hr from DBHeartRateDataStatTable where ssoid = ? and rest_hr != 0 order by date desc limit ?)");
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

    public static /* synthetic */ DBHeartRateDataStat z(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBHeartRateDataStatTable where ssoid = ? and date = ?");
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
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "rest_hr");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "walk_avg_hr");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_base_hr");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            DBHeartRateDataStat dBHeartRateDataStat = null;
            if (sQLiteStatementPrepare.step()) {
                DBHeartRateDataStat dBHeartRateDataStat2 = new DBHeartRateDataStat();
                dBHeartRateDataStat2.setHeartRateDataStatId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBHeartRateDataStat2.setClientDataId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBHeartRateDataStat2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBHeartRateDataStat2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBHeartRateDataStat2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBHeartRateDataStat2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBHeartRateDataStat2.setMaxHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBHeartRateDataStat2.setMinHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBHeartRateDataStat2.setAverageHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBHeartRateDataStat2.setRestHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBHeartRateDataStat2.setWalkAvgHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBHeartRateDataStat2.setSleepBaseHeartRate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBHeartRateDataStat2.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBHeartRateDataStat2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBHeartRateDataStat2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBHeartRateDataStat2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBHeartRateDataStat = dBHeartRateDataStat2;
            }
            sQLiteStatementPrepare.close();
            return dBHeartRateDataStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final DBHeartRateDataStat K(@NonNull SQLiteStatement sQLiteStatement) {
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

    public final /* synthetic */ List M(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(K(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Long N(DBHeartRateDataStat dBHeartRateDataStat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBHeartRateDataStat));
    }

    public final /* synthetic */ List O(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer P(DBHeartRateDataStat dBHeartRateDataStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBHeartRateDataStat));
    }

    public final /* synthetic */ Integer Q(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.o89
    public List<Long> a(final List<DBHeartRateDataStat> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.y89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.O(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o89
    public int b(final List<DBHeartRateDataStat> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.w89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.Q(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.o89
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.c99
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.I(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.o89
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.t89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.G(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.o89
    public List<DBHeartRateDataStat> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.z89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.E(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o89
    public List<DBHeartRateDataStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.v89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.H(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o89
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.q89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.s(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.o89
    public List<DBHeartRateDataStat> h(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBHeartRateDataStatTable where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and (sync_status = 0 or updated = 1)");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.x89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.C(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o89
    public int i(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.g99
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.x(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.o89
    public List<DBHeartRateDataStat> j(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.d99
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.A(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o89
    public int k(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.f99
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.F(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.o89
    public List<DBHeartRateDataStat> l(final int i, final int i2, final int i3, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.u89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.v(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o89
    public DBHeartRateDataStat m(final String str, final int i) {
        return (DBHeartRateDataStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.b99
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.z(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o89
    public int n(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.r89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.y(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.o89
    public int o(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.s89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h99.t(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.o89
    public Long p(final DBHeartRateDataStat dBHeartRateDataStat) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.p89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.N(dBHeartRateDataStat, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.o89
    public int q(final DBHeartRateDataStat dBHeartRateDataStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.e99
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.P(dBHeartRateDataStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.o89
    public List<DBHeartRateDataStat> r(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.a99
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.M(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }
}
