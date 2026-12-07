package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import java.util.List;

/* loaded from: classes8.dex */
public class lo0 extends j8<DBAssessmentRecord> {
    public final yn0 e;

    public lo0() {
        super(DBAssessmentRecord.class);
        this.e = this.c.k();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBAssessmentRecord> list) {
        this.e.a(list);
        wm4.c("AssessmentRecordMerge", "insertData() changed!");
        z12.f(this.b, 16, (list == null || list.isEmpty()) ? null : list.get(0).getSsoid());
        return true;
    }
}
