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
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class lme implements yle {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBPhysicalMentalStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBPhysicalMentalStat> c = new b();

    public class a extends EntityInsertAdapter<DBPhysicalMentalStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBPhysicalMentalStat dBPhysicalMentalStat) {
            if (dBPhysicalMentalStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBPhysicalMentalStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBPhysicalMentalStat.getDate());
            if (dBPhysicalMentalStat.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBPhysicalMentalStat.getDataClient());
            }
            if (dBPhysicalMentalStat.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBPhysicalMentalStat.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(5, dBPhysicalMentalStat.getAvgHrv());
            sQLiteStatement.mo4745bindLong(6, dBPhysicalMentalStat.getMinHrv());
            sQLiteStatement.mo4745bindLong(7, dBPhysicalMentalStat.getMaxHrv());
            sQLiteStatement.mo4745bindLong(8, dBPhysicalMentalStat.getAvgStress());
            sQLiteStatement.mo4745bindLong(9, dBPhysicalMentalStat.getMinStress());
            sQLiteStatement.mo4745bindLong(10, dBPhysicalMentalStat.getMinStressTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBPhysicalMentalStat.getMaxStress());
            sQLiteStatement.mo4745bindLong(12, dBPhysicalMentalStat.getMaxStressTimestamp());
            sQLiteStatement.mo4745bindLong(13, dBPhysicalMentalStat.getStressState());
            sQLiteStatement.mo4745bindLong(14, dBPhysicalMentalStat.getBaseLineLow());
            sQLiteStatement.mo4745bindLong(15, dBPhysicalMentalStat.getBaseLineMiddle());
            sQLiteStatement.mo4745bindLong(16, dBPhysicalMentalStat.getBaseLineHigh());
            sQLiteStatement.mo4745bindLong(17, dBPhysicalMentalStat.getBaseHrv());
            sQLiteStatement.mo4745bindLong(18, dBPhysicalMentalStat.getAvgSleepHrv());
            sQLiteStatement.mo4745bindLong(19, dBPhysicalMentalStat.getMinSleepHrv());
            sQLiteStatement.mo4745bindLong(20, dBPhysicalMentalStat.getMaxSleepHrv());
            sQLiteStatement.mo4745bindLong(21, dBPhysicalMentalStat.getHrvReasonableRangeLow());
            sQLiteStatement.mo4745bindLong(22, dBPhysicalMentalStat.getHrvReasonableRangeHigh());
            sQLiteStatement.mo4745bindLong(23, dBPhysicalMentalStat.getAvgRestingHeartRate());
            sQLiteStatement.mo4745bindLong(24, dBPhysicalMentalStat.getStressReminder());
            sQLiteStatement.mo4745bindLong(25, dBPhysicalMentalStat.getDisplay());
            sQLiteStatement.mo4745bindLong(26, dBPhysicalMentalStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(27, dBPhysicalMentalStat.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBPhysicalMentalStat` (`ssoid`,`date`,`data_client`,`client_model`,`avg_hrv`,`min_hrv`,`max_hrv`,`avg_stress`,`min_stress`,`min_stress_timestamp`,`max_stress`,`max_stress_timestamp`,`stress_state`,`baseline_low`,`baseline_middle`,`baseline_high`,`base_hrv`,`avg_sleep_hrv`,`min_sleep_hrv`,`max_sleep_hrv`,`hrv_reasonable_range_low`,`hrv_reasonable_range_high`,`avg_resting_heart_rate`,`stress_reminder`,`display`,`sync_status`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBPhysicalMentalStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBPhysicalMentalStat dBPhysicalMentalStat) {
            if (dBPhysicalMentalStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBPhysicalMentalStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBPhysicalMentalStat.getDate());
            if (dBPhysicalMentalStat.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBPhysicalMentalStat.getDataClient());
            }
            if (dBPhysicalMentalStat.getClientModel() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBPhysicalMentalStat.getClientModel());
            }
            sQLiteStatement.mo4745bindLong(5, dBPhysicalMentalStat.getAvgHrv());
            sQLiteStatement.mo4745bindLong(6, dBPhysicalMentalStat.getMinHrv());
            sQLiteStatement.mo4745bindLong(7, dBPhysicalMentalStat.getMaxHrv());
            sQLiteStatement.mo4745bindLong(8, dBPhysicalMentalStat.getAvgStress());
            sQLiteStatement.mo4745bindLong(9, dBPhysicalMentalStat.getMinStress());
            sQLiteStatement.mo4745bindLong(10, dBPhysicalMentalStat.getMinStressTimestamp());
            sQLiteStatement.mo4745bindLong(11, dBPhysicalMentalStat.getMaxStress());
            sQLiteStatement.mo4745bindLong(12, dBPhysicalMentalStat.getMaxStressTimestamp());
            sQLiteStatement.mo4745bindLong(13, dBPhysicalMentalStat.getStressState());
            sQLiteStatement.mo4745bindLong(14, dBPhysicalMentalStat.getBaseLineLow());
            sQLiteStatement.mo4745bindLong(15, dBPhysicalMentalStat.getBaseLineMiddle());
            sQLiteStatement.mo4745bindLong(16, dBPhysicalMentalStat.getBaseLineHigh());
            sQLiteStatement.mo4745bindLong(17, dBPhysicalMentalStat.getBaseHrv());
            sQLiteStatement.mo4745bindLong(18, dBPhysicalMentalStat.getAvgSleepHrv());
            sQLiteStatement.mo4745bindLong(19, dBPhysicalMentalStat.getMinSleepHrv());
            sQLiteStatement.mo4745bindLong(20, dBPhysicalMentalStat.getMaxSleepHrv());
            sQLiteStatement.mo4745bindLong(21, dBPhysicalMentalStat.getHrvReasonableRangeLow());
            sQLiteStatement.mo4745bindLong(22, dBPhysicalMentalStat.getHrvReasonableRangeHigh());
            sQLiteStatement.mo4745bindLong(23, dBPhysicalMentalStat.getAvgRestingHeartRate());
            sQLiteStatement.mo4745bindLong(24, dBPhysicalMentalStat.getStressReminder());
            sQLiteStatement.mo4745bindLong(25, dBPhysicalMentalStat.getDisplay());
            sQLiteStatement.mo4745bindLong(26, dBPhysicalMentalStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(27, dBPhysicalMentalStat.getModifiedTimestamp());
            if (dBPhysicalMentalStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(28);
            } else {
                sQLiteStatement.mo4747bindText(28, dBPhysicalMentalStat.getSsoid());
            }
            if (dBPhysicalMentalStat.getDataClient() == null) {
                sQLiteStatement.mo4746bindNull(29);
            } else {
                sQLiteStatement.mo4747bindText(29, dBPhysicalMentalStat.getDataClient());
            }
            sQLiteStatement.mo4745bindLong(30, dBPhysicalMentalStat.getDate());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBPhysicalMentalStat` SET `ssoid` = ?,`date` = ?,`data_client` = ?,`client_model` = ?,`avg_hrv` = ?,`min_hrv` = ?,`max_hrv` = ?,`avg_stress` = ?,`min_stress` = ?,`min_stress_timestamp` = ?,`max_stress` = ?,`max_stress_timestamp` = ?,`stress_state` = ?,`baseline_low` = ?,`baseline_middle` = ?,`baseline_high` = ?,`base_hrv` = ?,`avg_sleep_hrv` = ?,`min_sleep_hrv` = ?,`max_sleep_hrv` = ?,`hrv_reasonable_range_low` = ?,`hrv_reasonable_range_high` = ?,`avg_resting_heart_rate` = ?,`stress_reminder` = ?,`display` = ?,`sync_status` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `data_client` = ? AND `date` = ?";
        }
    }

    public lme(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List m(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, data_client, client_model, date, avg_hrv, min_hrv, max_hrv, avg_stress, min_stress, min_stress_timestamp, max_stress, max_stress_timestamp, stress_state, baseline_low, baseline_middle, baseline_high, base_hrv, avg_sleep_hrv, min_sleep_hrv, max_sleep_hrv, hrv_reasonable_range_low,hrv_reasonable_range_high, avg_resting_heart_rate, stress_reminder, display, sync_status, modified_timestamp from DBPhysicalMentalStat where ssoid = ? and sync_status = 0 and stress_state > 0 and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new DBPhysicalMentalStat(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), (int) sQLiteStatementPrepare.getLong(i6), sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5), sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2), (int) sQLiteStatementPrepare.getLong(i7), (int) sQLiteStatementPrepare.getLong(i8), (int) sQLiteStatementPrepare.getLong(i9), (int) sQLiteStatementPrepare.getLong(7), (int) sQLiteStatementPrepare.getLong(8), sQLiteStatementPrepare.getLong(9), (int) sQLiteStatementPrepare.getLong(10), sQLiteStatementPrepare.getLong(11), (int) sQLiteStatementPrepare.getLong(12), (int) sQLiteStatementPrepare.getLong(13), (int) sQLiteStatementPrepare.getLong(14), (int) sQLiteStatementPrepare.getLong(15), (int) sQLiteStatementPrepare.getLong(16), (int) sQLiteStatementPrepare.getLong(17), (int) sQLiteStatementPrepare.getLong(18), (int) sQLiteStatementPrepare.getLong(19), (int) sQLiteStatementPrepare.getLong(20), (int) sQLiteStatementPrepare.getLong(21), (int) sQLiteStatementPrepare.getLong(22), (int) sQLiteStatementPrepare.getLong(23), (int) sQLiteStatementPrepare.getLong(24), (int) sQLiteStatementPrepare.getLong(25), sQLiteStatementPrepare.getLong(26)));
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

    public static /* synthetic */ List n(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        String text;
        ArrayList arrayList;
        int i5;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysicalMentalStat where ssoid = ? and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_HRV);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_STRESS);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_STRESS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_STRESS_TIMESTAMP);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MAX_STRESS);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_stress_timestamp");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_state");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_LOW);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_MIDDLE);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_HIGH);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASE_HRV);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_SLEEP_HRV);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_SLEEP_HRV);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MAX_SLEEP_HRV);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_RESTING_HEART_RATE);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.STRESS_REMINDER);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList2 = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    text = null;
                    i5 = columnIndexOrThrow14;
                    arrayList = arrayList2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                    arrayList = arrayList2;
                    i5 = columnIndexOrThrow14;
                }
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i7 = columnIndexOrThrow2;
                int i8 = columnIndexOrThrow3;
                int i9 = columnIndexOrThrow5;
                int i10 = i5;
                int i11 = columnIndexOrThrow4;
                int i12 = columnIndexOrThrow15;
                int i13 = columnIndexOrThrow16;
                int i14 = columnIndexOrThrow17;
                int i15 = columnIndexOrThrow18;
                int i16 = columnIndexOrThrow19;
                int i17 = columnIndexOrThrow20;
                int i18 = columnIndexOrThrow21;
                int i19 = columnIndexOrThrow22;
                int i20 = columnIndexOrThrow23;
                int i21 = columnIndexOrThrow24;
                int i22 = columnIndexOrThrow25;
                int i23 = columnIndexOrThrow26;
                int i24 = columnIndexOrThrow27;
                ArrayList arrayList3 = arrayList;
                arrayList3.add(new DBPhysicalMentalStat(text, i6, text2, sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(i10), (int) sQLiteStatementPrepare.getLong(i12), (int) sQLiteStatementPrepare.getLong(i13), (int) sQLiteStatementPrepare.getLong(i14), (int) sQLiteStatementPrepare.getLong(i15), (int) sQLiteStatementPrepare.getLong(i16), (int) sQLiteStatementPrepare.getLong(i17), (int) sQLiteStatementPrepare.getLong(i18), (int) sQLiteStatementPrepare.getLong(i19), (int) sQLiteStatementPrepare.getLong(i20), (int) sQLiteStatementPrepare.getLong(i21), (int) sQLiteStatementPrepare.getLong(i22), (int) sQLiteStatementPrepare.getLong(i23), sQLiteStatementPrepare.getLong(i24)));
                columnIndexOrThrow14 = i10;
                columnIndexOrThrow15 = i12;
                columnIndexOrThrow16 = i13;
                columnIndexOrThrow17 = i14;
                columnIndexOrThrow18 = i15;
                columnIndexOrThrow19 = i16;
                columnIndexOrThrow27 = i24;
                columnIndexOrThrow2 = i7;
                columnIndexOrThrow20 = i17;
                columnIndexOrThrow21 = i18;
                columnIndexOrThrow22 = i19;
                columnIndexOrThrow23 = i20;
                columnIndexOrThrow24 = i21;
                columnIndexOrThrow25 = i22;
                columnIndexOrThrow5 = i9;
                columnIndexOrThrow26 = i23;
                arrayList2 = arrayList3;
                columnIndexOrThrow4 = i11;
                columnIndexOrThrow3 = i8;
            }
            ArrayList arrayList4 = arrayList2;
            sQLiteStatementPrepare.close();
            return arrayList4;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long o(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBPhysicalMentalStat where ssoid = ?");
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

    public static /* synthetic */ List r(String str, int i, SQLiteConnection sQLiteConnection) {
        String text;
        ArrayList arrayList;
        int i2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysicalMentalStat where ssoid = ? and date = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_HRV);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_STRESS);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_STRESS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_STRESS_TIMESTAMP);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MAX_STRESS);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_stress_timestamp");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_state");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_LOW);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_MIDDLE);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_HIGH);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASE_HRV);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_SLEEP_HRV);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_SLEEP_HRV);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MAX_SLEEP_HRV);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_RESTING_HEART_RATE);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.STRESS_REMINDER);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList2 = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    text = null;
                    i2 = columnIndexOrThrow14;
                    arrayList = arrayList2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                    arrayList = arrayList2;
                    i2 = columnIndexOrThrow14;
                }
                int i3 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                int i6 = columnIndexOrThrow5;
                int i7 = i2;
                int i8 = columnIndexOrThrow4;
                int i9 = columnIndexOrThrow15;
                int i10 = columnIndexOrThrow16;
                int i11 = columnIndexOrThrow17;
                int i12 = columnIndexOrThrow18;
                int i13 = columnIndexOrThrow19;
                int i14 = columnIndexOrThrow20;
                int i15 = columnIndexOrThrow21;
                int i16 = columnIndexOrThrow22;
                int i17 = columnIndexOrThrow23;
                int i18 = columnIndexOrThrow24;
                int i19 = columnIndexOrThrow25;
                int i20 = columnIndexOrThrow26;
                int i21 = columnIndexOrThrow27;
                ArrayList arrayList3 = arrayList;
                arrayList3.add(new DBPhysicalMentalStat(text, i3, text2, sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(i7), (int) sQLiteStatementPrepare.getLong(i9), (int) sQLiteStatementPrepare.getLong(i10), (int) sQLiteStatementPrepare.getLong(i11), (int) sQLiteStatementPrepare.getLong(i12), (int) sQLiteStatementPrepare.getLong(i13), (int) sQLiteStatementPrepare.getLong(i14), (int) sQLiteStatementPrepare.getLong(i15), (int) sQLiteStatementPrepare.getLong(i16), (int) sQLiteStatementPrepare.getLong(i17), (int) sQLiteStatementPrepare.getLong(i18), (int) sQLiteStatementPrepare.getLong(i19), (int) sQLiteStatementPrepare.getLong(i20), sQLiteStatementPrepare.getLong(i21)));
                columnIndexOrThrow14 = i7;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow27 = i21;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow19 = i13;
                columnIndexOrThrow20 = i14;
                columnIndexOrThrow21 = i15;
                columnIndexOrThrow22 = i16;
                columnIndexOrThrow23 = i17;
                columnIndexOrThrow24 = i18;
                columnIndexOrThrow25 = i19;
                columnIndexOrThrow5 = i6;
                columnIndexOrThrow26 = i20;
                arrayList2 = arrayList3;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow3 = i5;
            }
            ArrayList arrayList4 = arrayList2;
            sQLiteStatementPrepare.close();
            return arrayList4;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List t(String str, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        String text;
        ArrayList arrayList;
        int i4;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysicalMentalStat where ssoid = ? and stress_state > 0 and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_HRV);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_STRESS);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_STRESS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_STRESS_TIMESTAMP);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MAX_STRESS);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_stress_timestamp");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_state");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_LOW);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_MIDDLE);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_HIGH);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASE_HRV);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_SLEEP_HRV);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_SLEEP_HRV);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MAX_SLEEP_HRV);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_RESTING_HEART_RATE);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.STRESS_REMINDER);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList2 = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    text = null;
                    i4 = columnIndexOrThrow14;
                    arrayList = arrayList2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                    arrayList = arrayList2;
                    i4 = columnIndexOrThrow14;
                }
                int i5 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                int i8 = columnIndexOrThrow5;
                int i9 = i4;
                int i10 = columnIndexOrThrow4;
                int i11 = columnIndexOrThrow15;
                int i12 = columnIndexOrThrow16;
                int i13 = columnIndexOrThrow17;
                int i14 = columnIndexOrThrow18;
                int i15 = columnIndexOrThrow19;
                int i16 = columnIndexOrThrow20;
                int i17 = columnIndexOrThrow21;
                int i18 = columnIndexOrThrow22;
                int i19 = columnIndexOrThrow23;
                int i20 = columnIndexOrThrow24;
                int i21 = columnIndexOrThrow25;
                int i22 = columnIndexOrThrow26;
                int i23 = columnIndexOrThrow27;
                ArrayList arrayList3 = arrayList;
                arrayList3.add(new DBPhysicalMentalStat(text, i5, text2, sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(i9), (int) sQLiteStatementPrepare.getLong(i11), (int) sQLiteStatementPrepare.getLong(i12), (int) sQLiteStatementPrepare.getLong(i13), (int) sQLiteStatementPrepare.getLong(i14), (int) sQLiteStatementPrepare.getLong(i15), (int) sQLiteStatementPrepare.getLong(i16), (int) sQLiteStatementPrepare.getLong(i17), (int) sQLiteStatementPrepare.getLong(i18), (int) sQLiteStatementPrepare.getLong(i19), (int) sQLiteStatementPrepare.getLong(i20), (int) sQLiteStatementPrepare.getLong(i21), (int) sQLiteStatementPrepare.getLong(i22), sQLiteStatementPrepare.getLong(i23)));
                columnIndexOrThrow14 = i9;
                columnIndexOrThrow15 = i11;
                columnIndexOrThrow16 = i12;
                columnIndexOrThrow17 = i13;
                columnIndexOrThrow18 = i14;
                columnIndexOrThrow27 = i23;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow19 = i15;
                columnIndexOrThrow20 = i16;
                columnIndexOrThrow21 = i17;
                columnIndexOrThrow22 = i18;
                columnIndexOrThrow23 = i19;
                columnIndexOrThrow24 = i20;
                columnIndexOrThrow25 = i21;
                columnIndexOrThrow5 = i8;
                columnIndexOrThrow26 = i22;
                arrayList2 = arrayList3;
                columnIndexOrThrow4 = i10;
                columnIndexOrThrow3 = i7;
            }
            ArrayList arrayList4 = arrayList2;
            sQLiteStatementPrepare.close();
            return arrayList4;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer u(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBPhysicalMentalStat where ssoid = ?");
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

    public static /* synthetic */ List v(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        String text;
        ArrayList arrayList;
        int i5;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBPhysicalMentalStat where ssoid = ? and stress_state > 0 and date between ? and ? order by  case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_HRV);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_STRESS);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_STRESS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_STRESS_TIMESTAMP);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MAX_STRESS);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_stress_timestamp");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_state");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_LOW);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_MIDDLE);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_HIGH);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASE_HRV);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_SLEEP_HRV);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_SLEEP_HRV);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MAX_SLEEP_HRV);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_RESTING_HEART_RATE);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.STRESS_REMINDER);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList2 = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    text = null;
                    i5 = columnIndexOrThrow14;
                    arrayList = arrayList2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                    arrayList = arrayList2;
                    i5 = columnIndexOrThrow14;
                }
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i7 = columnIndexOrThrow2;
                int i8 = columnIndexOrThrow3;
                int i9 = columnIndexOrThrow5;
                int i10 = i5;
                int i11 = columnIndexOrThrow4;
                int i12 = columnIndexOrThrow15;
                int i13 = columnIndexOrThrow16;
                int i14 = columnIndexOrThrow17;
                int i15 = columnIndexOrThrow18;
                int i16 = columnIndexOrThrow19;
                int i17 = columnIndexOrThrow20;
                int i18 = columnIndexOrThrow21;
                int i19 = columnIndexOrThrow22;
                int i20 = columnIndexOrThrow23;
                int i21 = columnIndexOrThrow24;
                int i22 = columnIndexOrThrow25;
                int i23 = columnIndexOrThrow26;
                int i24 = columnIndexOrThrow27;
                ArrayList arrayList3 = arrayList;
                arrayList3.add(new DBPhysicalMentalStat(text, i6, text2, sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(i10), (int) sQLiteStatementPrepare.getLong(i12), (int) sQLiteStatementPrepare.getLong(i13), (int) sQLiteStatementPrepare.getLong(i14), (int) sQLiteStatementPrepare.getLong(i15), (int) sQLiteStatementPrepare.getLong(i16), (int) sQLiteStatementPrepare.getLong(i17), (int) sQLiteStatementPrepare.getLong(i18), (int) sQLiteStatementPrepare.getLong(i19), (int) sQLiteStatementPrepare.getLong(i20), (int) sQLiteStatementPrepare.getLong(i21), (int) sQLiteStatementPrepare.getLong(i22), (int) sQLiteStatementPrepare.getLong(i23), sQLiteStatementPrepare.getLong(i24)));
                columnIndexOrThrow14 = i10;
                columnIndexOrThrow15 = i12;
                columnIndexOrThrow16 = i13;
                columnIndexOrThrow17 = i14;
                columnIndexOrThrow18 = i15;
                columnIndexOrThrow19 = i16;
                columnIndexOrThrow27 = i24;
                columnIndexOrThrow2 = i7;
                columnIndexOrThrow20 = i17;
                columnIndexOrThrow21 = i18;
                columnIndexOrThrow22 = i19;
                columnIndexOrThrow23 = i20;
                columnIndexOrThrow24 = i21;
                columnIndexOrThrow25 = i22;
                columnIndexOrThrow5 = i9;
                columnIndexOrThrow26 = i23;
                arrayList2 = arrayList3;
                columnIndexOrThrow4 = i11;
                columnIndexOrThrow3 = i8;
            }
            ArrayList arrayList4 = arrayList2;
            sQLiteStatementPrepare.close();
            return arrayList4;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List w(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        String text;
        ArrayList arrayList;
        int i;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            Iterator it = list.iterator();
            int i2 = 2;
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    sQLiteStatementPrepare.mo4746bindNull(i2);
                } else {
                    sQLiteStatementPrepare.mo4745bindLong(i2, r3.intValue());
                }
                i2++;
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_client");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "client_model");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_HRV);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_STRESS);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_STRESS);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_STRESS_TIMESTAMP);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MAX_STRESS);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_stress_timestamp");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "stress_state");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_LOW);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_MIDDLE);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASELINE_HIGH);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.BASE_HRV);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_SLEEP_HRV);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MIN_SLEEP_HRV);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.MAX_SLEEP_HRV);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.AVG_RESTING_HEART_RATE);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBPhysicalMentalStat.STRESS_REMINDER);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "display");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList2 = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    text = null;
                    i = columnIndexOrThrow14;
                    arrayList = arrayList2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                    arrayList = arrayList2;
                    i = columnIndexOrThrow14;
                }
                int i3 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2);
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                int i6 = columnIndexOrThrow5;
                int i7 = i;
                int i8 = columnIndexOrThrow4;
                int i9 = columnIndexOrThrow15;
                int i10 = columnIndexOrThrow16;
                int i11 = columnIndexOrThrow17;
                int i12 = columnIndexOrThrow18;
                int i13 = columnIndexOrThrow19;
                int i14 = columnIndexOrThrow20;
                int i15 = columnIndexOrThrow21;
                int i16 = columnIndexOrThrow22;
                int i17 = columnIndexOrThrow23;
                int i18 = columnIndexOrThrow24;
                int i19 = columnIndexOrThrow25;
                int i20 = columnIndexOrThrow26;
                int i21 = columnIndexOrThrow27;
                ArrayList arrayList3 = arrayList;
                arrayList3.add(new DBPhysicalMentalStat(text, i3, text2, sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9), sQLiteStatementPrepare.getLong(columnIndexOrThrow10), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11), sQLiteStatementPrepare.getLong(columnIndexOrThrow12), (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13), (int) sQLiteStatementPrepare.getLong(i7), (int) sQLiteStatementPrepare.getLong(i9), (int) sQLiteStatementPrepare.getLong(i10), (int) sQLiteStatementPrepare.getLong(i11), (int) sQLiteStatementPrepare.getLong(i12), (int) sQLiteStatementPrepare.getLong(i13), (int) sQLiteStatementPrepare.getLong(i14), (int) sQLiteStatementPrepare.getLong(i15), (int) sQLiteStatementPrepare.getLong(i16), (int) sQLiteStatementPrepare.getLong(i17), (int) sQLiteStatementPrepare.getLong(i18), (int) sQLiteStatementPrepare.getLong(i19), (int) sQLiteStatementPrepare.getLong(i20), sQLiteStatementPrepare.getLong(i21)));
                columnIndexOrThrow14 = i7;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow27 = i21;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow19 = i13;
                columnIndexOrThrow20 = i14;
                columnIndexOrThrow21 = i15;
                columnIndexOrThrow22 = i16;
                columnIndexOrThrow23 = i17;
                columnIndexOrThrow24 = i18;
                columnIndexOrThrow25 = i19;
                columnIndexOrThrow5 = i6;
                columnIndexOrThrow26 = i20;
                arrayList2 = arrayList3;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow3 = i5;
            }
            ArrayList arrayList4 = arrayList2;
            sQLiteStatementPrepare.close();
            return arrayList4;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBPhysicalMentalStat x(int i, String str, long j, long j2, String str2, SQLiteConnection sQLiteConnection) {
        DBPhysicalMentalStat dBPhysicalMentalStat;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select ssoid, ? as date, data_client, client_model, avg(case when value > 0 then value end) as avg_hrv, min(case when value > 0 then value end) as min_hrv, max(value) as max_hrv, max(case stress when (select min(case when stress > 0 then stress end) from DBPhysicalMentalStatus where ssoid = ? and start_timestamp between ? and ? and display = 1) then start_timestamp end) as min_stress_timestamp, max(case stress when (select max(stress) from DBPhysicalMentalStatus where ssoid = ? and start_timestamp between ? and ? and display = 1) then start_timestamp end) as max_stress_timestamp, avg(case when stress > 0 then stress end) as avg_stress, min(case when stress > 0 then stress end) as min_stress, max(stress) as max_stress, count(case when stress_state = 1 then stress_state end) as stress_reminder, stress_state, 0 as baseline_low, 0 as baseline_middle, 0 as baseline_high, 0 as base_hrv, 0 as avg_sleep_hrv, 0 as min_sleep_hrv, 0 as max_sleep_hrv, 0 as hrv_reasonable_range_low, 0 as hrv_reasonable_range_high, 0 as avg_resting_heart_rate, display, sync_status, 0 as modified_timestamp from DBPhysicalMentalStatus where ssoid = ? and start_timestamp between ? and ? and display = 1 group by ? order by start_timestamp desc limit 1");
        try {
            sQLiteStatementPrepare.mo4745bindLong(1, i);
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                sQLiteStatementPrepare.mo4747bindText(5, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(6, j);
            sQLiteStatementPrepare.mo4745bindLong(7, j2);
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(8);
            } else {
                sQLiteStatementPrepare.mo4747bindText(8, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(9, j);
            sQLiteStatementPrepare.mo4745bindLong(10, j2);
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(11);
            } else {
                sQLiteStatementPrepare.mo4747bindText(11, str2);
            }
            if (sQLiteStatementPrepare.step()) {
                dBPhysicalMentalStat = new DBPhysicalMentalStat(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0), (int) sQLiteStatementPrepare.getLong(1), sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2), sQLiteStatementPrepare.isNull(3) ? null : sQLiteStatementPrepare.getText(3), (int) sQLiteStatementPrepare.getLong(4), (int) sQLiteStatementPrepare.getLong(5), (int) sQLiteStatementPrepare.getLong(6), (int) sQLiteStatementPrepare.getLong(9), (int) sQLiteStatementPrepare.getLong(10), sQLiteStatementPrepare.getLong(7), (int) sQLiteStatementPrepare.getLong(11), sQLiteStatementPrepare.getLong(8), (int) sQLiteStatementPrepare.getLong(13), (int) sQLiteStatementPrepare.getLong(14), (int) sQLiteStatementPrepare.getLong(15), (int) sQLiteStatementPrepare.getLong(16), (int) sQLiteStatementPrepare.getLong(17), (int) sQLiteStatementPrepare.getLong(18), (int) sQLiteStatementPrepare.getLong(19), (int) sQLiteStatementPrepare.getLong(20), (int) sQLiteStatementPrepare.getLong(21), (int) sQLiteStatementPrepare.getLong(22), (int) sQLiteStatementPrepare.getLong(23), (int) sQLiteStatementPrepare.getLong(12), (int) sQLiteStatementPrepare.getLong(24), (int) sQLiteStatementPrepare.getLong(25), sQLiteStatementPrepare.getLong(26));
            } else {
                dBPhysicalMentalStat = null;
            }
            sQLiteStatementPrepare.close();
            return dBPhysicalMentalStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> z() {
        return Collections.EMPTY_LIST;
    }

    public final /* synthetic */ List A(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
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

    public final /* synthetic */ List B(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer C(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.yle
    public List<Long> a(final List<DBPhysicalMentalStat> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.dme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.B(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yle
    public int b(final List<DBPhysicalMentalStat> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ame
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.C(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.yle
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lme.o(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.yle
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.jme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lme.u(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.yle
    public List<DBPhysicalMentalStat> e(final String str, final int i, final int i2, final int i3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.cme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lme.t(str, i, i2, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yle
    public List<DBPhysicalMentalStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.kme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lme.m(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yle
    public List<DBPhysicalMentalStat> g(final String str, final int i, final int i2, final int i3, final int i4) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.eme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lme.v(str, i, i2, i3, i4, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yle
    public List<DBPhysicalMentalStat> h(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBPhysicalMentalStat where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list.size());
        sb.append(") and sync_status = 0");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lme.w(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yle
    public List<DBPhysicalMentalStat> i(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lme.r(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yle
    public List<DBPhysicalMentalStat> j(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zle
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.A(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yle
    public List<DBPhysicalMentalStat> k(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ime
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lme.n(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.yle
    public DBPhysicalMentalStat l(final String str, final int i, final long j, final long j2, final String str2) {
        return (DBPhysicalMentalStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hme
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return lme.x(i, str, j, j2, str2, (SQLiteConnection) obj);
            }
        });
    }

    public final DBPhysicalMentalStat y(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_client");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "client_model");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.AVG_HRV);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "min_hrv");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_hrv");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.AVG_STRESS);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.MIN_STRESS);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.MIN_STRESS_TIMESTAMP);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.MAX_STRESS);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_stress_timestamp");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "stress_state");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.BASELINE_LOW);
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.BASELINE_MIDDLE);
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.BASELINE_HIGH);
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.BASE_HRV);
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.AVG_SLEEP_HRV);
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.MIN_SLEEP_HRV);
        int columnIndex20 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.MAX_SLEEP_HRV);
        int columnIndex21 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "hrv_reasonable_range_low");
        int columnIndex22 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "hrv_reasonable_range_high");
        int columnIndex23 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.AVG_RESTING_HEART_RATE);
        int columnIndex24 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBPhysicalMentalStat.STRESS_REMINDER);
        int columnIndex25 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "display");
        int columnIndex26 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex27 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        String text = null;
        String text2 = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        int i = columnIndex2 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex2);
        String text3 = (columnIndex3 == -1 || sQLiteStatement.isNull(columnIndex3)) ? null : sQLiteStatement.getText(columnIndex3);
        if (columnIndex4 != -1 && !sQLiteStatement.isNull(columnIndex4)) {
            text = sQLiteStatement.getText(columnIndex4);
        }
        return new DBPhysicalMentalStat(text2, i, text3, text, columnIndex5 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex5), columnIndex6 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex6), columnIndex7 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex7), columnIndex8 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex8), columnIndex9 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex9), columnIndex10 == -1 ? 0L : sQLiteStatement.getLong(columnIndex10), columnIndex11 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex11), columnIndex12 == -1 ? 0L : sQLiteStatement.getLong(columnIndex12), columnIndex13 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex13), columnIndex14 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex14), columnIndex15 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex15), columnIndex16 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex16), columnIndex17 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex17), columnIndex18 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex18), columnIndex19 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex19), columnIndex20 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex20), columnIndex21 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex21), columnIndex22 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex22), columnIndex23 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex23), columnIndex24 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex24), columnIndex25 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex25), columnIndex26 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex26), columnIndex27 != -1 ? sQLiteStatement.getLong(columnIndex27) : 0L);
    }
}
