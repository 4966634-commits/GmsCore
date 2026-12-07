package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturationDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class gt1 extends e8k<DBBloodOxygenSaturationDataStat, BloodOxygenSaturationDataStat> {
    public final os1 d = this.c.o();

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBBloodOxygenSaturationDataStat> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_BLOOD_OXYGEN_COUNT);
        for (DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStat : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_BLOOD_OXYGEN_COUNT).f(dBBloodOxygenSaturationDataStat.getDate()).b(Element.ELEMENT_AVERAGE, dBBloodOxygenSaturationDataStat.getAverageBloodOxygenSaturation()).b(Element.ELEMENT_MAX, dBBloodOxygenSaturationDataStat.getMaxBloodOxygenSaturation()).b(Element.ELEMENT_MIN, dBBloodOxygenSaturationDataStat.getMinBloodOxygenSaturation()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<BloodOxygenSaturationDataStat> g(List<DBBloodOxygenSaturationDataStat> list, DataReadOption dataReadOption) {
        return i25.a.L(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBBloodOxygenSaturationDataStat> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        wm4.c("BloodOxygenSaturationStatStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("BloodOxygenSaturationStatStore", sb.toString());
        if (groupUnitType < 1) {
            return this.d.e(ssoid, i, i2);
        }
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        String strA = e4l.a(groupUnitType);
        String str = " date " + (dataReadOption.getSortOrder() == 0 ? " asc" : " desc");
        if (count > anchor) {
            str = str + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, strA, str);
        wm4.a("BloodOxygenSaturationStatStore", "aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid);
        return this.d.p(supportSQLiteQueryN);
    }

    public final SupportSQLiteQuery n(String str, int i, int i2, String str2, String str3) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBBloodOxygenSaturationDataStatTable.TABLE_NAME).columns(new String[]{"_id", "ssoid", "device_unique_id", "date", "timezone", "max(max_blood_oxygen_saturation) as max_blood_oxygen_saturation", "min(min_blood_oxygen_saturation) as min_blood_oxygen_saturation", "avg(average_blood_oxygen_saturation) as average_blood_oxygen_saturation", DBTableConstants.DBBloodOxygenSaturationDataStatTable.BLOOD_OXYGEN_SATURATION_DROP, "sum(low_blood_oxygen_saturation_total_time) as low_blood_oxygen_saturation_total_time", "sum(low_blood_oxygen_saturation_day) as low_blood_oxygen_saturation_day", "metadata", "sync_status", "modified_timestamp", "updated"}).groupBy(str2).orderBy(str3).selection("ssoid = ? and date between ? and ? and min_blood_oxygen_saturation > 0 and max_blood_oxygen_saturation >= min_blood_oxygen_saturation", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }
}
