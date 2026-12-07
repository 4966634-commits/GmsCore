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
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class l6j implements x5j {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBSleepIndex> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBSleepIndex> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBSleepIndex> d = new c();

    public class a extends EntityInsertAdapter<DBSleepIndex> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSleepIndex dBSleepIndex) {
            if (dBSleepIndex.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepIndex.getSsoid());
            }
            if (dBSleepIndex.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepIndex.getDeviceUniqueId());
            }
            if (dBSleepIndex.getDeviceName() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSleepIndex.getDeviceName());
            }
            sQLiteStatement.mo4745bindLong(4, dBSleepIndex.getDataTimestamp());
            if (dBSleepIndex.getAvgSleepSpo2() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4745bindLong(5, dBSleepIndex.getAvgSleepSpo2().intValue());
            }
            if (dBSleepIndex.getAvgSleepHeartRate() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4745bindLong(6, dBSleepIndex.getAvgSleepHeartRate().intValue());
            }
            if (dBSleepIndex.getSleepHeartRateRangeLow() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4745bindLong(7, dBSleepIndex.getSleepHeartRateRangeLow().intValue());
            }
            if (dBSleepIndex.getSleepHeartRateRangeHigh() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4745bindLong(8, dBSleepIndex.getSleepHeartRateRangeHigh().intValue());
            }
            if (dBSleepIndex.getAvgSleepBreathRangeLow() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4745bindLong(9, dBSleepIndex.getAvgSleepBreathRangeLow().intValue());
            }
            if (dBSleepIndex.getAvgSleepBreathRangeHigh() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4745bindLong(10, dBSleepIndex.getAvgSleepBreathRangeHigh().intValue());
            }
            sQLiteStatement.mo4745bindLong(11, dBSleepIndex.getHasHeartRateWarning());
            if (dBSleepIndex.getHeartRateWarningLabel() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBSleepIndex.getHeartRateWarningLabel());
            }
            if (dBSleepIndex.getSleepBedTimeDataList() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBSleepIndex.getSleepBedTimeDataList());
            }
            if (dBSleepIndex.getBasalHrv() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4745bindLong(14, dBSleepIndex.getBasalHrv().intValue());
            }
            if (dBSleepIndex.getHrvReasonableRangeLow() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4745bindLong(15, dBSleepIndex.getHrvReasonableRangeLow().intValue());
            }
            if (dBSleepIndex.getHrvReasonableRangeHigh() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4745bindLong(16, dBSleepIndex.getHrvReasonableRangeHigh().intValue());
            }
            if (dBSleepIndex.getMinHrv() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4745bindLong(17, dBSleepIndex.getMinHrv().intValue());
            }
            if (dBSleepIndex.getMaxHrv() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4745bindLong(18, dBSleepIndex.getMaxHrv().intValue());
            }
            if (dBSleepIndex.getBasalBreathe() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4745bindLong(19, dBSleepIndex.getBasalBreathe().intValue());
            }
            if (dBSleepIndex.getBreatheReasonableRangeLow() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4745bindLong(20, dBSleepIndex.getBreatheReasonableRangeLow().intValue());
            }
            if (dBSleepIndex.getBreatheReasonableRangeHigh() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4745bindLong(21, dBSleepIndex.getBreatheReasonableRangeHigh().intValue());
            }
            if (dBSleepIndex.getHeartRateReasonableRangeLow() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4745bindLong(22, dBSleepIndex.getHeartRateReasonableRangeLow().intValue());
            }
            if (dBSleepIndex.getHeartRateReasonableRangeHigh() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4745bindLong(23, dBSleepIndex.getHeartRateReasonableRangeHigh().intValue());
            }
            if (dBSleepIndex.getSleepRecoveryRate() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4745bindLong(24, dBSleepIndex.getSleepRecoveryRate().intValue());
            }
            if (dBSleepIndex.getSleepRecoveryDiffValue() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4745bindLong(25, dBSleepIndex.getSleepRecoveryDiffValue().intValue());
            }
            sQLiteStatement.mo4745bindLong(26, dBSleepIndex.getSyncStatus());
            sQLiteStatement.mo4745bindLong(27, dBSleepIndex.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(28, dBSleepIndex.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBSleepIndex` (`ssoid`,`device_unique_id`,`device_name`,`data_created_timestamp`,`avg_sleep_spo2`,`avg_sleep_heart_rate`,`sleep_heart_rate_range_low`,`sleep_heart_rate_range_high`,`avg_sleep_breath_range_low`,`avg_sleep_breath_range_high`,`has_heart_rate_warning`,`heart_rate_warning_label`,`sleep_bed_time_data`,`basal_hrv`,`hrv_reasonable_range_low`,`hrv_reasonable_range_high`,`min_hrv`,`max_hrv`,`basal_breathe`,`breathe_reasonable_range_low`,`breathe_reasonable_range_high`,`heart_rate_reasonable_range_low`,`heart_rate_reasonable_range_high`,`sleep_recovery_rate`,`sleep_recovery_diff_value`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBSleepIndex> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSleepIndex dBSleepIndex) {
            if (dBSleepIndex.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepIndex.getSsoid());
            }
            if (dBSleepIndex.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepIndex.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(3, dBSleepIndex.getDataTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBSleepIndex` WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBSleepIndex> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBSleepIndex dBSleepIndex) {
            if (dBSleepIndex.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBSleepIndex.getSsoid());
            }
            if (dBSleepIndex.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBSleepIndex.getDeviceUniqueId());
            }
            if (dBSleepIndex.getDeviceName() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBSleepIndex.getDeviceName());
            }
            sQLiteStatement.mo4745bindLong(4, dBSleepIndex.getDataTimestamp());
            if (dBSleepIndex.getAvgSleepSpo2() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4745bindLong(5, dBSleepIndex.getAvgSleepSpo2().intValue());
            }
            if (dBSleepIndex.getAvgSleepHeartRate() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4745bindLong(6, dBSleepIndex.getAvgSleepHeartRate().intValue());
            }
            if (dBSleepIndex.getSleepHeartRateRangeLow() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4745bindLong(7, dBSleepIndex.getSleepHeartRateRangeLow().intValue());
            }
            if (dBSleepIndex.getSleepHeartRateRangeHigh() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4745bindLong(8, dBSleepIndex.getSleepHeartRateRangeHigh().intValue());
            }
            if (dBSleepIndex.getAvgSleepBreathRangeLow() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4745bindLong(9, dBSleepIndex.getAvgSleepBreathRangeLow().intValue());
            }
            if (dBSleepIndex.getAvgSleepBreathRangeHigh() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4745bindLong(10, dBSleepIndex.getAvgSleepBreathRangeHigh().intValue());
            }
            sQLiteStatement.mo4745bindLong(11, dBSleepIndex.getHasHeartRateWarning());
            if (dBSleepIndex.getHeartRateWarningLabel() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBSleepIndex.getHeartRateWarningLabel());
            }
            if (dBSleepIndex.getSleepBedTimeDataList() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBSleepIndex.getSleepBedTimeDataList());
            }
            if (dBSleepIndex.getBasalHrv() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4745bindLong(14, dBSleepIndex.getBasalHrv().intValue());
            }
            if (dBSleepIndex.getHrvReasonableRangeLow() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4745bindLong(15, dBSleepIndex.getHrvReasonableRangeLow().intValue());
            }
            if (dBSleepIndex.getHrvReasonableRangeHigh() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4745bindLong(16, dBSleepIndex.getHrvReasonableRangeHigh().intValue());
            }
            if (dBSleepIndex.getMinHrv() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4745bindLong(17, dBSleepIndex.getMinHrv().intValue());
            }
            if (dBSleepIndex.getMaxHrv() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4745bindLong(18, dBSleepIndex.getMaxHrv().intValue());
            }
            if (dBSleepIndex.getBasalBreathe() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4745bindLong(19, dBSleepIndex.getBasalBreathe().intValue());
            }
            if (dBSleepIndex.getBreatheReasonableRangeLow() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4745bindLong(20, dBSleepIndex.getBreatheReasonableRangeLow().intValue());
            }
            if (dBSleepIndex.getBreatheReasonableRangeHigh() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4745bindLong(21, dBSleepIndex.getBreatheReasonableRangeHigh().intValue());
            }
            if (dBSleepIndex.getHeartRateReasonableRangeLow() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4745bindLong(22, dBSleepIndex.getHeartRateReasonableRangeLow().intValue());
            }
            if (dBSleepIndex.getHeartRateReasonableRangeHigh() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4745bindLong(23, dBSleepIndex.getHeartRateReasonableRangeHigh().intValue());
            }
            if (dBSleepIndex.getSleepRecoveryRate() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4745bindLong(24, dBSleepIndex.getSleepRecoveryRate().intValue());
            }
            if (dBSleepIndex.getSleepRecoveryDiffValue() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4745bindLong(25, dBSleepIndex.getSleepRecoveryDiffValue().intValue());
            }
            sQLiteStatement.mo4745bindLong(26, dBSleepIndex.getSyncStatus());
            sQLiteStatement.mo4745bindLong(27, dBSleepIndex.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(28, dBSleepIndex.getUpdated());
            if (dBSleepIndex.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(29);
            } else {
                sQLiteStatement.mo4747bindText(29, dBSleepIndex.getSsoid());
            }
            if (dBSleepIndex.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(30);
            } else {
                sQLiteStatement.mo4747bindText(30, dBSleepIndex.getDeviceUniqueId());
            }
            sQLiteStatement.mo4745bindLong(31, dBSleepIndex.getDataTimestamp());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBSleepIndex` SET `ssoid` = ?,`device_unique_id` = ?,`device_name` = ?,`data_created_timestamp` = ?,`avg_sleep_spo2` = ?,`avg_sleep_heart_rate` = ?,`sleep_heart_rate_range_low` = ?,`sleep_heart_rate_range_high` = ?,`avg_sleep_breath_range_low` = ?,`avg_sleep_breath_range_high` = ?,`has_heart_rate_warning` = ?,`heart_rate_warning_label` = ?,`sleep_bed_time_data` = ?,`basal_hrv` = ?,`hrv_reasonable_range_low` = ?,`hrv_reasonable_range_high` = ?,`min_hrv` = ?,`max_hrv` = ?,`basal_breathe` = ?,`breathe_reasonable_range_low` = ?,`breathe_reasonable_range_high` = ?,`heart_rate_reasonable_range_low` = ?,`heart_rate_reasonable_range_high` = ?,`sleep_recovery_rate` = ?,`sleep_recovery_diff_value` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `device_unique_id` = ? AND `data_created_timestamp` = ?";
        }
    }

    public l6j(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    @NonNull
    public static List<Class<?>> B() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List o(String str, String str2, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        int i3;
        int i4;
        Integer numValueOf;
        int i5;
        int i6;
        Integer numValueOf2;
        int i7;
        int i8;
        Integer numValueOf3;
        int i9;
        int i10;
        Integer numValueOf4;
        int i11;
        int i12;
        Integer numValueOf5;
        int i13;
        int i14;
        Integer numValueOf6;
        int i15;
        int i16;
        Integer numValueOf7;
        int i17;
        int i18;
        Integer numValueOf8;
        int i19;
        int i20;
        Integer numValueOf9;
        int i21;
        int i22;
        Integer numValueOf10;
        int i23;
        int i24;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepIndex where ssoid = ? and device_unique_id = ? and data_created_timestamp between ? and ? order by data_created_timestamp desc limit ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_SPO2);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_sleep_heart_rate");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_LOW);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_HIGH);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_LOW);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_HIGH);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HAS_HEART_RATE_WARNING);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_WARNING_LABEL);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_BED_TIME_DATA);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_HRV);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_BREATHE);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_RATE);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_DIFF_VALUE);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleepIndex dBSleepIndex = new DBSleepIndex();
                Integer numValueOf11 = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBSleepIndex.setSsoid(text);
                dBSleepIndex.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepIndex.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i25 = columnIndexOrThrow2;
                dBSleepIndex.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSleepIndex.setAvgSleepSpo2(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                dBSleepIndex.setAvgSleepHeartRate(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                dBSleepIndex.setSleepHeartRateRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                dBSleepIndex.setSleepHeartRateRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)));
                dBSleepIndex.setAvgSleepBreathRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBSleepIndex.setAvgSleepBreathRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBSleepIndex.setHasHeartRateWarning((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepIndex.setHeartRateWarningLabel(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBSleepIndex.setSleepBedTimeDataList(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBSleepIndex.setBasalHrv(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)));
                int i26 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    i3 = columnIndexOrThrow3;
                    i4 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i3 = columnIndexOrThrow3;
                    i4 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i26));
                }
                dBSleepIndex.setHrvReasonableRangeLow(numValueOf);
                int i27 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    i5 = i26;
                    i6 = i4;
                    numValueOf2 = null;
                } else {
                    i5 = i26;
                    i6 = i4;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i27));
                }
                dBSleepIndex.setHrvReasonableRangeHigh(numValueOf2);
                int i28 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i28)) {
                    i7 = i27;
                    i8 = i5;
                    numValueOf3 = null;
                } else {
                    i7 = i27;
                    i8 = i5;
                    numValueOf3 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i28));
                }
                dBSleepIndex.setMinHrv(numValueOf3);
                int i29 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i29)) {
                    i9 = i28;
                    i10 = i7;
                    numValueOf4 = null;
                } else {
                    i9 = i28;
                    i10 = i7;
                    numValueOf4 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i29));
                }
                dBSleepIndex.setMaxHrv(numValueOf4);
                int i30 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i30)) {
                    i11 = i29;
                    i12 = i9;
                    numValueOf5 = null;
                } else {
                    i11 = i29;
                    i12 = i9;
                    numValueOf5 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i30));
                }
                dBSleepIndex.setBasalBreathe(numValueOf5);
                int i31 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i31)) {
                    i13 = i30;
                    i14 = i11;
                    numValueOf6 = null;
                } else {
                    i13 = i30;
                    i14 = i11;
                    numValueOf6 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i31));
                }
                dBSleepIndex.setBreatheReasonableRangeLow(numValueOf6);
                int i32 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i32)) {
                    i15 = i31;
                    i16 = i13;
                    numValueOf7 = null;
                } else {
                    i15 = i31;
                    i16 = i13;
                    numValueOf7 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i32));
                }
                dBSleepIndex.setBreatheReasonableRangeHigh(numValueOf7);
                int i33 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i33)) {
                    i17 = i32;
                    i18 = i15;
                    numValueOf8 = null;
                } else {
                    i17 = i32;
                    i18 = i15;
                    numValueOf8 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i33));
                }
                dBSleepIndex.setHeartRateReasonableRangeLow(numValueOf8);
                int i34 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    i19 = i33;
                    i20 = i17;
                    numValueOf9 = null;
                } else {
                    i19 = i33;
                    i20 = i17;
                    numValueOf9 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i34));
                }
                dBSleepIndex.setHeartRateReasonableRangeHigh(numValueOf9);
                int i35 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i35)) {
                    i21 = i34;
                    i22 = i19;
                    numValueOf10 = null;
                } else {
                    i21 = i34;
                    i22 = i19;
                    numValueOf10 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i35));
                }
                dBSleepIndex.setSleepRecoveryRate(numValueOf10);
                int i36 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i36)) {
                    i23 = i35;
                    i24 = i21;
                } else {
                    i23 = i35;
                    i24 = i21;
                    numValueOf11 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i36));
                }
                dBSleepIndex.setSleepRecoveryDiffValue(numValueOf11);
                int i37 = columnIndexOrThrow26;
                int i38 = i23;
                dBSleepIndex.setSyncStatus((int) sQLiteStatementPrepare.getLong(i37));
                int i39 = columnIndexOrThrow27;
                dBSleepIndex.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i39));
                int i40 = columnIndexOrThrow28;
                dBSleepIndex.setUpdated((int) sQLiteStatementPrepare.getLong(i40));
                arrayList2.add(dBSleepIndex);
                columnIndexOrThrow3 = i3;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow17 = i12;
                columnIndexOrThrow19 = i16;
                columnIndexOrThrow21 = i20;
                columnIndexOrThrow23 = i24;
                columnIndexOrThrow25 = i36;
                columnIndexOrThrow27 = i39;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow18 = i14;
                columnIndexOrThrow20 = i18;
                columnIndexOrThrow22 = i22;
                columnIndexOrThrow24 = i38;
                columnIndexOrThrow26 = i37;
                columnIndexOrThrow28 = i40;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i25;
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

    public static /* synthetic */ List p(String str, long j, long j2, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        String text;
        int i4;
        Integer numValueOf;
        int i5;
        Integer numValueOf2;
        int i6;
        int i7;
        Integer numValueOf3;
        int i8;
        Integer numValueOf4;
        int i9;
        Integer numValueOf5;
        int i10;
        int i11;
        Integer numValueOf6;
        int i12;
        Integer numValueOf7;
        int i13;
        Integer numValueOf8;
        int i14;
        int i15;
        Integer numValueOf9;
        int i16;
        Integer numValueOf10;
        int i17;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepIndex where ssoid = ? and (sync_status = 0 or updated = 1) and data_created_timestamp between ? and ? order by case when ? = 1 then data_created_timestamp end desc, case when ? = 0 then data_created_timestamp end asc limit ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_SPO2);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_sleep_heart_rate");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_LOW);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_HIGH);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_LOW);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_HIGH);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HAS_HEART_RATE_WARNING);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_WARNING_LABEL);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_BED_TIME_DATA);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_HRV);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_BREATHE);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_RATE);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_DIFF_VALUE);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleepIndex dBSleepIndex = new DBSleepIndex();
                Integer numValueOf11 = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i3 = columnIndexOrThrow;
                    text = null;
                } else {
                    i3 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBSleepIndex.setSsoid(text);
                dBSleepIndex.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepIndex.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i18 = columnIndexOrThrow2;
                int i19 = columnIndexOrThrow3;
                dBSleepIndex.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSleepIndex.setAvgSleepSpo2(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                dBSleepIndex.setAvgSleepHeartRate(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                dBSleepIndex.setSleepHeartRateRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                dBSleepIndex.setSleepHeartRateRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)));
                dBSleepIndex.setAvgSleepBreathRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBSleepIndex.setAvgSleepBreathRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBSleepIndex.setHasHeartRateWarning((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepIndex.setHeartRateWarningLabel(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBSleepIndex.setSleepBedTimeDataList(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBSleepIndex.setBasalHrv(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)));
                int i20 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i20)) {
                    i4 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i4 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i20));
                }
                dBSleepIndex.setHrvReasonableRangeLow(numValueOf);
                int i21 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i21)) {
                    i5 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i5 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i21));
                }
                dBSleepIndex.setHrvReasonableRangeHigh(numValueOf2);
                int i22 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i22)) {
                    i6 = i20;
                    i7 = i21;
                    numValueOf3 = null;
                } else {
                    i6 = i20;
                    i7 = i21;
                    numValueOf3 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i22));
                }
                dBSleepIndex.setMinHrv(numValueOf3);
                int i23 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    i8 = i22;
                    numValueOf4 = null;
                } else {
                    i8 = i22;
                    numValueOf4 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i23));
                }
                dBSleepIndex.setMaxHrv(numValueOf4);
                int i24 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    i9 = i6;
                    numValueOf5 = null;
                } else {
                    i9 = i6;
                    numValueOf5 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i24));
                }
                dBSleepIndex.setBasalBreathe(numValueOf5);
                int i25 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    i10 = i23;
                    i11 = i24;
                    numValueOf6 = null;
                } else {
                    i10 = i23;
                    i11 = i24;
                    numValueOf6 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i25));
                }
                dBSleepIndex.setBreatheReasonableRangeLow(numValueOf6);
                int i26 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    i12 = i25;
                    numValueOf7 = null;
                } else {
                    i12 = i25;
                    numValueOf7 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i26));
                }
                dBSleepIndex.setBreatheReasonableRangeHigh(numValueOf7);
                int i27 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    i13 = i10;
                    numValueOf8 = null;
                } else {
                    i13 = i10;
                    numValueOf8 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i27));
                }
                dBSleepIndex.setHeartRateReasonableRangeLow(numValueOf8);
                int i28 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i28)) {
                    i14 = i26;
                    i15 = i27;
                    numValueOf9 = null;
                } else {
                    i14 = i26;
                    i15 = i27;
                    numValueOf9 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i28));
                }
                dBSleepIndex.setHeartRateReasonableRangeHigh(numValueOf9);
                int i29 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i29)) {
                    i16 = i28;
                    numValueOf10 = null;
                } else {
                    i16 = i28;
                    numValueOf10 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i29));
                }
                dBSleepIndex.setSleepRecoveryRate(numValueOf10);
                int i30 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i30)) {
                    i17 = i14;
                } else {
                    i17 = i14;
                    numValueOf11 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i30));
                }
                dBSleepIndex.setSleepRecoveryDiffValue(numValueOf11);
                int i31 = columnIndexOrThrow26;
                dBSleepIndex.setSyncStatus((int) sQLiteStatementPrepare.getLong(i31));
                int i32 = columnIndexOrThrow27;
                dBSleepIndex.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i32));
                int i33 = columnIndexOrThrow28;
                dBSleepIndex.setUpdated((int) sQLiteStatementPrepare.getLong(i33));
                arrayList2.add(dBSleepIndex);
                columnIndexOrThrow5 = i5;
                columnIndexOrThrow16 = i7;
                columnIndexOrThrow17 = i8;
                columnIndexOrThrow18 = i13;
                arrayList = arrayList2;
                columnIndexOrThrow22 = i15;
                columnIndexOrThrow23 = i16;
                columnIndexOrThrow24 = i29;
                columnIndexOrThrow4 = i4;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow19 = i11;
                columnIndexOrThrow20 = i12;
                columnIndexOrThrow28 = i33;
                columnIndexOrThrow21 = i17;
                columnIndexOrThrow25 = i30;
                columnIndexOrThrow26 = i31;
                columnIndexOrThrow3 = i19;
                columnIndexOrThrow27 = i32;
                columnIndexOrThrow2 = i18;
                columnIndexOrThrow = i3;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer q(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSleepIndex where ssoid = ?");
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

    public static /* synthetic */ Long r(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBSleepIndex where ssoid = ?");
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

    public static /* synthetic */ List s(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        int i2;
        Integer numValueOf;
        int i3;
        Integer numValueOf2;
        int i4;
        int i5;
        Integer numValueOf3;
        int i6;
        Integer numValueOf4;
        int i7;
        Integer numValueOf5;
        int i8;
        int i9;
        Integer numValueOf6;
        int i10;
        Integer numValueOf7;
        int i11;
        Integer numValueOf8;
        int i12;
        int i13;
        Integer numValueOf9;
        int i14;
        Integer numValueOf10;
        int i15;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepIndex where ssoid = ? and data_created_timestamp between ? and ? order by data_created_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_SPO2);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_sleep_heart_rate");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_LOW);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_HIGH);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_LOW);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_HIGH);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HAS_HEART_RATE_WARNING);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_WARNING_LABEL);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_BED_TIME_DATA);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_HRV);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_BREATHE);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_RATE);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_DIFF_VALUE);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleepIndex dBSleepIndex = new DBSleepIndex();
                Integer numValueOf11 = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBSleepIndex.setSsoid(text);
                dBSleepIndex.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepIndex.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i16 = columnIndexOrThrow2;
                int i17 = columnIndexOrThrow3;
                dBSleepIndex.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSleepIndex.setAvgSleepSpo2(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                dBSleepIndex.setAvgSleepHeartRate(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                dBSleepIndex.setSleepHeartRateRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                dBSleepIndex.setSleepHeartRateRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)));
                dBSleepIndex.setAvgSleepBreathRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBSleepIndex.setAvgSleepBreathRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBSleepIndex.setHasHeartRateWarning((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepIndex.setHeartRateWarningLabel(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBSleepIndex.setSleepBedTimeDataList(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBSleepIndex.setBasalHrv(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)));
                int i18 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i18)) {
                    i2 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i2 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i18));
                }
                dBSleepIndex.setHrvReasonableRangeLow(numValueOf);
                int i19 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i19)) {
                    i3 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i3 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i19));
                }
                dBSleepIndex.setHrvReasonableRangeHigh(numValueOf2);
                int i20 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i20)) {
                    i4 = i18;
                    i5 = i19;
                    numValueOf3 = null;
                } else {
                    i4 = i18;
                    i5 = i19;
                    numValueOf3 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i20));
                }
                dBSleepIndex.setMinHrv(numValueOf3);
                int i21 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i21)) {
                    i6 = i20;
                    numValueOf4 = null;
                } else {
                    i6 = i20;
                    numValueOf4 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i21));
                }
                dBSleepIndex.setMaxHrv(numValueOf4);
                int i22 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i22)) {
                    i7 = i4;
                    numValueOf5 = null;
                } else {
                    i7 = i4;
                    numValueOf5 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i22));
                }
                dBSleepIndex.setBasalBreathe(numValueOf5);
                int i23 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    i8 = i21;
                    i9 = i22;
                    numValueOf6 = null;
                } else {
                    i8 = i21;
                    i9 = i22;
                    numValueOf6 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i23));
                }
                dBSleepIndex.setBreatheReasonableRangeLow(numValueOf6);
                int i24 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    i10 = i23;
                    numValueOf7 = null;
                } else {
                    i10 = i23;
                    numValueOf7 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i24));
                }
                dBSleepIndex.setBreatheReasonableRangeHigh(numValueOf7);
                int i25 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    i11 = i8;
                    numValueOf8 = null;
                } else {
                    i11 = i8;
                    numValueOf8 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i25));
                }
                dBSleepIndex.setHeartRateReasonableRangeLow(numValueOf8);
                int i26 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    i12 = i24;
                    i13 = i25;
                    numValueOf9 = null;
                } else {
                    i12 = i24;
                    i13 = i25;
                    numValueOf9 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i26));
                }
                dBSleepIndex.setHeartRateReasonableRangeHigh(numValueOf9);
                int i27 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    i14 = i26;
                    numValueOf10 = null;
                } else {
                    i14 = i26;
                    numValueOf10 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i27));
                }
                dBSleepIndex.setSleepRecoveryRate(numValueOf10);
                int i28 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i28)) {
                    i15 = i12;
                } else {
                    i15 = i12;
                    numValueOf11 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i28));
                }
                dBSleepIndex.setSleepRecoveryDiffValue(numValueOf11);
                int i29 = columnIndexOrThrow26;
                dBSleepIndex.setSyncStatus((int) sQLiteStatementPrepare.getLong(i29));
                int i30 = columnIndexOrThrow27;
                dBSleepIndex.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i30));
                int i31 = columnIndexOrThrow28;
                dBSleepIndex.setUpdated((int) sQLiteStatementPrepare.getLong(i31));
                arrayList2.add(dBSleepIndex);
                columnIndexOrThrow5 = i3;
                columnIndexOrThrow16 = i5;
                columnIndexOrThrow17 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow18 = i11;
                columnIndexOrThrow22 = i13;
                columnIndexOrThrow23 = i14;
                columnIndexOrThrow24 = i27;
                columnIndexOrThrow4 = i2;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow19 = i9;
                columnIndexOrThrow28 = i31;
                columnIndexOrThrow20 = i10;
                columnIndexOrThrow21 = i15;
                columnIndexOrThrow25 = i28;
                columnIndexOrThrow26 = i29;
                columnIndexOrThrow3 = i17;
                columnIndexOrThrow27 = i30;
                columnIndexOrThrow2 = i16;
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

    public static /* synthetic */ List t(String str, String str2, long j, long j2, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        int i2;
        int i3;
        Integer numValueOf;
        int i4;
        int i5;
        Integer numValueOf2;
        int i6;
        int i7;
        Integer numValueOf3;
        int i8;
        int i9;
        Integer numValueOf4;
        int i10;
        int i11;
        Integer numValueOf5;
        int i12;
        int i13;
        Integer numValueOf6;
        int i14;
        int i15;
        Integer numValueOf7;
        int i16;
        int i17;
        Integer numValueOf8;
        int i18;
        int i19;
        Integer numValueOf9;
        int i20;
        int i21;
        Integer numValueOf10;
        int i22;
        int i23;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepIndex where ssoid = ? and device_unique_id = ? and data_created_timestamp between ? and ? order by data_created_timestamp desc");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_SPO2);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_sleep_heart_rate");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_LOW);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_HIGH);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_LOW);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_HIGH);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HAS_HEART_RATE_WARNING);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_WARNING_LABEL);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_BED_TIME_DATA);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_HRV);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_BREATHE);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_RATE);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_DIFF_VALUE);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleepIndex dBSleepIndex = new DBSleepIndex();
                Integer numValueOf11 = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBSleepIndex.setSsoid(text);
                dBSleepIndex.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepIndex.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i24 = columnIndexOrThrow2;
                dBSleepIndex.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSleepIndex.setAvgSleepSpo2(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                dBSleepIndex.setAvgSleepHeartRate(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                dBSleepIndex.setSleepHeartRateRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                dBSleepIndex.setSleepHeartRateRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)));
                dBSleepIndex.setAvgSleepBreathRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBSleepIndex.setAvgSleepBreathRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBSleepIndex.setHasHeartRateWarning((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepIndex.setHeartRateWarningLabel(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBSleepIndex.setSleepBedTimeDataList(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBSleepIndex.setBasalHrv(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)));
                int i25 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    i2 = columnIndexOrThrow3;
                    i3 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i2 = columnIndexOrThrow3;
                    i3 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i25));
                }
                dBSleepIndex.setHrvReasonableRangeLow(numValueOf);
                int i26 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    i4 = i25;
                    i5 = i3;
                    numValueOf2 = null;
                } else {
                    i4 = i25;
                    i5 = i3;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i26));
                }
                dBSleepIndex.setHrvReasonableRangeHigh(numValueOf2);
                int i27 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    i6 = i26;
                    i7 = i4;
                    numValueOf3 = null;
                } else {
                    i6 = i26;
                    i7 = i4;
                    numValueOf3 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i27));
                }
                dBSleepIndex.setMinHrv(numValueOf3);
                int i28 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i28)) {
                    i8 = i27;
                    i9 = i6;
                    numValueOf4 = null;
                } else {
                    i8 = i27;
                    i9 = i6;
                    numValueOf4 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i28));
                }
                dBSleepIndex.setMaxHrv(numValueOf4);
                int i29 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i29)) {
                    i10 = i28;
                    i11 = i8;
                    numValueOf5 = null;
                } else {
                    i10 = i28;
                    i11 = i8;
                    numValueOf5 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i29));
                }
                dBSleepIndex.setBasalBreathe(numValueOf5);
                int i30 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i30)) {
                    i12 = i29;
                    i13 = i10;
                    numValueOf6 = null;
                } else {
                    i12 = i29;
                    i13 = i10;
                    numValueOf6 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i30));
                }
                dBSleepIndex.setBreatheReasonableRangeLow(numValueOf6);
                int i31 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i31)) {
                    i14 = i30;
                    i15 = i12;
                    numValueOf7 = null;
                } else {
                    i14 = i30;
                    i15 = i12;
                    numValueOf7 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i31));
                }
                dBSleepIndex.setBreatheReasonableRangeHigh(numValueOf7);
                int i32 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i32)) {
                    i16 = i31;
                    i17 = i14;
                    numValueOf8 = null;
                } else {
                    i16 = i31;
                    i17 = i14;
                    numValueOf8 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i32));
                }
                dBSleepIndex.setHeartRateReasonableRangeLow(numValueOf8);
                int i33 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i33)) {
                    i18 = i32;
                    i19 = i16;
                    numValueOf9 = null;
                } else {
                    i18 = i32;
                    i19 = i16;
                    numValueOf9 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i33));
                }
                dBSleepIndex.setHeartRateReasonableRangeHigh(numValueOf9);
                int i34 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i34)) {
                    i20 = i33;
                    i21 = i18;
                    numValueOf10 = null;
                } else {
                    i20 = i33;
                    i21 = i18;
                    numValueOf10 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i34));
                }
                dBSleepIndex.setSleepRecoveryRate(numValueOf10);
                int i35 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i35)) {
                    i22 = i34;
                    i23 = i20;
                } else {
                    i22 = i34;
                    i23 = i20;
                    numValueOf11 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i35));
                }
                dBSleepIndex.setSleepRecoveryDiffValue(numValueOf11);
                int i36 = columnIndexOrThrow26;
                int i37 = i22;
                dBSleepIndex.setSyncStatus((int) sQLiteStatementPrepare.getLong(i36));
                int i38 = columnIndexOrThrow27;
                dBSleepIndex.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i38));
                int i39 = columnIndexOrThrow28;
                dBSleepIndex.setUpdated((int) sQLiteStatementPrepare.getLong(i39));
                arrayList2.add(dBSleepIndex);
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow19 = i15;
                columnIndexOrThrow21 = i19;
                columnIndexOrThrow23 = i23;
                columnIndexOrThrow25 = i35;
                columnIndexOrThrow27 = i38;
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow18 = i13;
                columnIndexOrThrow20 = i17;
                columnIndexOrThrow22 = i21;
                columnIndexOrThrow24 = i37;
                columnIndexOrThrow26 = i36;
                columnIndexOrThrow28 = i39;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i24;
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

    public static /* synthetic */ Integer u(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBSleepIndex where ssoid = ?");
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

    public static /* synthetic */ List v(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        int i2;
        Integer numValueOf;
        int i3;
        Integer numValueOf2;
        int i4;
        int i5;
        Integer numValueOf3;
        int i6;
        Integer numValueOf4;
        int i7;
        Integer numValueOf5;
        int i8;
        int i9;
        Integer numValueOf6;
        int i10;
        Integer numValueOf7;
        int i11;
        Integer numValueOf8;
        int i12;
        int i13;
        Integer numValueOf9;
        int i14;
        Integer numValueOf10;
        int i15;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i16 = 2;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    if (l == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i16);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i16, l.longValue());
                    }
                    i16++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_SPO2);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_sleep_heart_rate");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_LOW);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_HIGH);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_LOW);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_HIGH);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HAS_HEART_RATE_WARNING);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_WARNING_LABEL);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_BED_TIME_DATA);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_HRV);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_BREATHE);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_RATE);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_DIFF_VALUE);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleepIndex dBSleepIndex = new DBSleepIndex();
                Integer numValueOf11 = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBSleepIndex.setSsoid(text);
                dBSleepIndex.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepIndex.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i17 = columnIndexOrThrow2;
                int i18 = columnIndexOrThrow3;
                dBSleepIndex.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSleepIndex.setAvgSleepSpo2(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                dBSleepIndex.setAvgSleepHeartRate(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                dBSleepIndex.setSleepHeartRateRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                dBSleepIndex.setSleepHeartRateRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)));
                dBSleepIndex.setAvgSleepBreathRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBSleepIndex.setAvgSleepBreathRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBSleepIndex.setHasHeartRateWarning((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepIndex.setHeartRateWarningLabel(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBSleepIndex.setSleepBedTimeDataList(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBSleepIndex.setBasalHrv(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)));
                int i19 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i19)) {
                    i2 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i2 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i19));
                }
                dBSleepIndex.setHrvReasonableRangeLow(numValueOf);
                int i20 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i20)) {
                    i3 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i3 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i20));
                }
                dBSleepIndex.setHrvReasonableRangeHigh(numValueOf2);
                int i21 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i21)) {
                    i4 = i19;
                    i5 = i20;
                    numValueOf3 = null;
                } else {
                    i4 = i19;
                    i5 = i20;
                    numValueOf3 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i21));
                }
                dBSleepIndex.setMinHrv(numValueOf3);
                int i22 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i22)) {
                    i6 = i21;
                    numValueOf4 = null;
                } else {
                    i6 = i21;
                    numValueOf4 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i22));
                }
                dBSleepIndex.setMaxHrv(numValueOf4);
                int i23 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    i7 = i4;
                    numValueOf5 = null;
                } else {
                    i7 = i4;
                    numValueOf5 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i23));
                }
                dBSleepIndex.setBasalBreathe(numValueOf5);
                int i24 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    i8 = i22;
                    i9 = i23;
                    numValueOf6 = null;
                } else {
                    i8 = i22;
                    i9 = i23;
                    numValueOf6 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i24));
                }
                dBSleepIndex.setBreatheReasonableRangeLow(numValueOf6);
                int i25 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    i10 = i24;
                    numValueOf7 = null;
                } else {
                    i10 = i24;
                    numValueOf7 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i25));
                }
                dBSleepIndex.setBreatheReasonableRangeHigh(numValueOf7);
                int i26 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    i11 = i8;
                    numValueOf8 = null;
                } else {
                    i11 = i8;
                    numValueOf8 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i26));
                }
                dBSleepIndex.setHeartRateReasonableRangeLow(numValueOf8);
                int i27 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    i12 = i25;
                    i13 = i26;
                    numValueOf9 = null;
                } else {
                    i12 = i25;
                    i13 = i26;
                    numValueOf9 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i27));
                }
                dBSleepIndex.setHeartRateReasonableRangeHigh(numValueOf9);
                int i28 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i28)) {
                    i14 = i27;
                    numValueOf10 = null;
                } else {
                    i14 = i27;
                    numValueOf10 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i28));
                }
                dBSleepIndex.setSleepRecoveryRate(numValueOf10);
                int i29 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i29)) {
                    i15 = i12;
                } else {
                    i15 = i12;
                    numValueOf11 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i29));
                }
                dBSleepIndex.setSleepRecoveryDiffValue(numValueOf11);
                int i30 = columnIndexOrThrow26;
                dBSleepIndex.setSyncStatus((int) sQLiteStatementPrepare.getLong(i30));
                int i31 = columnIndexOrThrow27;
                dBSleepIndex.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i31));
                int i32 = columnIndexOrThrow28;
                dBSleepIndex.setUpdated((int) sQLiteStatementPrepare.getLong(i32));
                arrayList2.add(dBSleepIndex);
                columnIndexOrThrow5 = i3;
                columnIndexOrThrow16 = i5;
                columnIndexOrThrow17 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow18 = i11;
                columnIndexOrThrow22 = i13;
                columnIndexOrThrow23 = i14;
                columnIndexOrThrow24 = i28;
                columnIndexOrThrow4 = i2;
                columnIndexOrThrow28 = i32;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow19 = i9;
                columnIndexOrThrow20 = i10;
                columnIndexOrThrow21 = i15;
                columnIndexOrThrow25 = i29;
                columnIndexOrThrow26 = i30;
                columnIndexOrThrow3 = i18;
                columnIndexOrThrow27 = i31;
                columnIndexOrThrow2 = i17;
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

    public static /* synthetic */ List w(String str, long j, long j2, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        int i3;
        Integer numValueOf;
        int i4;
        Integer numValueOf2;
        int i5;
        int i6;
        Integer numValueOf3;
        int i7;
        Integer numValueOf4;
        int i8;
        Integer numValueOf5;
        int i9;
        int i10;
        Integer numValueOf6;
        int i11;
        Integer numValueOf7;
        int i12;
        Integer numValueOf8;
        int i13;
        int i14;
        Integer numValueOf9;
        int i15;
        Integer numValueOf10;
        int i16;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepIndex where ssoid = ? and data_created_timestamp between ? and ? order by data_created_timestamp desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_SPO2);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_sleep_heart_rate");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_LOW);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_HIGH);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_LOW);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_HIGH);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HAS_HEART_RATE_WARNING);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_WARNING_LABEL);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_BED_TIME_DATA);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_HRV);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_BREATHE);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_RATE);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_DIFF_VALUE);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleepIndex dBSleepIndex = new DBSleepIndex();
                Integer numValueOf11 = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBSleepIndex.setSsoid(text);
                dBSleepIndex.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepIndex.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i17 = columnIndexOrThrow2;
                int i18 = columnIndexOrThrow3;
                dBSleepIndex.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSleepIndex.setAvgSleepSpo2(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                dBSleepIndex.setAvgSleepHeartRate(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                dBSleepIndex.setSleepHeartRateRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                dBSleepIndex.setSleepHeartRateRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)));
                dBSleepIndex.setAvgSleepBreathRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBSleepIndex.setAvgSleepBreathRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBSleepIndex.setHasHeartRateWarning((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepIndex.setHeartRateWarningLabel(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBSleepIndex.setSleepBedTimeDataList(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBSleepIndex.setBasalHrv(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)));
                int i19 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i19)) {
                    i3 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i3 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i19));
                }
                dBSleepIndex.setHrvReasonableRangeLow(numValueOf);
                int i20 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i20)) {
                    i4 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i4 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i20));
                }
                dBSleepIndex.setHrvReasonableRangeHigh(numValueOf2);
                int i21 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i21)) {
                    i5 = i19;
                    i6 = i20;
                    numValueOf3 = null;
                } else {
                    i5 = i19;
                    i6 = i20;
                    numValueOf3 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i21));
                }
                dBSleepIndex.setMinHrv(numValueOf3);
                int i22 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i22)) {
                    i7 = i21;
                    numValueOf4 = null;
                } else {
                    i7 = i21;
                    numValueOf4 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i22));
                }
                dBSleepIndex.setMaxHrv(numValueOf4);
                int i23 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    i8 = i5;
                    numValueOf5 = null;
                } else {
                    i8 = i5;
                    numValueOf5 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i23));
                }
                dBSleepIndex.setBasalBreathe(numValueOf5);
                int i24 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    i9 = i22;
                    i10 = i23;
                    numValueOf6 = null;
                } else {
                    i9 = i22;
                    i10 = i23;
                    numValueOf6 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i24));
                }
                dBSleepIndex.setBreatheReasonableRangeLow(numValueOf6);
                int i25 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    i11 = i24;
                    numValueOf7 = null;
                } else {
                    i11 = i24;
                    numValueOf7 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i25));
                }
                dBSleepIndex.setBreatheReasonableRangeHigh(numValueOf7);
                int i26 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    i12 = i9;
                    numValueOf8 = null;
                } else {
                    i12 = i9;
                    numValueOf8 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i26));
                }
                dBSleepIndex.setHeartRateReasonableRangeLow(numValueOf8);
                int i27 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    i13 = i25;
                    i14 = i26;
                    numValueOf9 = null;
                } else {
                    i13 = i25;
                    i14 = i26;
                    numValueOf9 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i27));
                }
                dBSleepIndex.setHeartRateReasonableRangeHigh(numValueOf9);
                int i28 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i28)) {
                    i15 = i27;
                    numValueOf10 = null;
                } else {
                    i15 = i27;
                    numValueOf10 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i28));
                }
                dBSleepIndex.setSleepRecoveryRate(numValueOf10);
                int i29 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i29)) {
                    i16 = i13;
                } else {
                    i16 = i13;
                    numValueOf11 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i29));
                }
                dBSleepIndex.setSleepRecoveryDiffValue(numValueOf11);
                int i30 = columnIndexOrThrow26;
                dBSleepIndex.setSyncStatus((int) sQLiteStatementPrepare.getLong(i30));
                int i31 = columnIndexOrThrow27;
                dBSleepIndex.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i31));
                int i32 = columnIndexOrThrow28;
                dBSleepIndex.setUpdated((int) sQLiteStatementPrepare.getLong(i32));
                arrayList2.add(dBSleepIndex);
                columnIndexOrThrow5 = i4;
                columnIndexOrThrow16 = i6;
                columnIndexOrThrow17 = i7;
                arrayList = arrayList2;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow22 = i14;
                columnIndexOrThrow23 = i15;
                columnIndexOrThrow24 = i28;
                columnIndexOrThrow4 = i3;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow19 = i10;
                columnIndexOrThrow20 = i11;
                columnIndexOrThrow28 = i32;
                columnIndexOrThrow21 = i16;
                columnIndexOrThrow25 = i29;
                columnIndexOrThrow26 = i30;
                columnIndexOrThrow3 = i18;
                columnIndexOrThrow27 = i31;
                columnIndexOrThrow2 = i17;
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

    public static /* synthetic */ List y(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        int i2;
        Integer numValueOf;
        int i3;
        Integer numValueOf2;
        int i4;
        int i5;
        Integer numValueOf3;
        int i6;
        Integer numValueOf4;
        int i7;
        Integer numValueOf5;
        int i8;
        int i9;
        Integer numValueOf6;
        int i10;
        Integer numValueOf7;
        int i11;
        Integer numValueOf8;
        int i12;
        int i13;
        Integer numValueOf9;
        int i14;
        Integer numValueOf10;
        int i15;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBSleepIndex where ssoid = ? and data_created_timestamp >= ? and data_created_timestamp <= ? order by data_created_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_SPO2);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "avg_sleep_heart_rate");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_LOW);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_HIGH);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_LOW);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_HIGH);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HAS_HEART_RATE_WARNING);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_WARNING_LABEL);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_BED_TIME_DATA);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_HRV);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_low");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hrv_reasonable_range_high");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "min_hrv");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "max_hrv");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BASAL_BREATHE);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_LOW);
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_HIGH);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_RATE);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_DIFF_VALUE);
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBSleepIndex dBSleepIndex = new DBSleepIndex();
                Integer numValueOf11 = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBSleepIndex.setSsoid(text);
                dBSleepIndex.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBSleepIndex.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                int i16 = columnIndexOrThrow2;
                int i17 = columnIndexOrThrow3;
                dBSleepIndex.setDataTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBSleepIndex.setAvgSleepSpo2(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5)));
                dBSleepIndex.setAvgSleepHeartRate(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)));
                dBSleepIndex.setSleepHeartRateRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7)));
                dBSleepIndex.setSleepHeartRateRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8)));
                dBSleepIndex.setAvgSleepBreathRangeLow(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9)));
                dBSleepIndex.setAvgSleepBreathRangeHigh(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10)));
                dBSleepIndex.setHasHeartRateWarning((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBSleepIndex.setHeartRateWarningLabel(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBSleepIndex.setSleepBedTimeDataList(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBSleepIndex.setBasalHrv(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14)));
                int i18 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i18)) {
                    i2 = columnIndexOrThrow4;
                    numValueOf = null;
                } else {
                    i2 = columnIndexOrThrow4;
                    numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i18));
                }
                dBSleepIndex.setHrvReasonableRangeLow(numValueOf);
                int i19 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i19)) {
                    i3 = columnIndexOrThrow5;
                    numValueOf2 = null;
                } else {
                    i3 = columnIndexOrThrow5;
                    numValueOf2 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i19));
                }
                dBSleepIndex.setHrvReasonableRangeHigh(numValueOf2);
                int i20 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i20)) {
                    i4 = i18;
                    i5 = i19;
                    numValueOf3 = null;
                } else {
                    i4 = i18;
                    i5 = i19;
                    numValueOf3 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i20));
                }
                dBSleepIndex.setMinHrv(numValueOf3);
                int i21 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i21)) {
                    i6 = i20;
                    numValueOf4 = null;
                } else {
                    i6 = i20;
                    numValueOf4 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i21));
                }
                dBSleepIndex.setMaxHrv(numValueOf4);
                int i22 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i22)) {
                    i7 = i4;
                    numValueOf5 = null;
                } else {
                    i7 = i4;
                    numValueOf5 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i22));
                }
                dBSleepIndex.setBasalBreathe(numValueOf5);
                int i23 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i23)) {
                    i8 = i21;
                    i9 = i22;
                    numValueOf6 = null;
                } else {
                    i8 = i21;
                    i9 = i22;
                    numValueOf6 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i23));
                }
                dBSleepIndex.setBreatheReasonableRangeLow(numValueOf6);
                int i24 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    i10 = i23;
                    numValueOf7 = null;
                } else {
                    i10 = i23;
                    numValueOf7 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i24));
                }
                dBSleepIndex.setBreatheReasonableRangeHigh(numValueOf7);
                int i25 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    i11 = i8;
                    numValueOf8 = null;
                } else {
                    i11 = i8;
                    numValueOf8 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i25));
                }
                dBSleepIndex.setHeartRateReasonableRangeLow(numValueOf8);
                int i26 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i26)) {
                    i12 = i24;
                    i13 = i25;
                    numValueOf9 = null;
                } else {
                    i12 = i24;
                    i13 = i25;
                    numValueOf9 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i26));
                }
                dBSleepIndex.setHeartRateReasonableRangeHigh(numValueOf9);
                int i27 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    i14 = i26;
                    numValueOf10 = null;
                } else {
                    i14 = i26;
                    numValueOf10 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i27));
                }
                dBSleepIndex.setSleepRecoveryRate(numValueOf10);
                int i28 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i28)) {
                    i15 = i12;
                } else {
                    i15 = i12;
                    numValueOf11 = Integer.valueOf((int) sQLiteStatementPrepare.getLong(i28));
                }
                dBSleepIndex.setSleepRecoveryDiffValue(numValueOf11);
                int i29 = columnIndexOrThrow26;
                dBSleepIndex.setSyncStatus((int) sQLiteStatementPrepare.getLong(i29));
                int i30 = columnIndexOrThrow27;
                dBSleepIndex.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i30));
                int i31 = columnIndexOrThrow28;
                dBSleepIndex.setUpdated((int) sQLiteStatementPrepare.getLong(i31));
                arrayList2.add(dBSleepIndex);
                columnIndexOrThrow5 = i3;
                columnIndexOrThrow16 = i5;
                columnIndexOrThrow17 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow18 = i11;
                columnIndexOrThrow22 = i13;
                columnIndexOrThrow23 = i14;
                columnIndexOrThrow24 = i27;
                columnIndexOrThrow4 = i2;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow19 = i9;
                columnIndexOrThrow28 = i31;
                columnIndexOrThrow20 = i10;
                columnIndexOrThrow21 = i15;
                columnIndexOrThrow25 = i28;
                columnIndexOrThrow26 = i29;
                columnIndexOrThrow3 = i17;
                columnIndexOrThrow27 = i30;
                columnIndexOrThrow2 = i16;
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

    public final DBSleepIndex A(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_name");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_created_timestamp");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.AVG_SLEEP_SPO2);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "avg_sleep_heart_rate");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_LOW);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.SLEEP_HEART_RATE_RANGE_HIGH);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_LOW);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.AVG_SLEEP_BREATH_RANGE_HIGH);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.HAS_HEART_RATE_WARNING);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.HEART_RATE_WARNING_LABEL);
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.SLEEP_BED_TIME_DATA);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.BASAL_HRV);
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "hrv_reasonable_range_low");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "hrv_reasonable_range_high");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "min_hrv");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "max_hrv");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.BASAL_BREATHE);
        int columnIndex20 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_LOW);
        int columnIndex21 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.BREATHE_REASONABLE_RANGE_HIGH);
        int columnIndex22 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_LOW);
        int columnIndex23 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.HEART_RATE_REASONABLE_RANGE_HIGH);
        int columnIndex24 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_RATE);
        int columnIndex25 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.SleepIndexTable.SLEEP_RECOVERY_DIFF_VALUE);
        int columnIndex26 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex27 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex28 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBSleepIndex dBSleepIndex = new DBSleepIndex();
        if (columnIndex != -1) {
            dBSleepIndex.setSsoid(sQLiteStatement.isNull(columnIndex) ? null : sQLiteStatement.getText(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBSleepIndex.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBSleepIndex.setDeviceName(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBSleepIndex.setDataTimestamp(sQLiteStatement.getLong(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBSleepIndex.setAvgSleepSpo2(sQLiteStatement.isNull(columnIndex5) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex5)));
        }
        if (columnIndex6 != -1) {
            dBSleepIndex.setAvgSleepHeartRate(sQLiteStatement.isNull(columnIndex6) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex6)));
        }
        if (columnIndex7 != -1) {
            dBSleepIndex.setSleepHeartRateRangeLow(sQLiteStatement.isNull(columnIndex7) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex7)));
        }
        if (columnIndex8 != -1) {
            dBSleepIndex.setSleepHeartRateRangeHigh(sQLiteStatement.isNull(columnIndex8) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex8)));
        }
        if (columnIndex9 != -1) {
            dBSleepIndex.setAvgSleepBreathRangeLow(sQLiteStatement.isNull(columnIndex9) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex9)));
        }
        if (columnIndex10 != -1) {
            dBSleepIndex.setAvgSleepBreathRangeHigh(sQLiteStatement.isNull(columnIndex10) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex10)));
        }
        if (columnIndex11 != -1) {
            dBSleepIndex.setHasHeartRateWarning((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBSleepIndex.setHeartRateWarningLabel(sQLiteStatement.isNull(columnIndex12) ? null : sQLiteStatement.getText(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBSleepIndex.setSleepBedTimeDataList(sQLiteStatement.isNull(columnIndex13) ? null : sQLiteStatement.getText(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBSleepIndex.setBasalHrv(sQLiteStatement.isNull(columnIndex14) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex14)));
        }
        if (columnIndex15 != -1) {
            dBSleepIndex.setHrvReasonableRangeLow(sQLiteStatement.isNull(columnIndex15) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex15)));
        }
        if (columnIndex16 != -1) {
            dBSleepIndex.setHrvReasonableRangeHigh(sQLiteStatement.isNull(columnIndex16) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex16)));
        }
        if (columnIndex17 != -1) {
            dBSleepIndex.setMinHrv(sQLiteStatement.isNull(columnIndex17) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex17)));
        }
        if (columnIndex18 != -1) {
            dBSleepIndex.setMaxHrv(sQLiteStatement.isNull(columnIndex18) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex18)));
        }
        if (columnIndex19 != -1) {
            dBSleepIndex.setBasalBreathe(sQLiteStatement.isNull(columnIndex19) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex19)));
        }
        if (columnIndex20 != -1) {
            dBSleepIndex.setBreatheReasonableRangeLow(sQLiteStatement.isNull(columnIndex20) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex20)));
        }
        if (columnIndex21 != -1) {
            dBSleepIndex.setBreatheReasonableRangeHigh(sQLiteStatement.isNull(columnIndex21) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex21)));
        }
        if (columnIndex22 != -1) {
            dBSleepIndex.setHeartRateReasonableRangeLow(sQLiteStatement.isNull(columnIndex22) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex22)));
        }
        if (columnIndex23 != -1) {
            dBSleepIndex.setHeartRateReasonableRangeHigh(sQLiteStatement.isNull(columnIndex23) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex23)));
        }
        if (columnIndex24 != -1) {
            dBSleepIndex.setSleepRecoveryRate(sQLiteStatement.isNull(columnIndex24) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex24)));
        }
        if (columnIndex25 != -1) {
            dBSleepIndex.setSleepRecoveryDiffValue(sQLiteStatement.isNull(columnIndex25) ? null : Integer.valueOf((int) sQLiteStatement.getLong(columnIndex25)));
        }
        if (columnIndex26 != -1) {
            dBSleepIndex.setSyncStatus((int) sQLiteStatement.getLong(columnIndex26));
        }
        if (columnIndex27 != -1) {
            dBSleepIndex.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex27));
        }
        if (columnIndex28 != -1) {
            dBSleepIndex.setUpdated((int) sQLiteStatement.getLong(columnIndex28));
        }
        return dBSleepIndex;
    }

    public final /* synthetic */ List C(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List D(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(A(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer E(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.x5j
    public List<Long> a(final List<DBSleepIndex> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.j6j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.C(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.x5j
    public int b(final List<DBSleepIndex> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.b6j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.E(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.x5j
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.h6j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l6j.r(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.x5j
    public int d(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.k6j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l6j.u(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.x5j
    public List<DBSleepIndex> e(final long j, final long j2, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.z5j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l6j.p(str, j, j2, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.x5j
    public List<DBSleepIndex> f(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.i6j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l6j.y(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.x5j
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.g6j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l6j.q(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.x5j
    public List<DBSleepIndex> h(final String str, final String str2, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.y5j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l6j.t(str, str2, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.x5j
    public List<DBSleepIndex> i(final List<Long> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBSleepIndex where ssoid = ");
        sb.append("?");
        sb.append(" and data_created_timestamp in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and sync_status = 0");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.a6j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l6j.v(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.x5j
    public List<DBSleepIndex> j(final String str, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.e6j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l6j.w(str, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.x5j
    public List<DBSleepIndex> k(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.f6j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l6j.s(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.x5j
    public List<DBSleepIndex> l(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.d6j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.D(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.x5j
    public List<DBSleepIndex> m(final String str, final String str2, final long j, final long j2, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.c6j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l6j.o(str, str2, j, j2, i, (SQLiteConnection) obj);
            }
        });
    }
}
