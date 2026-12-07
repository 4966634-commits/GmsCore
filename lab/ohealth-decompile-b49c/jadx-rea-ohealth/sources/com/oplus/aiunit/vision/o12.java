package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.BreathRate;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBBreathRate;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes8.dex */
public class o12 extends e8k<DBBreathRate, BreathRate> {
    public final r02 d = this.c.u();

    public o12() {
        this.b = new f12();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<BreathRate> list) {
        wm4.c("BreathRateStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<BreathRate> g(List<DBBreathRate> list, DataReadOption dataReadOption) {
        return i25.a.g(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBBreathRate> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int sortOrder = dataReadOption.getSortOrder();
        wm4.c("BreathRateStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("BreathRateStore", sb.toString());
        if (groupUnitType < 1) {
            return count > 0 ? this.d.c(ssoid, startTime, endTime, 1, sortOrder, count) : this.d.l(ssoid, startTime, endTime, 1, sortOrder);
        }
        String str = sortOrder == 0 ? " asc" : " desc";
        String strB = e4l.b(groupUnitType, dataReadOption.getGroupUnitSize(), DBTableConstants.BreathRateTable.TABLE_NAME);
        String str2 = " start_time " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        return this.d.m(n(ssoid, startTime, endTime, strB, str2));
    }

    public final SupportSQLiteQuery n(String str, long j, long j2, String str2, String str3) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.BreathRateTable.TABLE_NAME).columns(new String[]{"ssoid", "device_unique_iddevice_type", "data_created_timestamp", "max(value) as value", "min(value) as config", "display", "sync_status", "modified_timestamp", "updated"}).groupBy(!TextUtils.isEmpty(str2) ? str2 : null).orderBy(str3).selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }
}
