package com.oplus.aiunit.vision;

import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class ht1 extends e8k<DBBloodOxygenSaturation, BloodOxygenSaturation> {
    public final vr1 d = this.c.n();

    public ht1() {
        this.b = new ms1();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<BloodOxygenSaturation> list) {
        wm4.c("BloodOxygenSaturationStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBBloodOxygenSaturation> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_BLOOD_OXYGEN);
        for (DBBloodOxygenSaturation dBBloodOxygenSaturation : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_BLOOD_OXYGEN).e(dBBloodOxygenSaturation.getDataCreatedTimestamp()).c(Element.ELEMENT_BLOOD_OXYGEN, dBBloodOxygenSaturation.getBloodOxygenSaturationValue()).c(Element.ELEMENT_TYPE, dBBloodOxygenSaturation.getBloodOxygenSaturationType()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<BloodOxygenSaturation> g(List<DBBloodOxygenSaturation> list, DataReadOption dataReadOption) {
        return i25.a.K(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBBloodOxygenSaturation> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int readHealthDataType = dataReadOption.getReadHealthDataType();
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        int sortOrder = dataReadOption.getSortOrder();
        wm4.c("BloodOxygenSaturationStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("BloodOxygenSaturationStore", sb.toString());
        ArrayList arrayList = new ArrayList();
        if (readHealthDataType == 1 || readHealthDataType == 0 || readHealthDataType == 2) {
            arrayList.add(1);
            arrayList.add(0);
            arrayList.add(2);
        } else if (readHealthDataType == 3) {
            arrayList.add(3);
        } else if (readHealthDataType == 4) {
            arrayList.add(4);
        } else {
            arrayList.add(1);
            arrayList.add(0);
            arrayList.add(2);
            arrayList.add(3);
            arrayList.add(10);
        }
        return count > 0 ? this.d.m(ssoid, startTime, endTime, 1, count, arrayList, sortOrder) : this.d.n(ssoid, startTime, endTime, 1, arrayList, sortOrder);
    }
}
