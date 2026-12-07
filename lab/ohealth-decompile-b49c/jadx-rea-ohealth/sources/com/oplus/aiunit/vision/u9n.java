package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.fitness.FitCourse;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.fitness.DBThirdPartFitCourse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class u9n extends e8k<DBThirdPartFitCourse, FitCourse> {
    public final v9n d = this.c.Y0();

    @Override // com.oplus.aiunit.vision.e8k
    public List<FitCourse> g(List<DBThirdPartFitCourse> list, DataReadOption dataReadOption) {
        return i25.a.R(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBThirdPartFitCourse> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        String dataId = dataReadOption.getDataId();
        ArrayList arrayList = new ArrayList();
        if (dataId == null) {
            return this.d.f(ssoid, dataReadOption.getReadSportMode());
        }
        arrayList.add(this.d.e(ssoid, dataId));
        return arrayList;
    }
}
