package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.relax.RelaxStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.relax.DBRelaxStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class jug extends e8k<DBRelaxStat, RelaxStat> {
    public final ytg d = this.c.t0();

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBRelaxStat> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_RELAX_COUNT);
        Iterator<DBRelaxStat> it = list.iterator();
        while (it.hasNext()) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_RELAX_COUNT).f(r0.getDate()).c(Element.ELEMENT_DURATION, (int) it.next().getTotalDuration()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<RelaxStat> g(List<DBRelaxStat> list, DataReadOption dataReadOption) {
        return i25.a.C(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBRelaxStat> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int readHealthDataType = dataReadOption.getReadHealthDataType();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        wm4.c("RelaxStatStore", "readSportHealthData: type is " + readHealthDataType + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("RelaxStatStore", sb.toString());
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        if (groupUnitType < 1) {
            return this.d.e(ssoid, i, i2);
        }
        String strA = e4l.a(groupUnitType);
        wm4.a("RelaxStatStore", "readRelaxStatData groupby:" + strA);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" date ");
        sb2.append(dataReadOption.getSortOrder() == 0 ? " asc" : " desc");
        String string = sb2.toString();
        if (count > anchor) {
            string = string + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, readHealthDataType, strA, string);
        wm4.a("RelaxStatStore", "readRelaxStatData query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid);
        return this.d.o(supportSQLiteQueryN);
    }

    public final SupportSQLiteQuery n(String str, int i, int i2, int i3, String str2, String str3) {
        String str4;
        String str5;
        if (-2 == i3 || Arrays.asList(1, 2, 3).contains(Integer.valueOf(i3))) {
            str4 = " = " + i3;
            str5 = str2;
        } else {
            str5 = "type," + str2;
            str4 = " in (1,2,3)";
        }
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBRelaxStatTable.TABLE_NAME).columns(new String[]{"_id", "ssoid", "date", "timezone", "type", "extension", "display", "sync_status", "modified_timestamp", "updated", "sum(total_duration) as total_duration", "sum(total_counts) as total_counts"}).groupBy(str5).orderBy(str3).selection("ssoid = ? and date between ? and ? and type" + str4, new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }
}
