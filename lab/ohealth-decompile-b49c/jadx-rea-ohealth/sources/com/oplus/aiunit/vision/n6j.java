package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class n6j extends e8k<DBSleepIndex, SleepIndex> {
    public final x5j d = this.c.C0();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<SleepIndex> list) {
        wm4.c("SleepIndexStore", "saveSportHealthData list size is " + list.size());
        if (l80.b(list)) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (SleepIndex sleepIndex : list) {
            DBSleepIndex dBSleepIndex = new DBSleepIndex();
            dBSleepIndex.setSsoid(sleepIndex.getSsoid());
            dBSleepIndex.setDeviceUniqueId(sleepIndex.getDeviceUniqueId());
            dBSleepIndex.setDeviceName(sleepIndex.getDeviceName());
            dBSleepIndex.setDataTimestamp(sleepIndex.getDataTimestamp());
            dBSleepIndex.setAvgSleepSpo2(sleepIndex.getAvgSleepSpo2());
            dBSleepIndex.setAvgSleepHeartRate(sleepIndex.getAvgSleepHeartRate());
            dBSleepIndex.setSleepHeartRateRangeLow(sleepIndex.getSleepHeartRateRangeLow());
            dBSleepIndex.setSleepHeartRateRangeHigh(sleepIndex.getSleepHeartRateRangeHigh());
            dBSleepIndex.setAvgSleepBreathRangeLow(sleepIndex.getAvgSleepBreathRangeLow());
            dBSleepIndex.setAvgSleepBreathRangeHigh(sleepIndex.getAvgSleepBreathRangeHigh());
            dBSleepIndex.setHasHeartRateWarning(sleepIndex.getHasHeartRateWarning());
            dBSleepIndex.setHeartRateWarningLabel(sleepIndex.getHeartRateWarningLabel());
            dBSleepIndex.setSleepBedTimeDataList(nk8.g(sleepIndex.getSleepBedTimeDataList()));
            dBSleepIndex.setBasalHrv(sleepIndex.getBasalHrv());
            dBSleepIndex.setHrvReasonableRangeLow(sleepIndex.getHrvReasonableRangeLow());
            dBSleepIndex.setHrvReasonableRangeHigh(sleepIndex.getHrvReasonableRangeHigh());
            dBSleepIndex.setMinHrv(sleepIndex.getMinHrv());
            dBSleepIndex.setMaxHrv(sleepIndex.getMaxHrv());
            dBSleepIndex.setBasalBreathe(sleepIndex.getBasalBreathe());
            dBSleepIndex.setBreatheReasonableRangeLow(sleepIndex.getBreatheReasonableRangeLow());
            dBSleepIndex.setBreatheReasonableRangeHigh(sleepIndex.getBreatheReasonableRangeHigh());
            dBSleepIndex.setHeartRateReasonableRangeLow(sleepIndex.getHeartRateReasonableRangeLow());
            dBSleepIndex.setHeartRateReasonableRangeHigh(sleepIndex.getHeartRateReasonableRangeHigh());
            dBSleepIndex.setSleepRecoveryRate(sleepIndex.getSleepRecoveryRate());
            dBSleepIndex.setSleepRecoveryDiffValue(sleepIndex.getSleepRecoveryDiffValue());
            arrayList.add(dBSleepIndex);
        }
        return new m6j().c(arrayList) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SleepIndex> g(List<DBSleepIndex> list, DataReadOption dataReadOption) {
        return i25.a.F(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSleepIndex> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        int anchor = dataReadOption.getAnchor();
        int groupUnitType = dataReadOption.getGroupUnitType();
        String deviceUniqueId = dataReadOption.getDeviceUniqueId();
        wm4.c("SleepIndexStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SleepIndexStore", sb.toString());
        if (groupUnitType < 1) {
            return !TextUtils.isEmpty(deviceUniqueId) ? count > 0 ? this.d.m(ssoid, deviceUniqueId, startTime, endTime, count) : this.d.h(ssoid, deviceUniqueId, startTime, endTime) : count > 0 ? this.d.j(ssoid, startTime, endTime, count) : this.d.k(ssoid, startTime, endTime);
        }
        String str = dataReadOption.getSortOrder() == 0 ? " asc " : " desc ";
        String strB = e4l.b(groupUnitType, 0, DBTableConstants.SleepIndexTable.TABLE_NAME);
        String str2 = " data_created_timestamp " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, startTime, endTime, strB, str2, deviceUniqueId);
        wm4.a("SleepIndexStore", "readSleepStatData aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid);
        return this.d.l(supportSQLiteQueryN);
    }

    public final SupportSQLiteQuery n(String str, long j, long j2, String str2, String str3, String str4) {
        String str5;
        Object[] objArr = {str, Long.valueOf(j), Long.valueOf(j2)};
        if (TextUtils.isEmpty(str4)) {
            str5 = "ssoid = ? and data_created_timestamp between ? and ?";
        } else {
            objArr = new Object[]{str, str4, Long.valueOf(j), Long.valueOf(j2)};
            str5 = "ssoid = ? and device_unique_id = ? and data_created_timestamp between ? and ?";
        }
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.SleepIndexTable.TABLE_NAME).columns(new String[]{"ssoid", "device_unique_id", "data_created_timestamp", "device_name", "avg(case when avg_sleep_spo2 > 0 then avg_sleep_spo2 end) as avg_sleep_spo2", "avg(case when avg_sleep_heart_rate > 0 then avg_sleep_heart_rate end) as avg_sleep_heart_rate", "min(case when sleep_heart_rate_range_low > 0 then sleep_heart_rate_range_low end) as sleep_heart_rate_range_low", "max(case when sleep_heart_rate_range_high > 0 then sleep_heart_rate_range_high end) as sleep_heart_rate_range_high", "avg(case when avg_sleep_breath_range_low > 0 then avg_sleep_breath_range_low end) as avg_sleep_breath_range_low", "avg(case when avg_sleep_breath_range_high > 0 then avg_sleep_breath_range_high end) as avg_sleep_breath_range_high", "avg(case when basal_hrv > 0 then basal_hrv end) as basal_hrv", "min(case when hrv_reasonable_range_low > 0 then hrv_reasonable_range_low end) as hrv_reasonable_range_low", "max(case when hrv_reasonable_range_high > 0 then hrv_reasonable_range_high end) as hrv_reasonable_range_high", "min(case when min_hrv > 0 then min_hrv end) as min_hrv", "max(case when max_hrv > 0 then max_hrv end) as max_hrv", "avg(case when basal_breathe > 0 then basal_breathe end) as basal_breathe", "min(case when breathe_reasonable_range_low > 0 then breathe_reasonable_range_low end) as breathe_reasonable_range_low", "max(case when breathe_reasonable_range_high > 0 then breathe_reasonable_range_high end) as breathe_reasonable_range_high", "min(case when heart_rate_reasonable_range_low > 0 then heart_rate_reasonable_range_low end) as heart_rate_reasonable_range_low", "max(case when heart_rate_reasonable_range_high > 0 then heart_rate_reasonable_range_high end) as heart_rate_reasonable_range_high", "avg(case when sleep_recovery_rate > 0 and sleep_recovery_rate < 101 then sleep_recovery_rate end) as sleep_recovery_rate", "avg(case when sleep_recovery_diff_value > 0 then sleep_recovery_diff_value end) as sleep_recovery_diff_value", "sync_status", "modified_timestamp", "updated", DBTableConstants.SleepIndexTable.HAS_HEART_RATE_WARNING, DBTableConstants.SleepIndexTable.HEART_RATE_WARNING_LABEL, DBTableConstants.SleepIndexTable.SLEEP_BED_TIME_DATA}).groupBy(str2).orderBy(str3).selection(str5, objArr).create();
    }
}
