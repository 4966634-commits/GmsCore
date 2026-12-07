package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.stress.DBStressDataStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class xol extends e8k<DBStressDataStat, StressDataStat> {
    public final fol d = this.c.V0();

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBStressDataStat> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_PRESSURE_COUNT);
        for (DBStressDataStat dBStressDataStat : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_PRESSURE_COUNT).f(dBStressDataStat.getDate()).b(Element.ELEMENT_AVERAGE, dBStressDataStat.getAverageStress()).b(Element.ELEMENT_MAX, dBStressDataStat.getMaxStress()).b(Element.ELEMENT_MIN, dBStressDataStat.getMinStress()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<StressDataStat> g(List<DBStressDataStat> list, DataReadOption dataReadOption) {
        return i25.a.Q(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBStressDataStat> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        wm4.c("StressStatStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("StressStatStore", sb.toString());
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
        wm4.a("StressStatStore", "readStressStatData aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid);
        return this.d.n(supportSQLiteQueryN);
    }

    public final SupportSQLiteQuery n(String str, int i, int i2, String str2, String str3) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBStressDataStatTable.TABLE_NAME).columns(new String[]{"_id", "ssoid", "device_unique_id", "date", "timezone", "max(max_hr) as max_hr", "min(min_hr) as min_hr", "avg(average_hr) as average_hr", "sum(relax_stress_total_time) as relax_stress_total_time", "sum(normal_stress_total_time) as normal_stress_total_time", "sum(middle_stress_total_time) as middle_stress_total_time", "sum(high_stress_total_time) as high_stress_total_time", "metadata", "sync_status", "modified_timestamp", "updated"}).groupBy(str2).orderBy(str3).selection("ssoid = ? and date between ? and ?", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }
}
