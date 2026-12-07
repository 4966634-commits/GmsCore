package com.oplus.aiunit.vision;

import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.DisturbSleepStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBDisturbSleepStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/* loaded from: classes8.dex */
public class if6 extends e8k<DBDisturbSleepStat, DisturbSleepStat> {
    public final ye6 d = this.c.F();

    public static SupportSQLiteQuery o(String str, int i, long j, int i2, int i3) {
        String str2 = i2 == 0 ? " asc" : " desc";
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DisturbSleep.STAT_TABLE_NAME).groupBy(e4l.a(i3) + ", package_name").orderBy("date" + str2).selection("ssoid = ? and date between ? and ?", new Object[]{str, Integer.valueOf(i), Long.valueOf(j)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<DisturbSleepStat> list) {
        if (l80.b(list)) {
            wm4.d("DisturbSleepStatStore", "save data list is null or empty!");
            return 0;
        }
        TreeSet treeSet = new TreeSet();
        ArrayList arrayList = new ArrayList();
        for (DisturbSleepStat disturbSleepStat : list) {
            DBDisturbSleepStat dBDisturbSleepStat = new DBDisturbSleepStat();
            dBDisturbSleepStat.setSsoid(disturbSleepStat.getSsoid());
            dBDisturbSleepStat.setDate(disturbSleepStat.getDate());
            dBDisturbSleepStat.setPackageName(disturbSleepStat.getPackageName());
            dBDisturbSleepStat.setAppName(disturbSleepStat.getAppName());
            dBDisturbSleepStat.setTotalDuration(disturbSleepStat.getTotalDuration());
            dBDisturbSleepStat.setLunchCount(disturbSleepStat.getLunchCount());
            dBDisturbSleepStat.setTimezone(disturbSleepStat.getTimezone());
            arrayList.add(dBDisturbSleepStat);
            treeSet.add(Integer.valueOf(disturbSleepStat.getDate()));
        }
        wm4.c("DisturbSleepStatStore", "saveSportHealthData size is " + arrayList.size());
        ArrayList arrayList2 = new ArrayList(treeSet);
        this.d.k(new SimpleSQLiteQuery("delete from DBDisturbSleepStat where ssoid = " + list.get(0).getSsoid() + " and date in (" + n(arrayList2) + ")"));
        return !this.d.a(arrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DisturbSleepStat> g(List<DBDisturbSleepStat> list, DataReadOption dataReadOption) {
        return i25.a.i(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBDisturbSleepStat> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int sortOrder = dataReadOption.getSortOrder();
        int groupUnitType = dataReadOption.getGroupUnitType();
        wm4.c("DisturbSleepStatStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("DisturbSleepStatStore", sb.toString());
        return this.d.i(o(ssoid, h55.i(startTime), h55.i(endTime), sortOrder, groupUnitType));
    }

    public final String n(List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).toString());
            if (i < list.size() - 1) {
                sb.append(Consistents.SPLIT_DOS);
            }
        }
        return sb.toString();
    }
}
