package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.HearingHealthStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBHearingHealthStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class n19 extends e8k<DBHearingHealthStat, HearingHealthStat> {
    public final b19 d = this.c.X();

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<HearingHealthStat> list) {
        if (l80.b(list)) {
            wm4.d("HearingHealthStatStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("HearingHealthStatStore", "saveSportHealthData size is " + list.size());
        List listD = nk8.d(nk8.g(list), DBHearingHealthStat.class);
        boolean z = true;
        if (!l80.b(listD)) {
            Iterator it = listD.iterator();
            while (it.hasNext()) {
                if (!((m19) uck.b(1039)).e((DBHearingHealthStat) it.next(), false)) {
                    wm4.c("HearingHealthStatStore", "data save fail!");
                    z = false;
                }
            }
        }
        return z ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBHearingHealthStat> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_HEARING_HEALTH_COUNT);
        for (DBHearingHealthStat dBHearingHealthStat : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_HEARING_HEALTH_COUNT).f(dBHearingHealthStat.getDate()).b(Element.ELEMENT_AVERAGE, (float) dBHearingHealthStat.getAverageValue()).b(Element.ELEMENT_MAX, (float) dBHearingHealthStat.getMaxValue()).b(Element.ELEMENT_MIN, (float) dBHearingHealthStat.getMinValue()).c(Element.ELEMENT_DURATION, (int) (dBHearingHealthStat.getTotalDuration() / 1000)).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<HearingHealthStat> g(List<DBHearingHealthStat> list, DataReadOption dataReadOption) {
        return i25.a.r(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBHearingHealthStat> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        wm4.c("HearingHealthStatStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("HearingHealthStatStore", sb.toString());
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        if (groupUnitType < 1) {
            return this.d.e(ssoid, i, i2);
        }
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        String strA = e4l.a(groupUnitType);
        String str2 = " date " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, strA, str2);
        wm4.a("HearingHealthStatStore", "readStatData aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid);
        return this.d.d(supportSQLiteQueryN);
    }

    public final SupportSQLiteQuery n(String str, int i, int i2, String str2, String str3) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBHearingHealthStatTable.TABLE_NAME).columns(new String[]{"ssoid", "device_unique_id", "date", "timezone", "max(max_value) as max_value", "min(min_value) as min_value", "avg(average_value) as average_value", "sum(total_duration) as total_duration", "sum(exposure) as exposure", "extension", "sync_status", "modified_timestamp", "updated"}).groupBy(str2).orderBy(str3).selection("ssoid = ? and date between ? and ?", new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }
}
