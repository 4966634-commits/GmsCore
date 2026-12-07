package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.OneTimeSportStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToLongFunction;

/* loaded from: classes8.dex */
public class yid extends e8k<DBOneTimeSportStat, OneTimeSportStat> {
    public final gid d = this.c.b1();

    @Override // com.oplus.aiunit.vision.e8k
    public List<OneTimeSportStat> g(List<DBOneTimeSportStat> list, DataReadOption dataReadOption) {
        return i25.a.w(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBOneTimeSportStat> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int readSportMode = dataReadOption.getReadSportMode();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        wm4.c("OneTimeSportStatStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("OneTimeSportStatStore", sb.toString());
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        if (groupUnitType < 1) {
            return this.d.e(ssoid, i, i2);
        }
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        String strA = e4l.a(groupUnitType);
        wm4.a("OneTimeSportStatStore", "readTrackStatData groupBy:" + strA);
        String str2 = " date " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        String str3 = str2;
        SupportSQLiteQuery supportSQLiteQueryO = o(ssoid, i, i2, readSportMode, strA, str3);
        wm4.a("OneTimeSportStatStore", "readTrackStatData query str:" + supportSQLiteQueryO.getQuery() + ", who is " + ssoid);
        List<DBOneTimeSportStat> listI = this.d.i(supportSQLiteQueryO);
        if (!p(groupUnitType, readSportMode)) {
            return listI;
        }
        DBOneTimeSportStat dBOneTimeSportStat = (DBOneTimeSportStat) Collections.max(this.d.i(o(ssoid, i, i2, readSportMode, e4l.a(4), str3)), Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.xid
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((DBOneTimeSportStat) obj).getMaxDuration();
            }
        }));
        DBOneTimeSportStat dBOneTimeSportStat2 = listI.get(0);
        dBOneTimeSportStat2.setMaxDuration(dBOneTimeSportStat.getMaxDuration());
        return Collections.singletonList(dBOneTimeSportStat2);
    }

    public final String n(int i) {
        return Arrays.asList(100, 101, 102, 104).contains(Integer.valueOf(i)) ? "max(max_duration) as max_duration" : "sum(total_duration) as max_duration";
    }

    public final SupportSQLiteQuery o(String str, int i, int i2, int i3, String str2, String str3) {
        String strE = e4l.e(i3);
        return SupportSQLiteQueryBuilder.builder(DBOneTimeSportStat.TABLE_NAME).columns(new String[]{"_id", "ssoid", "start_time", "end_time", "sport_mode", "sync_status", "timezone", "display", "modified_time", "updated", "date", "sum(total_steps) as total_steps", "sum(total_distance) as total_distance", "sum(total_calories) as total_calories", "sum(total_duration) as total_duration", "sum(total_altitude_offset) as total_altitude_offset", "sum(total_counts) as total_counts", "sum(total_abnormal_counts) as total_abnormal_counts", "min(fastest_pace) as fastest_pace", "max(longest_distance) as longest_distance", "max(ox_max) as ox_max", "min(british_fastest_pace) as british_fastest_pace", n(i3)}).groupBy(str2).orderBy(str3).selection("ssoid = ? and date between ? and ? and sport_mode" + strE, new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }

    public final boolean p(int i, int i2) {
        return i == 8 && !Arrays.asList(100, 101, 102, 104).contains(Integer.valueOf(i2));
    }
}
