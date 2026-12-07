package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBTrackMetadata;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes8.dex */
public class qqn extends e8k<DBTrackMetadata, TrackMetadataStat> {
    public final dqn d = this.c.a1();

    private SupportSQLiteQuery p(String str, int i, int i2, int i3, String str2, String str3) {
        String strE = e4l.e(i3);
        return SupportSQLiteQueryBuilder.builder("DBTrackMetadata").columns(new String[]{"timezone", "extension", "count(distinct date) as date", "avg(case when abnormal_track = 0 then avg_pace end) as avg_pace", "start_timestamp", "sum(case when abnormal_track = 0 then total_steps end) as total_steps", "sum(case when abnormal_track = 0 then total_distance end) as total_distance", "sum(case when abnormal_track = 0 then total_calories end) as total_calories", "sum(case when abnormal_track = 0 then total_time end) as total_time", "sum(case when abnormal_track = 0 then total_climb end) as total_climb", "count(abnormal_track) as abnormal_track", "min(case when abnormal_track = 0 then best_pace end) as best_pace", "max(case when abnormal_track = 0 then max_vo2 end) as max_vo2"}).groupBy(str2).orderBy(str3).selection("ssoid = ? and date between ? and ? and sport_mode" + strE, new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<TrackMetadataStat> g(List<DBTrackMetadata> list, DataReadOption dataReadOption) {
        return i25.a.U(list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x00e2. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b7  */
    @Override // com.oplus.aiunit.vision.e8k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<DBTrackMetadata> k(DataReadOption dataReadOption) {
        qqn qqnVar;
        SupportSQLiteQuery supportSQLiteQueryN;
        qqn qqnVar2;
        char c = 1;
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int readSportMode = dataReadOption.getReadSportMode();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        int sortOrder = dataReadOption.getSortOrder();
        String dataReadType = dataReadOption.getDataReadType();
        if (dataReadType == null) {
            dataReadType = "";
        }
        wm4.c("TrackMetadataStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime + ", readDataType: " + dataReadType + ", who is " + ssoid);
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        if (groupUnitType < 1) {
            StringBuilder sb = new StringBuilder();
            sb.append(" start_timestamp ");
            sb.append(sortOrder == 1 ? DBHealthReviewPlan.DESC : "asc");
            String string = sb.toString();
            if (count > 0) {
                string = string + " limit " + anchor + Consistents.CONTACT_DOS + count;
            }
            if (dataReadType.equals("read_record_metadata_by_end_timestamp")) {
                return this.d.h(startTime, endTime, sortOrder, ssoid);
            }
            return this.d.b(n(ssoid, i, i2, readSportMode, string));
        }
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        String strA = e4l.a(groupUnitType);
        String str2 = " date " + str;
        if (count > 0) {
            str2 = str2 + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        String str3 = str2;
        switch (dataReadType.hashCode()) {
            case -1939554219:
                if (!dataReadType.equals("fastest_avg_pace")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case -1033786865:
                if (!dataReadType.equals("max_duration")) {
                }
                break;
            case -743047661:
                if (dataReadType.equals("max_single_day_duration")) {
                    c = 2;
                    break;
                }
                break;
            case -681478390:
                if (dataReadType.equals("longest_distance")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                qqnVar = this;
                supportSQLiteQueryN = qqnVar.n(ssoid, i, i2, readSportMode, " avg_pace asc limit 1");
                qqnVar2 = qqnVar;
                break;
            case 1:
                supportSQLiteQueryN = n(ssoid, i, i2, readSportMode, " total_time desc limit 1");
                qqnVar2 = this;
                break;
            case 2:
                qqnVar = this;
                supportSQLiteQueryN = qqnVar.o(ssoid, i, i2, readSportMode);
                qqnVar2 = qqnVar;
                break;
            case 3:
                qqnVar = this;
                supportSQLiteQueryN = qqnVar.n(ssoid, i, i2, readSportMode, " total_distance desc limit 1");
                qqnVar2 = qqnVar;
                break;
            default:
                supportSQLiteQueryN = p(ssoid, i, i2, readSportMode, strA, str3);
                qqnVar2 = this;
                break;
        }
        List<DBTrackMetadata> listB = qqnVar2.d.b(supportSQLiteQueryN);
        wm4.a("TrackMetadataStore", "readTrackStatData query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid + " data:" + listB);
        return listB;
    }

    public final SupportSQLiteQuery n(String str, int i, int i2, int i3, String str2) {
        String str3 = " avg_pace asc limit 1".equals(str2) ? "ssoid = ? and date between ? and ? and avg_pace > 0 and sport_mode" : "ssoid = ? and date between ? and ? and sport_mode";
        String strE = e4l.e(i3);
        return SupportSQLiteQueryBuilder.builder("DBTrackMetadata").orderBy(str2).selection(str3 + strE, new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }

    public final SupportSQLiteQuery o(String str, int i, int i2, int i3) {
        String strE = e4l.e(i3);
        return SupportSQLiteQueryBuilder.builder("(select ssoid, date, sport_mode, extension, sum(total_time) as total_time from DBTrackMetadata where ssoid = " + str + " and date between " + i + " and " + i2 + " and abnormal_track = 0 and sport_mode " + strE + " group by date)").orderBy(" total_time desc limit 1").selection("ssoid = ? and date between ? and ? and sport_mode" + strE, new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}).create();
    }
}
