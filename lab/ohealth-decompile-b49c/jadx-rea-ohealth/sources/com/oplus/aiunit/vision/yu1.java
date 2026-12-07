package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.bloodPressure.BloodPressure;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressure;
import com.heytap.databaseengineservice.sync.responsebean.DeleteBloodPressurePOJO;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class yu1 extends e8k<DBBloodPressure, BloodPressure> {
    public final st1 d = this.c.p();

    public yu1() {
        this.b = new hu1();
    }

    private static SupportSQLiteQuery o(String str, long j, long j2, int i, int i2) {
        String str2 = i2 == 0 ? " asc" : " desc";
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.BloodPressure.DETAIL_TABLE_NAME).groupBy(DBTableConstants.BloodPressure.MEASURE_TIMESTAMP).orderBy(DBTableConstants.BloodPressure.MEASURE_TIMESTAMP + str2).limit(String.valueOf(i)).selection("ssoid = ? and measure_timestamp between ? and ?  and deleted != 1", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(DataDeleteOption dataDeleteOption) {
        return n(dataDeleteOption) ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<BloodPressure> list) {
        wm4.c("BloodPressureStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBBloodPressure> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_BLOOD_PRESSURE);
        for (DBBloodPressure dBBloodPressure : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_BLOOD_PRESSURE).e(dBBloodPressure.getMeasureTimestamp()).c(Element.ELEMENT_TYPE, dBBloodPressure.getBpType()).c(Element.ELEMENT_BLOOD_PRESSURE_SYSTOLIC, dBBloodPressure.getSystolic()).c(Element.ELEMENT_BLOOD_PRESSURE_DIASTOLIC, dBBloodPressure.getDiastolic()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<BloodPressure> g(List<DBBloodPressure> list, DataReadOption dataReadOption) {
        return i25.a.e(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBBloodPressure> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int sortOrder = dataReadOption.getSortOrder();
        int count = dataReadOption.getCount();
        wm4.c("BloodPressureStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("BloodPressureStore", sb.toString());
        if (count <= 0) {
            return this.d.f(ssoid, startTime, endTime, sortOrder);
        }
        List<DBBloodPressure> listI = this.d.i(o(ssoid, startTime, endTime, count, sortOrder));
        if (!l80.b(listI)) {
            wm4.c("BloodPressureStore", "readActual listData size is " + listI.size() + ", startTime = " + startTime + ", endTime = " + endTime);
        }
        return listI;
    }

    public final boolean n(DataDeleteOption dataDeleteOption) {
        List<String> weightIdList = dataDeleteOption.getWeightIdList();
        if (l80.b(weightIdList)) {
            wm4.d("BloodPressureStore", "deleteData ids is null or empty");
            return false;
        }
        String strSubstring = weightIdList.get(0).substring(0, weightIdList.get(0).indexOf("_"));
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList3 = new CopyOnWriteArrayList();
        for (String str : weightIdList) {
            int iIndexOf = str.indexOf("_");
            int iLastIndexOf = str.lastIndexOf("_");
            String strSubstring2 = str.substring(iIndexOf + 1, iLastIndexOf);
            long jZ = cgl.z(str.substring(iLastIndexOf + 1));
            copyOnWriteArrayList.add(strSubstring2);
            copyOnWriteArrayList2.add(Long.valueOf(jZ));
            copyOnWriteArrayList3.add(new DeleteBloodPressurePOJO(strSubstring2, jZ));
        }
        List<DBBloodPressure> listM = this.d.m(strSubstring, copyOnWriteArrayList, copyOnWriteArrayList2);
        if (l80.b(listM)) {
            wm4.d("BloodPressureStore", "deleteData dbBloodPressureList is null or empty");
            return false;
        }
        try {
            return new l1m().M(copyOnWriteArrayList3, listM);
        } catch (Exception e) {
            wm4.b("BloodPressureStore", "deleteData e = " + e.getMessage());
            return false;
        }
    }
}
