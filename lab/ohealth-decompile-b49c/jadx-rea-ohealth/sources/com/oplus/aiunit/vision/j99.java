package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class j99 extends e8k<DBHeartRateDataStat, HeartRateDataStat> {
    public final o89 d = this.c.Z();

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBHeartRateDataStat> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_HEART_RATE_COUNT);
        for (DBHeartRateDataStat dBHeartRateDataStat : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_HEART_RATE_COUNT).f(dBHeartRateDataStat.getDate()).b(Element.ELEMENT_AVERAGE, dBHeartRateDataStat.getAverageHeartRate()).b(Element.ELEMENT_MAX, dBHeartRateDataStat.getMaxHeartRate()).b(Element.ELEMENT_MIN, dBHeartRateDataStat.getMinHeartRate()).c(Element.ELEMENT_REST_HR, dBHeartRateDataStat.getRestHeartRate()).c(Element.ELEMENT_SLEEP_BASE_HR, dBHeartRateDataStat.getSleepBaseHeartRate()).c(Element.ELEMENT_WALK_AVG_HR, dBHeartRateDataStat.getWalkAvgHeartRate()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<HeartRateDataStat> g(List<DBHeartRateDataStat> list, DataReadOption dataReadOption) {
        return i25.a.n(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBHeartRateDataStat> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        wm4.c("HeartRateStatStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime + ", group:" + groupUnitType);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("HeartRateStatStore", sb.toString());
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        if (groupUnitType < 1) {
            return this.d.e(ssoid, i, i2);
        }
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        String strA = e4l.a(groupUnitType);
        String str2 = " date " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, strA, str2);
        wm4.a("HeartRateStatStore", "readHRStatData aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid);
        List<DBHeartRateDataStat> listR = this.d.r(supportSQLiteQueryN);
        if (l80.b(listR)) {
            return null;
        }
        wm4.a("HeartRateStatStore", "readHRStatData aggregate result size:" + listR.size() + ", group:" + groupUnitType + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        for (DBHeartRateDataStat dBHeartRateDataStat : listR) {
            dBHeartRateDataStat.setWalkAvgHeartRate(dBHeartRateDataStat.getWalkAvgHeartRate() / Math.max(dBHeartRateDataStat.getSyncStatus(), 1));
            dBHeartRateDataStat.setSleepBaseHeartRate(dBHeartRateDataStat.getSleepBaseHeartRate() / Math.max(dBHeartRateDataStat.getUpdated(), 1));
            dBHeartRateDataStat.setRestHeartRate(dBHeartRateDataStat.getRestHeartRate() / Math.max((int) dBHeartRateDataStat.getModifiedTimestamp(), 1));
            try {
                JSONObject jSONObject = !TextUtils.isEmpty(dBHeartRateDataStat.getMetadata()) ? new JSONObject(dBHeartRateDataStat.getMetadata()) : new JSONObject();
                if (!cgl.p(Integer.valueOf((int) dBHeartRateDataStat.getHeartRateDataStatId()))) {
                    cgl.B(jSONObject, HeartRateDataStat.QUIET_HR_MAX, (int) dBHeartRateDataStat.getHeartRateDataStatId());
                }
                if (!TextUtils.isEmpty(dBHeartRateDataStat.getClientDataId())) {
                    cgl.C(jSONObject, HeartRateDataStat.QUIET_HR_MIN, dBHeartRateDataStat.getClientDataId());
                }
                dBHeartRateDataStat.setMetadata(jSONObject.toString());
            } catch (Exception e) {
                wm4.b("HeartRateStatStore", "Exception rest HR e = " + e.getMessage());
            }
        }
        wm4.a("HeartRateStatStore", "read data group:" + groupUnitType + ", result:" + listR);
        return listR;
    }

    public final SupportSQLiteQuery n(String str, int i, int i2, String str2, String str3) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBHeartRateDataStatTable.TABLE_NAME).columns(new String[]{"timezone", "ssoid", "device_unique_id", "date", "max(case when rest_hr >= 40 then rest_hr else 0 end) as _id", "min(case when rest_hr >= 40 then rest_hr else null end) as client_data_id", "max(max_hr) as max_hr", "min(min_hr) as min_hr", "avg(average_hr) as average_hr", "sum(rest_hr) as rest_hr", "sum(walk_avg_hr) as walk_avg_hr", "sum(sleep_base_hr) as sleep_base_hr", "metadata", "sum(case when walk_avg_hr >= 40 then 1 else 0 end) as sync_status", "sum(case when rest_hr >= 40 then 1 else 0 end) as modified_timestamp", "sum(case when sleep_base_hr >= 40 then 1 else 0 end) as updated"}).groupBy(str2).orderBy(str3).selection("ssoid = ? and date between ? and ?", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }

    public SupportSQLiteQuery o(String str, long j, long j2, int i, String str2, String str3, int i2) {
        char c;
        String str4;
        String[] strArr = {"0 as _id", "ssoid", "device_type", "device_unique_id", i + " as date", "max(heart_rate_value) as max_hr", "min(heart_rate_value) as min_hr", "avg(heart_rate_value) as average_hr", "sync_status", "0 as modified_timestamp", "updated"};
        if (1 == i2) {
            c = 11;
            strArr = new String[]{"0 as _id", "ssoid", "device_type", "device_unique_id", i + " as date", "min(case when heart_rate_type = '1' then heart_rate_value end) as rest_hr", "avg(case when heart_rate_type = '4' then heart_rate_value end) as walk_avg_hr", "avg(case when heart_rate_type = '5' then heart_rate_value end) as sleep_base_hr", "sync_status", "0 as modified_timestamp", "updated"};
            str4 = " in (1,4,5)";
        } else {
            c = 11;
            str4 = " in (0,1,2,3,7,6,4,5)";
        }
        if (3 == i2) {
            strArr = new String[12];
            strArr[0] = "0 as _id";
            strArr[1] = "ssoid";
            strArr[2] = "device_type";
            strArr[3] = "device_unique_id";
            strArr[4] = i + " as date";
            strArr[5] = "max(case when heart_rate_type = '3' then heart_rate_value end) as max_hr";
            strArr[6] = "min(case when heart_rate_type = '3' then heart_rate_value end) as min_hr";
            strArr[7] = "max(case when heart_rate_type = '6' then heart_rate_value end) as average_hr";
            strArr[8] = "min(case when heart_rate_type = '6' then heart_rate_value end) as sync_status";
            strArr[9] = "avg(case when heart_rate_type = '4' then heart_rate_value end) as rest_hr";
            strArr[10] = "avg(case when heart_rate_type = '5' then heart_rate_value end) as updated";
            strArr[c] = "data_created_timestamp as modified_timestamp";
            str4 = " in (3,6,4,5)";
        }
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBHeartRateTable.TABLE_NAME).columns(strArr).groupBy(str2).orderBy("data_created_timestamp" + str3).selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1 and heart_rate_type" + str4, new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }
}
