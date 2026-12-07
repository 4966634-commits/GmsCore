package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.bloodPressure.BloodPressureStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressureStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class xu1 extends e8k<DBBloodPressureStat, BloodPressureStat> {
    public final ju1 d = this.c.q();
    public final st1 e = this.c.p();

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBBloodPressureStat> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_BLOOD_PRESSURE_COUNT);
        for (DBBloodPressureStat dBBloodPressureStat : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_BLOOD_PRESSURE_COUNT).f(dBBloodPressureStat.getDate()).c(Element.ELEMENT_TYPE, dBBloodPressureStat.getBpType()).c(Element.ELEMENT_BLOOD_PRESSURE_SYSTOLIC_MAX, dBBloodPressureStat.getMaxSystolic()).c(Element.ELEMENT_BLOOD_PRESSURE_SYSTOLIC_MIN, dBBloodPressureStat.getMinSystolic()).c(Element.ELEMENT_BLOOD_PRESSURE_DIASTOLIC_MAX, dBBloodPressureStat.getMaxDiastolic()).c(Element.ELEMENT_BLOOD_PRESSURE_DIASTOLIC_MIN, dBBloodPressureStat.getMinDiastolic()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<BloodPressureStat> g(List<DBBloodPressureStat> list, DataReadOption dataReadOption) {
        return i25.a.f(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBBloodPressureStat> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        int readSportMode = dataReadOption.getReadSportMode();
        wm4.c("BloodPressureStatStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("BloodPressureStatStore", sb.toString());
        if (groupUnitType < 1) {
            return this.d.e(ssoid, i, i2);
        }
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        if (groupUnitType == 3) {
            List<DBBloodPressureStat> listJ = this.e.j(o(ssoid, startTime, endTime, str));
            if (!l80.b(listJ)) {
                wm4.c("BloodPressureStatStore", "readActual listData size is " + listJ.size() + ", startTime = " + startTime + ", endTime = " + endTime);
            }
            return listJ;
        }
        String strA = e4l.a(groupUnitType);
        String str2 = " date " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, strA, str2, readSportMode);
        List<DBBloodPressureStat> listM = this.d.m(supportSQLiteQueryN);
        wm4.a("BloodPressureStatStore", "aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid + ", data:" + listM);
        return listM;
    }

    public final SupportSQLiteQuery n(String str, int i, int i2, String str2, String str3, int i3) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.BloodPressure.STAT_TABLE_NAME).columns(new String[]{"ssoid", "date", DBTableConstants.BloodPressure.BP_TYPE, "max(max_systolic) as max_systolic", "min(case when min_systolic > 0 then min_systolic end) as min_systolic", "avg(case when avg_systolic > 0 then avg_systolic end) as avg_systolic", "max(max_diastolic) as max_diastolic", "min(case when min_diastolic > 0 then min_diastolic end) as min_diastolic", "avg(case when avg_diastolic > 0 then avg_diastolic end) as avg_diastolic", "sum(normal_times) as normal_times", "sum(high_normal_times) as high_normal_times", "sum(mild_hypertension_times) as mild_hypertension_times", "sum(moderate_hypertension_times) as moderate_hypertension_times", "sum(severe_hypertension_times) as severe_hypertension_times", "sum(high_times) as high_times", "sum(low_times) as low_times", "sync_status", "modified_timestamp", "updated"}).groupBy(str2).orderBy(str3).selection("ssoid = ? and bp_type = ? and date between ? and ?", new Object[]{str, Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }

    public final SupportSQLiteQuery o(String str, long j, long j2, String str2) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.BloodPressure.DETAIL_TABLE_NAME).columns(new String[]{"ssoid", "measure_timestamp/1000 as date", "max(systolic) as max_systolic", "min(systolic) as min_systolic", "avg(systolic) as avg_systolic", "avg(diastolic) as avg_diastolic", "max(diastolic) as max_diastolic", "min(diastolic) as min_diastolic"}).groupBy(e4l.b(3, 60, DBTableConstants.BloodPressure.DETAIL_TABLE_NAME)).orderBy(DBTableConstants.BloodPressure.MEASURE_TIMESTAMP + str2).selection("ssoid = ? and measure_timestamp between ? and ? and display = 1 and bp_type in (0,2,1)", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }
}
