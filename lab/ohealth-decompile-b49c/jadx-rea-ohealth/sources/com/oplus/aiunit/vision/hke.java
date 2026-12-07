package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.PhysicalFitness;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBPhysicalFitness;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes8.dex */
public class hke extends e8k<DBPhysicalFitness, PhysicalFitness> {
    public final yje d = this.c.k0();

    @Override // com.oplus.aiunit.vision.e8k
    public List<PhysicalFitness> g(List<DBPhysicalFitness> list, DataReadOption dataReadOption) {
        return i25.a.x(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBPhysicalFitness> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        int sortOrder = dataReadOption.getSortOrder();
        wm4.c("PhysicalFitnessStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + dataReadOption.getStartTime() + Consistents.SPLIT_DOS + dataReadOption.getEndTime());
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("PhysicalFitnessStore", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" modified_Time_stamp ");
        sb2.append(sortOrder == 0 ? "asc" : DBHealthReviewPlan.DESC);
        String string = sb2.toString();
        if (count > 0) {
            string = string + " limit " + count;
        }
        return this.d.b(n(ssoid, count, dataReadOption.getDataId(), string));
    }

    public final SupportSQLiteQuery n(String str, int i, String str2, String str3) {
        Object[] objArr;
        String str4;
        if (i > 0) {
            objArr = new Object[]{str};
            str4 = "ssoid = ?";
        } else {
            objArr = new Object[]{str, str2};
            str4 = "ssoid = ? and client_data_id = ?";
        }
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.PhysicalFitnessTable.TABLE_NAME).orderBy(str3).selection(str4, objArr).create();
    }
}
