package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.fitness.FitPlan;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.fitness.DBFitPlan;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class xu7 extends e8k<DBFitPlan, FitPlan> {
    public final nu7 d = this.c.L();

    @Override // com.oplus.aiunit.vision.e8k
    public List<FitPlan> g(List<DBFitPlan> list, DataReadOption dataReadOption) {
        return i25.a.m(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBFitPlan> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        String dataId = dataReadOption.getDataId();
        wm4.c("FitPlanStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + dataReadOption.getStartTime() + Consistents.SPLIT_DOS + dataReadOption.getEndTime());
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("FitPlanStore", sb.toString());
        ArrayList arrayList = new ArrayList();
        if (dataId == null) {
            return this.d.f(ssoid, dataReadOption.getReadSportMode());
        }
        arrayList.add(this.d.e(ssoid, dataId));
        return arrayList;
    }
}
