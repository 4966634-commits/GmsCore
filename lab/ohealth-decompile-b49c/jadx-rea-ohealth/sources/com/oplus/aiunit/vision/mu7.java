package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.fitness.FitCourse;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.fitness.DBFitCourse;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class mu7 extends e8k<DBFitCourse, FitCourse> {
    public final au7 d = this.c.K();

    @Override // com.oplus.aiunit.vision.e8k
    public List<FitCourse> g(List<DBFitCourse> list, DataReadOption dataReadOption) {
        return i25.a.l(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBFitCourse> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        String dataId = dataReadOption.getDataId();
        wm4.c("FitCourseStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + dataReadOption.getStartTime() + Consistents.SPLIT_DOS + dataReadOption.getEndTime());
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("FitCourseStore", sb.toString());
        ArrayList arrayList = new ArrayList();
        if (dataId == null) {
            return this.d.f(ssoid, dataReadOption.getReadSportMode());
        }
        arrayList.add(this.d.e(ssoid, dataId));
        return arrayList;
    }
}
