package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class d2j implements s1j {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSleepDayStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSleepDayStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSleepDayStat> d = new c();

    public class a extends EntityInsertAdapter<DBSleepDayStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSleepDayStat dBSleepDayStat) {
            if (dBSleepDayStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepDayStat.getSsoid());
            }
            if (dBSleepDayStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepDayStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSleepDayStat.getDate());
            sQLiteStatement.mo4745bindLong(4, dBSleepDayStat.getSleepInTime());
            sQLiteStatement.mo4745bindLong(5, dBSleepDayStat.getSleepOutTime());
            sQLiteStatement.mo4745bindLong(6, dBSleepDayStat.getTotalSleepTime());
            sQLiteStatement.mo4745bindLong(7, dBSleepDayStat.getTotalDeepSleepTime());
            sQLiteStatement.mo4745bindLong(8, dBSleepDayStat.getTotalLightlySleepTime());
            sQLiteStatement.mo4745bindLong(9, dBSleepDayStat.getTotalREMSleepTime());
            sQLiteStatement.mo4745bindLong(10, dBSleepDayStat.getTotalWakeTime());
            sQLiteStatement.mo4745bindLong(11, dBSleepDayStat.getWakeCount());
            sQLiteStatement.mo4745bindLong(12, dBSleepDayStat.getCalibrated() ? 1L : 0L);
            sQLiteStatement.mo4745bindLong(13, dBSleepDayStat.getScore());
            if (dBSleepDayStat.getSleepMainData() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBSleepDayStat.getSleepMainData());
            }
            if (dBSleepDayStat.getSleepDayFrgDataList() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBSleepDayStat.getSleepDayFrgDataList());
            }
            sQLiteStatement.mo4745bindLong(16, dBSleepDayStat.getDataVersion());
            sQLiteStatement.mo4745bindLong(17, dBSleepDayStat.getSource());
            sQLiteStatement.mo4745bindLong(18, dBSleepDayStat.getStandardTime());
            sQLiteStatement.mo4745bindLong(19, dBSleepDayStat.getRestInTime());
            sQLiteStatement.mo4745bindLong(20, dBSleepDayStat.getRestOutTime());
            sQLiteStatement.mo4745bindLong(21, dBSleepDayStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(22, dBSleepDayStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(23, dBSleepDayStat.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSleepDayStat` (`ssoid`,`device_unique_id`,`date`,`sleep_in_timestamp`,`sleep_out_timestamp`,`total_sleep_time`,`total_deep_sleep_time`,`total_lightly_sleep_time`,`total_rem_time`,`total_wake_up_time`,`wake_count`,`calibrated`,`sleep_score`,`sleep_main_data`,`sleep_frg_data`,`data_version`,`source`,`standard_time`,`rest_in_timestamp`,`rest_out_timestamp`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSleepDayStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSleepDayStat dBSleepDayStat) {
            if (dBSleepDayStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepDayStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBSleepDayStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSleepDayStat` WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSleepDayStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBSleepDayStat dBSleepDayStat) {
            if (dBSleepDayStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepDayStat.getSsoid());
            }
            if (dBSleepDayStat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepDayStat.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSleepDayStat.getDate());
            sQLiteStatement.mo4745bindLong(4, dBSleepDayStat.getSleepInTime());
            sQLiteStatement.mo4745bindLong(5, dBSleepDayStat.getSleepOutTime());
            sQLiteStatement.mo4745bindLong(6, dBSleepDayStat.getTotalSleepTime());
            sQLiteStatement.mo4745bindLong(7, dBSleepDayStat.getTotalDeepSleepTime());
            sQLiteStatement.mo4745bindLong(8, dBSleepDayStat.getTotalLightlySleepTime());
            sQLiteStatement.mo4745bindLong(9, dBSleepDayStat.getTotalREMSleepTime());
            sQLiteStatement.mo4745bindLong(10, dBSleepDayStat.getTotalWakeTime());
            sQLiteStatement.mo4745bindLong(11, dBSleepDayStat.getWakeCount());
            sQLiteStatement.mo4745bindLong(12, dBSleepDayStat.getCalibrated() ? 1L : 0L);
            sQLiteStatement.mo4745bindLong(13, dBSleepDayStat.getScore());
            if (dBSleepDayStat.getSleepMainData() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBSleepDayStat.getSleepMainData());
            }
            if (dBSleepDayStat.getSleepDayFrgDataList() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBSleepDayStat.getSleepDayFrgDataList());
            }
            sQLiteStatement.mo4745bindLong(16, dBSleepDayStat.getDataVersion());
            sQLiteStatement.mo4745bindLong(17, dBSleepDayStat.getSource());
            sQLiteStatement.mo4745bindLong(18, dBSleepDayStat.getStandardTime());
            sQLiteStatement.mo4745bindLong(19, dBSleepDayStat.getRestInTime());
            sQLiteStatement.mo4745bindLong(20, dBSleepDayStat.getRestOutTime());
            sQLiteStatement.mo4745bindLong(21, dBSleepDayStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(22, dBSleepDayStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(23, dBSleepDayStat.getUpdated());
            if (dBSleepDayStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4747bindText(24, dBSleepDayStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(25, dBSleepDayStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSleepDayStat` SET `ssoid` = ?,`device_unique_id` = ?,`date` = ?,`sleep_in_timestamp` = ?,`sleep_out_timestamp` = ?,`total_sleep_time` = ?,`total_deep_sleep_time` = ?,`total_lightly_sleep_time` = ?,`total_rem_time` = ?,`total_wake_up_time` = ?,`wake_count` = ?,`calibrated` = ?,`sleep_score` = ?,`sleep_main_data` = ?,`sleep_frg_data` = ?,`data_version` = ?,`source` = ?,`standard_time` = ?,`rest_in_timestamp` = ?,`rest_out_timestamp` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `date` = ?";
        }
    }

    public d2j(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List e(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepDayStat where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_deep_sleep_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_lightly_sleep_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_rem_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_wake_up_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.WAKE_COUNT);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.CALIBRATED);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_score");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_MAIN_DATA);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_FRG_DATA);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.STANDARD_TIME);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.REST_IN_TIMESTAMP);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.REST_OUT_TIMESTAMP);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayList arrayList2 = arrayList;
                int i = columnIndexOrThrow2;
                int i2 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                long j = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                long j2 = sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i3 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                int i4 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                int i5 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                int i7 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10);
                int i8 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) != 0;
                int i9 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14);
                int i10 = columnIndexOrThrow15;
                int i11 = columnIndexOrThrow;
                int i12 = columnIndexOrThrow16;
                String text4 = sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10);
                int i13 = (int) sQLiteStatementPrepare.getLong(i12);
                int i14 = columnIndexOrThrow4;
                int i15 = columnIndexOrThrow17;
                int i16 = columnIndexOrThrow3;
                int i17 = (int) sQLiteStatementPrepare.getLong(i15);
                int i18 = columnIndexOrThrow18;
                int i19 = (int) sQLiteStatementPrepare.getLong(i18);
                int i20 = columnIndexOrThrow19;
                long j3 = sQLiteStatementPrepare.getLong(i20);
                int i21 = columnIndexOrThrow20;
                long j4 = sQLiteStatementPrepare.getLong(i21);
                columnIndexOrThrow20 = i21;
                int i22 = columnIndexOrThrow21;
                int i23 = columnIndexOrThrow22;
                int i24 = columnIndexOrThrow23;
                arrayList2.add(new DBSleepDayStat(text, text2, i2, j, j2, i3, i4, i5, i6, i7, i8, z, i9, text3, text4, i13, i17, i19, j3, j4, (int) sQLiteStatementPrepare.getLong(i22), sQLiteStatementPrepare.getLong(i23), (int) sQLiteStatementPrepare.getLong(i24)));
                columnIndexOrThrow = i11;
                columnIndexOrThrow15 = i10;
                columnIndexOrThrow16 = i12;
                columnIndexOrThrow19 = i20;
                columnIndexOrThrow21 = i22;
                columnIndexOrThrow22 = i23;
                columnIndexOrThrow23 = i24;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i16;
                columnIndexOrThrow17 = i15;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow18 = i18;
                columnIndexOrThrow4 = i14;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer h(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSleepDayStat where ssoid = ?");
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

    public static /* synthetic */ List i(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepDayStat where ssoid = ? and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_deep_sleep_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_lightly_sleep_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_rem_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_wake_up_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.WAKE_COUNT);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.CALIBRATED);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_score");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_MAIN_DATA);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_FRG_DATA);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.STANDARD_TIME);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.REST_IN_TIMESTAMP);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.REST_OUT_TIMESTAMP);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayList arrayList2 = arrayList;
                int i5 = columnIndexOrThrow2;
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                long j2 = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                long j3 = sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i7 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                int i8 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                int i9 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                int i10 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                int i11 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10);
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) != 0;
                int i13 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14);
                int i14 = columnIndexOrThrow15;
                int i15 = columnIndexOrThrow;
                String text4 = sQLiteStatementPrepare.isNull(i14) ? null : sQLiteStatementPrepare.getText(i14);
                int i16 = columnIndexOrThrow16;
                int i17 = (int) sQLiteStatementPrepare.getLong(i16);
                int i18 = columnIndexOrThrow17;
                int i19 = columnIndexOrThrow3;
                int i20 = columnIndexOrThrow4;
                int i21 = (int) sQLiteStatementPrepare.getLong(i18);
                int i22 = columnIndexOrThrow18;
                int i23 = (int) sQLiteStatementPrepare.getLong(i22);
                int i24 = columnIndexOrThrow19;
                long j4 = sQLiteStatementPrepare.getLong(i24);
                int i25 = columnIndexOrThrow20;
                long j5 = sQLiteStatementPrepare.getLong(i25);
                columnIndexOrThrow20 = i25;
                int i26 = columnIndexOrThrow21;
                int i27 = columnIndexOrThrow22;
                int i28 = columnIndexOrThrow23;
                arrayList2.add(new DBSleepDayStat(text, text2, i6, j2, j3, i7, i8, i9, i10, i11, i12, z, i13, text3, text4, i17, i21, i23, j4, j5, (int) sQLiteStatementPrepare.getLong(i26), sQLiteStatementPrepare.getLong(i27), (int) sQLiteStatementPrepare.getLong(i28)));
                columnIndexOrThrow4 = i20;
                columnIndexOrThrow17 = i18;
                columnIndexOrThrow18 = i22;
                columnIndexOrThrow3 = i19;
                columnIndexOrThrow16 = i16;
                arrayList = arrayList2;
                columnIndexOrThrow19 = i24;
                columnIndexOrThrow21 = i26;
                columnIndexOrThrow22 = i27;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow23 = i28;
                columnIndexOrThrow = i15;
                columnIndexOrThrow15 = i14;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long k(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSleepDayStat where ssoid = ?");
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

    public static /* synthetic */ List o(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, device_unique_id, date, sleep_in_timestamp, sleep_out_timestamp, total_sleep_time, total_deep_sleep_time, total_lightly_sleep_time, total_rem_time, total_wake_up_time, sleep_score, wake_count, calibrated, sync_status, updated, modified_timestamp, sleep_main_data, sleep_frg_data, data_version, source, standard_time, rest_in_timestamp, rest_out_timestamp from DBSleepDayStat where ssoid = ? and (sync_status = 0 or updated = 1) and total_wake_up_time >= 0 and total_sleep_time <= 1440 and sleep_in_timestamp >= 1546272000000 and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
        int i5 = 1;
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int i6 = 3;
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            int i7 = 4;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            int i8 = 5;
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            int i9 = 6;
            sQLiteStatementPrepare.mo4745bindLong(6, i4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0);
                String text2 = sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5);
                int i10 = (int) sQLiteStatementPrepare.getLong(2);
                long j2 = sQLiteStatementPrepare.getLong(i6);
                long j3 = sQLiteStatementPrepare.getLong(i7);
                int i11 = (int) sQLiteStatementPrepare.getLong(i8);
                int i12 = (int) sQLiteStatementPrepare.getLong(i9);
                int i13 = (int) sQLiteStatementPrepare.getLong(7);
                int i14 = (int) sQLiteStatementPrepare.getLong(8);
                int i15 = (int) sQLiteStatementPrepare.getLong(9);
                int i16 = (int) sQLiteStatementPrepare.getLong(10);
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new DBSleepDayStat(text, text2, i10, j2, j3, i11, i12, i13, i14, i15, (int) sQLiteStatementPrepare.getLong(11), ((int) sQLiteStatementPrepare.getLong(12)) != 0, i16, sQLiteStatementPrepare.isNull(16) ? null : sQLiteStatementPrepare.getText(16), sQLiteStatementPrepare.isNull(17) ? null : sQLiteStatementPrepare.getText(17), (int) sQLiteStatementPrepare.getLong(18), (int) sQLiteStatementPrepare.getLong(19), (int) sQLiteStatementPrepare.getLong(20), sQLiteStatementPrepare.getLong(21), sQLiteStatementPrepare.getLong(22), (int) sQLiteStatementPrepare.getLong(13), sQLiteStatementPrepare.getLong(15), (int) sQLiteStatementPrepare.getLong(14)));
                arrayList = arrayList2;
                i5 = 1;
                i6 = 3;
                i7 = 4;
                i8 = 5;
                i9 = 6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List q(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepDayStat where ssoid = ? and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_deep_sleep_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_lightly_sleep_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_rem_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_wake_up_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.WAKE_COUNT);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.CALIBRATED);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_score");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_MAIN_DATA);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_FRG_DATA);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.STANDARD_TIME);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.REST_IN_TIMESTAMP);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.REST_OUT_TIMESTAMP);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayList arrayList2 = arrayList;
                int i4 = columnIndexOrThrow2;
                int i5 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                long j2 = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                long j3 = sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                int i7 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                int i8 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                int i9 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                int i10 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10);
                int i11 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) != 0;
                int i12 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14);
                int i13 = columnIndexOrThrow15;
                int i14 = columnIndexOrThrow;
                String text4 = sQLiteStatementPrepare.isNull(i13) ? null : sQLiteStatementPrepare.getText(i13);
                int i15 = columnIndexOrThrow16;
                int i16 = (int) sQLiteStatementPrepare.getLong(i15);
                int i17 = columnIndexOrThrow17;
                int i18 = columnIndexOrThrow3;
                int i19 = columnIndexOrThrow4;
                int i20 = (int) sQLiteStatementPrepare.getLong(i17);
                int i21 = columnIndexOrThrow18;
                int i22 = (int) sQLiteStatementPrepare.getLong(i21);
                int i23 = columnIndexOrThrow19;
                long j4 = sQLiteStatementPrepare.getLong(i23);
                int i24 = columnIndexOrThrow20;
                long j5 = sQLiteStatementPrepare.getLong(i24);
                columnIndexOrThrow20 = i24;
                int i25 = columnIndexOrThrow21;
                int i26 = columnIndexOrThrow22;
                int i27 = columnIndexOrThrow23;
                arrayList2.add(new DBSleepDayStat(text, text2, i5, j2, j3, i6, i7, i8, i9, i10, i11, z, i12, text3, text4, i16, i20, i22, j4, j5, (int) sQLiteStatementPrepare.getLong(i25), sQLiteStatementPrepare.getLong(i26), (int) sQLiteStatementPrepare.getLong(i27)));
                columnIndexOrThrow4 = i19;
                columnIndexOrThrow17 = i17;
                columnIndexOrThrow18 = i21;
                columnIndexOrThrow3 = i18;
                arrayList = arrayList2;
                columnIndexOrThrow16 = i15;
                columnIndexOrThrow19 = i23;
                columnIndexOrThrow21 = i25;
                columnIndexOrThrow22 = i26;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow23 = i27;
                columnIndexOrThrow = i14;
                columnIndexOrThrow15 = i13;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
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
            Iterator it = list.iterator();
            int i = 2;
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    sQLiteStatementPrepare.mo4746bindNull(i);
                } else {
                    sQLiteStatementPrepare.mo4745bindLong(i, r4.intValue());
                }
                i++;
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_IN_TIMESTAMP);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_OUT_TIMESTAMP);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.TOTAL_SLEEP_TIME);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_deep_sleep_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_lightly_sleep_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_rem_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_wake_up_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.WAKE_COUNT);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.CALIBRATED);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_score");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_MAIN_DATA);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.SLEEP_FRG_DATA);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_version");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "source");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.STANDARD_TIME);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.REST_IN_TIMESTAMP);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBSleepDataStatTable.REST_OUT_TIMESTAMP);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                ArrayList arrayList2 = arrayList;
                int i2 = columnIndexOrThrow2;
                int i3 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                long j = sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                long j2 = sQLiteStatementPrepare.getLong(columnIndexOrThrow5);
                int i4 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                int i5 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7);
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                int i7 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                int i8 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10);
                int i9 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11);
                boolean z = ((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12)) != 0;
                int i10 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14);
                int i11 = columnIndexOrThrow15;
                int i12 = columnIndexOrThrow;
                String text4 = sQLiteStatementPrepare.isNull(i11) ? null : sQLiteStatementPrepare.getText(i11);
                int i13 = columnIndexOrThrow16;
                int i14 = (int) sQLiteStatementPrepare.getLong(i13);
                int i15 = columnIndexOrThrow17;
                int i16 = columnIndexOrThrow3;
                int i17 = columnIndexOrThrow4;
                int i18 = (int) sQLiteStatementPrepare.getLong(i15);
                int i19 = columnIndexOrThrow18;
                int i20 = (int) sQLiteStatementPrepare.getLong(i19);
                int i21 = columnIndexOrThrow19;
                long j3 = sQLiteStatementPrepare.getLong(i21);
                int i22 = columnIndexOrThrow20;
                long j4 = sQLiteStatementPrepare.getLong(i22);
                columnIndexOrThrow20 = i22;
                int i23 = columnIndexOrThrow21;
                int i24 = columnIndexOrThrow22;
                int i25 = columnIndexOrThrow23;
                arrayList2.add(new DBSleepDayStat(text, text2, i3, j, j2, i4, i5, i6, i7, i8, i9, z, i10, text3, text4, i14, i18, i20, j3, j4, (int) sQLiteStatementPrepare.getLong(i23), sQLiteStatementPrepare.getLong(i24), (int) sQLiteStatementPrepare.getLong(i25)));
                columnIndexOrThrow4 = i17;
                columnIndexOrThrow17 = i15;
                columnIndexOrThrow18 = i19;
                columnIndexOrThrow3 = i16;
                arrayList = arrayList2;
                columnIndexOrThrow16 = i13;
                columnIndexOrThrow19 = i21;
                columnIndexOrThrow21 = i23;
                columnIndexOrThrow22 = i24;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow23 = i25;
                columnIndexOrThrow = i12;
                columnIndexOrThrow15 = i11;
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
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSleepDayStat where ssoid = ?");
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
    public static List<Class<?>> t() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.s1j
    public List<Long> a(final List<DBSleepDayStat> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.a2j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.u(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.s1j
    public int b(final List<DBSleepDayStat> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.x1j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.v(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.s1j
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.b2j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2j.k(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.s1j
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.z1j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2j.s(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.s1j
    public List<DBSleepDayStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.c2j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2j.o(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.s1j
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.v1j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2j.h(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.s1j
    public List<DBSleepDayStat> l(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBSleepDayStat where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list.size());
        sb.append(") and sync_status = 0");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.w1j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2j.r(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.s1j
    public List<DBSleepDayStat> n(final String str, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.t1j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2j.q(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.s1j
    public List<DBSleepDayStat> p(final String str, final int i, final int i2, final int i3, final int i4) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.y1j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2j.i(str, i, i2, i3, i4, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.s1j
    public List<DBSleepDayStat> query(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.u1j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d2j.e(str, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ List u(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer v(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
