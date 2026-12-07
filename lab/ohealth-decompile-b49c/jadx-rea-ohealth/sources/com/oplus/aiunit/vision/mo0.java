package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public class mo0 extends e8k<DBAssessmentRecord, AssessmentRecord> {
    public final yn0 d = this.c.k();

    public mo0() {
        this.b = new lo0();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<AssessmentRecord> list) {
        wm4.c("AssessmentRecordStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<AssessmentRecord> g(List<DBAssessmentRecord> list, DataReadOption dataReadOption) {
        return i25.a.d(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBAssessmentRecord> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        int sortOrder = dataReadOption.getSortOrder();
        int[] intConditionArray = dataReadOption instanceof DataReadOptionV2 ? ((DataReadOptionV2) dataReadOption).getIntConditionArray() : null;
        wm4.c("AssessmentRecordStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime + ", intConditionArray: " + Arrays.toString(intConditionArray));
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("AssessmentRecordStore", sb.toString());
        return count > 0 ? intConditionArray != null ? this.d.j(ssoid, startTime, endTime, sortOrder, count, intConditionArray) : this.d.h(ssoid, startTime, endTime, sortOrder, count) : this.d.i(ssoid, startTime, endTime, sortOrder);
    }
}
