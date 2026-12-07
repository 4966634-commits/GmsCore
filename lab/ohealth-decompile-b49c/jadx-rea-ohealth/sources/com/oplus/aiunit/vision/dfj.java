package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class dfj extends e8k<DBSleepDataStat, SleepDataStat> {
    public final gej d = this.c.F0();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<SleepDataStat> list) {
        return q(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBSleepDataStat> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_SLEEP_COUNT);
        ConcurrentHashMap<Integer, String> concurrentHashMapP = p(dataReadOption);
        for (DBSleepDataStat dBSleepDataStat : list) {
            DataPoint.b bVarC = DataPoint.builder(DataType.TYPE_SLEEP_COUNT).f(dBSleepDataStat.getDate()).c(Element.ELEMENT_SLEEP_SCORE, cgl.w(dBSleepDataStat.getCheckedSleepScore()) > 0 ? dBSleepDataStat.getCheckedSleepScore().intValue() : cgl.w(dBSleepDataStat.getSleepScore())).c(Element.ELEMENT_FALL_ASLEEP, (int) dBSleepDataStat.getFallAsleep()).c(Element.ELEMENT_SLEEP_OUT, (int) dBSleepDataStat.getSleepOut()).b(Element.ELEMENT_TOTAL, dBSleepDataStat.getTotalSleepTime()).c(Element.ELEMENT_TOTAL_DEEP_SLEEP_TIME, (int) dBSleepDataStat.getTotalDeepSleepTime()).c(Element.ELEMENT_TOTAL_LIGHTLY_SLEEP_TIME, (int) dBSleepDataStat.getTotalLightlySleepTime()).c(Element.ELEMENT_TOTAL_WAKE_UP_TIME, (int) dBSleepDataStat.getTotalWakeUpTime()).c(Element.ELEMENT_TOTAL_REM_TIME, (int) dBSleepDataStat.getTotalRemTime());
            String str = concurrentHashMapP.get(Integer.valueOf(dBSleepDataStat.getDate()));
            if (str != null) {
                bVarC.d(Element.ELEMENT_SLEEP_DAY_FRAGS, str);
            }
            bVarBuilder.a(bVarC.a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SleepDataStat> g(List<DBSleepDataStat> list, DataReadOption dataReadOption) {
        return i25.a.G(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSleepDataStat> k(DataReadOption dataReadOption) {
        dfj dfjVar;
        SupportSQLiteQuery supportSQLiteQueryN;
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int aggregateType = dataReadOption.getAggregateType();
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        wm4.c("SleepStatStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime + ", groupUnitType:" + groupUnitType + ", aggregateType:" + aggregateType + ", who is:" + ssoid);
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        boolean z = (endTime > startTime + 2592000000L && count <= 0) || count > 30;
        if (groupUnitType < 1) {
            return this.d.e(ssoid, i, i2);
        }
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        String strA = e4l.a(groupUnitType);
        String str2 = " date " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        if (1 == aggregateType) {
            dfjVar = this;
            supportSQLiteQueryN = dfjVar.o(ssoid, i, i2, strA, str2, z);
        } else {
            dfjVar = this;
            supportSQLiteQueryN = dfjVar.n(ssoid, i, i2, strA, str2, z);
        }
        wm4.a("SleepStatStore", "readSleepStatData aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid);
        return dfjVar.d.j(supportSQLiteQueryN);
    }

    public final SupportSQLiteQuery n(String str, int i, int i2, String str2, String str3, boolean z) {
        String[] strArr = {"_id", "ssoid", "device_unique_id", "date", "timezone", "avg(fall_asleep) as fall_asleep", "avg(sleep_out) as sleep_out", "avg(total_sleep_time) as total_sleep_time", "avg(total_deep_sleep_time) as total_deep_sleep_time", "avg(total_rem_time) as total_rem_time", "avg(total_lightly_sleep_time) as total_lightly_sleep_time", "avg(total_wake_up_time) as total_wake_up_time", "avg(sleep_score) as sleep_score", "avg(checked_sleep_score) as checked_sleep_score", "metadata", "sync_status", "modified_timestamp", "updated"};
        if (z) {
            strArr = new String[]{"ssoid", "device_unique_id", "date", "timezone", "avg(fall_asleep) as fall_asleep", "avg(sleep_out) as sleep_out", "avg(total_sleep_time) as total_sleep_time", "avg(total_deep_sleep_time) as total_deep_sleep_time", "avg(total_rem_time) as total_rem_time", "avg(total_lightly_sleep_time) as total_lightly_sleep_time", "avg(total_wake_up_time) as total_wake_up_time", "avg(sleep_score) as sleep_score", "avg(checked_sleep_score) as checked_sleep_score", "sync_status", "modified_timestamp", "updated"};
        }
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBSleepDataStatTable.TABLE_NAME).columns(strArr).groupBy(str2).orderBy(str3).selection("ssoid = ? and date between ? and ? and total_sleep_time > 0", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }

    public final SupportSQLiteQuery o(String str, int i, int i2, String str2, String str3, boolean z) {
        String[] strArr = {"_id", "ssoid", "device_unique_id", "date", "timezone", "avg(fall_asleep) as fall_asleep", "avg(sleep_out) as sleep_out", "sum(total_sleep_time) as total_sleep_time", "sum(total_deep_sleep_time) as total_deep_sleep_time", "sum(total_rem_time) as total_rem_time", "sum(total_lightly_sleep_time) as total_lightly_sleep_time", "sum(total_wake_up_time) as total_wake_up_time", "avg(sleep_score) as sleep_score", "avg(checked_sleep_score) as checked_sleep_score", "metadata", "sync_status", "modified_timestamp", "updated"};
        if (z) {
            strArr = new String[]{"ssoid", "device_unique_id", "date", "timezone", "avg(fall_asleep) as fall_asleep", "avg(sleep_out) as sleep_out", "sum(total_sleep_time) as total_sleep_time", "sum(total_deep_sleep_time) as total_deep_sleep_time", "sum(total_rem_time) as total_rem_time", "sum(total_lightly_sleep_time) as total_lightly_sleep_time", "sum(total_wake_up_time) as total_wake_up_time", "avg(sleep_score) as sleep_score", "avg(checked_sleep_score) as checked_sleep_score", "sync_status", "modified_timestamp", "updated"};
        }
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBSleepDataStatTable.TABLE_NAME).columns(strArr).groupBy(str2).orderBy(str3).selection("ssoid = ? and date between ? and ? and total_sleep_time > 0", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }

    public final ConcurrentHashMap<Integer, String> p(DataReadOption dataReadOption) {
        List<DBSleepDayStat> listN = this.c.A0().n(dataReadOption.getSsoid(), h55.i(dataReadOption.getStartTime()), h55.i(dataReadOption.getEndTime()), dataReadOption.getSortOrder());
        ConcurrentHashMap<Integer, String> concurrentHashMap = new ConcurrentHashMap<>();
        if (!l80.b(listN)) {
            for (DBSleepDayStat dBSleepDayStat : listN) {
                if (!l80.a(dBSleepDayStat.getSleepDayFrgDataList())) {
                    concurrentHashMap.put(Integer.valueOf(dBSleepDayStat.getDate()), dBSleepDayStat.getSleepDayFrgDataList());
                }
            }
        }
        return concurrentHashMap;
    }

    public final boolean q(List<? extends SportHealthData> list) throws Throwable {
        List listD = nk8.d(nk8.g(list), DBSleepDataStat.class);
        if (l80.b(listD)) {
            wm4.d("SleepStatStore", "saveOneStatData data is null!");
            return false;
        }
        wm4.c("SleepStatStore", "saveOneStatData save sleepStats: " + listD);
        ((bfj) uck.b(1011)).g(new ArrayList(listD), false, true);
        return true;
    }
}
