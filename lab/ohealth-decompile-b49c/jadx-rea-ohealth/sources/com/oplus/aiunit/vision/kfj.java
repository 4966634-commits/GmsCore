package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.Sleep;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.store.merge.SleepMerge;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class kfj extends e8k<DBSleep, Sleep> {
    public final twi d = this.c.x0();

    public kfj() {
        this.b = new SleepMerge();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<Sleep> list) {
        wm4.c("SleepStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBSleep> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_SLEEP);
        for (DBSleep dBSleep : list) {
            DataPoint.b bVarC = DataPoint.builder(DataType.TYPE_SLEEP).e(dBSleep.getStartTimestamp()).f(dBSleep.getTimestamp()).c(Element.ELEMENT_SLEEP, dBSleep.getSleepState());
            if (dBSleep.getDeviceType() != null) {
                bVarC.c(Element.ELEMENT_DEVICE_TYPE, dBSleep.getDeviceType().intValue());
            }
            bVarBuilder.a(bVarC.a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<Sleep> g(List<DBSleep> list, DataReadOption dataReadOption) {
        return i25.a.E(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSleep> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        int sortOrder = dataReadOption.getSortOrder();
        String dataReadType = dataReadOption.getDataReadType();
        String deviceUniqueId = dataReadOption.getDeviceUniqueId();
        wm4.c("SleepStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime + ", dataReadType:" + dataReadType);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SleepStore", sb.toString());
        return !TextUtils.isEmpty(deviceUniqueId) ? count > 0 ? this.d.k(ssoid, deviceUniqueId, startTime, endTime, 1, count, sortOrder) : this.d.c(ssoid, deviceUniqueId, startTime, endTime, 1, sortOrder) : TextUtils.isEmpty(dataReadType) ? count > 0 ? this.d.m(ssoid, startTime, endTime, 1, count, sortOrder) : this.d.p(ssoid, startTime, endTime, 1, sortOrder) : count > 0 ? this.d.l(ssoid, startTime, endTime, count, sortOrder, dataReadType) : this.d.o(ssoid, startTime, endTime, sortOrder, dataReadType);
    }
}
