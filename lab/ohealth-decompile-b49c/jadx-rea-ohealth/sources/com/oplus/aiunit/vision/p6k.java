package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.ToLongFunction;

/* loaded from: classes8.dex */
public class p6k extends tck {
    public boolean f = false;
    public final q6k c = new q6k();
    public final u5k d = this.b.P0();
    public final y6k e = this.b.Q0();
    public final gid g = this.b.b1();

    private void k(List<SportHealthData> list, boolean z) {
        wm4.c("SportDataDetailStat", "stat start size is " + list.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<Integer, List<DBSportDataDetail>> mapE = e(list);
        this.f = false;
        for (Map.Entry<Integer, List<DBSportDataDetail>> entry : mapE.entrySet()) {
            wm4.c("SportDataDetailStat", "SportDetailStat realCalculateData size also need cal days is:" + mapE.size() + ", current date is:" + entry.getKey());
            c(entry);
            d(z, entry);
        }
        if (this.f) {
            wm4.c("SportDataDetailStat", "stat() send stepSum change broadcast");
            z12.e(this.a, 1);
        }
        wm4.c("SportDataDetailStat", "saveStat size = " + list.size() + ", totalTime = " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        k(list, z);
    }

    public final DBSportDataStat b(String str, String str2, long j, long j2, int i, int i2, int i3, int i4, int i5, long j3, int i6, long j4, String str3, int i7, int i8, long j5, long j6) {
        DBSportDataStat dBSportDataStat = new DBSportDataStat();
        dBSportDataStat.setSsoid(str);
        dBSportDataStat.setDeviceUniqueId(str2);
        dBSportDataStat.setStartTimestamp(j);
        dBSportDataStat.setEndTimestamp(j2);
        dBSportDataStat.setDate(i3);
        dBSportDataStat.setDisplay(i7);
        dBSportDataStat.setSportMode(i2);
        dBSportDataStat.setSyncStatus(i);
        dBSportDataStat.setTimezone(str3);
        dBSportDataStat.setTotalSteps(i4);
        dBSportDataStat.setTotalDistance(i5);
        dBSportDataStat.setTotalCalories(j3);
        dBSportDataStat.setTotalAltitudeOffset(i6);
        dBSportDataStat.setTotalDuration(j4);
        dBSportDataStat.setTotalWorkoutMinutes(i8);
        dBSportDataStat.setSedentaryTotalDuration(j5);
        dBSportDataStat.setTotalAmountOfExercise(j6);
        return dBSportDataStat;
    }

    public final void c(Map.Entry<Integer, List<DBSportDataDetail>> entry) {
        wm4.c("SportDataDetailStat", "doPrepareStat enter");
        j(entry);
    }

    public final void d(boolean z, Map.Entry<Integer, List<DBSportDataDetail>> entry) {
        ConcurrentHashMap<Integer, DBSportDataDetail> concurrentHashMap = new ConcurrentHashMap<>();
        for (DBSportDataDetail dBSportDataDetail : entry.getValue()) {
            concurrentHashMap.put(Integer.valueOf(dBSportDataDetail.getSportMode()), dBSportDataDetail);
        }
        h(entry.getValue().get(0), concurrentHashMap, z);
    }

    public final HashMap<Integer, List<DBSportDataDetail>> e(List<SportHealthData> list) {
        if (l80.b(list)) {
            return new HashMap<>();
        }
        HashMap<Integer, List<DBSportDataDetail>> map = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            DBSportDataDetail dBSportDataDetail = (DBSportDataDetail) list.get(i);
            if (l80.a(dBSportDataDetail.getTimezone())) {
                dBSportDataDetail.setTimezone(h55.s(null));
            }
            if (cgl.t(dBSportDataDetail.getClientDataId())) {
                dBSportDataDetail.setClientDataId(cgl.o());
            }
            int i2 = h55.i(dBSportDataDetail.getStartTimestamp());
            List<DBSportDataDetail> list2 = map.get(Integer.valueOf(i2));
            if (list2 == null) {
                map.put(Integer.valueOf(i2), new ArrayList(Collections.singletonList(dBSportDataDetail)));
            } else if (!g(list2, dBSportDataDetail)) {
                list2.add(dBSportDataDetail);
            }
        }
        return map;
    }

    public final SupportSQLiteQuery f(String str, int i, long j, long j2, int i2, String str2, String str3) {
        return SupportSQLiteQueryBuilder.builder("DBSportDataDetail").distinct().columns(new String[]{"0 as _id", "ssoid", "device_unique_id", "start_time", "end_time", "sport_mode", "sync_status", "0 as total_amount_of_exercise", "0 as current_day_steps_goal", "display", "timezone", "0 as modified_time", "updated", i + " as date", "sum(steps) as total_steps", "0 as steps_goal_complete", "sum(distance) as total_distance", "sum(calories) as total_calories", "sum(workout) as total_workout_minutes", "sum(sedentary_state) as sedentary_state", "sum(altitude_offset) as total_altitude_offset", "sum(end_time - start_time) as total_duration", "0 as current_day_calories_goal", "0 as calories_goal_complete"}).groupBy(str2).orderBy(str3).selection("ssoid = ? and start_time between ? and ? and display = 1 and sport_mode = ?", new Object[]{str, Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i2)}).create();
    }

    public final boolean g(List<DBSportDataDetail> list, DBSportDataDetail dBSportDataDetail) {
        for (DBSportDataDetail dBSportDataDetail2 : list) {
            if (dBSportDataDetail2.getDeviceUniqueId().equals(dBSportDataDetail.getDeviceUniqueId()) && dBSportDataDetail2.getStartTimestamp() == dBSportDataDetail.getStartTimestamp()) {
                return true;
            }
        }
        return false;
    }

    public final void h(DBSportDataDetail dBSportDataDetail, ConcurrentHashMap<Integer, DBSportDataDetail> concurrentHashMap, boolean z) {
        String str;
        int i;
        String ssoid = dBSportDataDetail.getSsoid();
        int display = dBSportDataDetail.getDisplay();
        int syncStatus = dBSportDataDetail.getSyncStatus();
        long jR = h55.r(dBSportDataDetail.getStartTimestamp());
        long jL = h55.l(dBSportDataDetail.getStartTimestamp());
        int i2 = h55.i(dBSportDataDetail.getStartTimestamp());
        String strS = h55.s(dBSportDataDetail.getTimezone());
        String strB = e4l.b(4, 0, "DBSportDataDetail");
        Iterator<DBSportDataStat> it = this.d.o(this.c.p(ssoid, i2, jR, jL, 0, 30, e4l.b(3, 0, "DBSportDataDetail"), "start_time asc")).iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (it.next().getTotalMoveAboutTimes() > 0) {
                i3++;
            }
        }
        DBSportDataStat dBSportDataStatT = this.e.t(ssoid, i2, jR, jL, o56.j, strB);
        DBOneTimeSportStat dBOneTimeSportStatJ = this.g.j(ssoid, -3, i2);
        if (dBSportDataStatT != null) {
            dBSportDataStatT.setTotalMoveAboutTimes(i3);
            dBSportDataStatT.setStartTimestamp(jR);
            dBSportDataStatT.setEndTimestamp(jL);
            if (dBOneTimeSportStatJ != null) {
                str = ssoid;
                i = i2;
                dBSportDataStatT.setTotalCalories(dBSportDataStatT.getTotalCalories() + dBOneTimeSportStatJ.getTotalCalories());
                dBSportDataStatT.setTotalWorkoutMinutes(dBSportDataStatT.getTotalWorkoutMinutes() + ((int) (dBOneTimeSportStatJ.getTotalDuration() / 60000)));
            } else {
                str = ssoid;
                i = i2;
            }
            dBSportDataStatT.setDisplay(display);
            dBSportDataStatT.setSportMode(-3);
            if (o56.d(dBSportDataDetail.getDeviceType())) {
                dBSportDataStatT.setSyncStatus(syncStatus);
            }
            dBSportDataStatT.setTimezone(strS);
            uck.b(1002).a(Collections.singletonList(dBSportDataStatT), false);
        } else {
            str = ssoid;
            i = i2;
        }
        Iterator<DBSportDataDetail> it2 = concurrentHashMap.values().iterator();
        while (it2.hasNext()) {
            i(it2.next(), z, strB, "start_time asc");
        }
        int i4 = i;
        ((b8k) uck.b(1002)).g(str, i4, syncStatus, z, jR, jL, strB, "start_time asc", i3);
        if (i4 == h55.i(System.currentTimeMillis())) {
            this.f = true;
        }
    }

    public final void i(DBSportDataDetail dBSportDataDetail, boolean z, String str, String str2) {
        String ssoid = dBSportDataDetail.getSsoid();
        String deviceUniqueId = dBSportDataDetail.getDeviceUniqueId();
        int display = dBSportDataDetail.getDisplay();
        int syncStatus = dBSportDataDetail.getSyncStatus();
        int sportMode = dBSportDataDetail.getSportMode();
        long jR = h55.r(dBSportDataDetail.getStartTimestamp());
        long jL = h55.l(dBSportDataDetail.getStartTimestamp());
        int i = h55.i(dBSportDataDetail.getStartTimestamp());
        String strS = h55.s(dBSportDataDetail.getTimezone());
        List<DBSportDataStat> listQ = this.d.q(f(ssoid, i, jR, jL, sportMode, str, str2));
        if (l80.b(listQ)) {
            wm4.d("SportDataDetailStat", "saveOneStat() sportDataStats is null or empty! sport mode is " + sportMode + ", date is " + i);
            return;
        }
        DBSportDataStat dBSportDataStat = listQ.get(0);
        int totalSteps = dBSportDataStat.getTotalSteps();
        int totalDistance = dBSportDataStat.getTotalDistance();
        long totalCalories = dBSportDataStat.getTotalCalories();
        int totalAltitudeOffset = dBSportDataStat.getTotalAltitudeOffset();
        long totalDuration = dBSportDataStat.getTotalDuration();
        int totalWorkoutMinutes = dBSportDataStat.getTotalWorkoutMinutes();
        long sedentaryTotalDuration = dBSportDataStat.getSedentaryTotalDuration();
        long totalAmountOfExercise = dBSportDataStat.getTotalAmountOfExercise();
        if (!cgl.s(totalSteps, totalDistance, totalCalories, totalAltitudeOffset, totalWorkoutMinutes, dBSportDataStat.getTotalMoveAboutTimes())) {
            wm4.c("SportDataDetailStat", String.format("data:(date:%s, sportMode:%s, steps:%s, distance:%s, calories:%s, workouts:%s, detail data's startTimestamp:%s)", Integer.valueOf(i), Integer.valueOf(sportMode), Integer.valueOf(totalSteps), Integer.valueOf(totalDistance), Long.valueOf(totalCalories), Integer.valueOf(totalWorkoutMinutes), Long.valueOf(dBSportDataDetail.getStartTimestamp())));
            uck.b(1002).a(Collections.singletonList(b(ssoid, deviceUniqueId, jR, jL, syncStatus, sportMode, i, totalSteps, totalDistance, totalCalories, totalAltitudeOffset, totalDuration, strS, display, totalWorkoutMinutes, sedentaryTotalDuration, totalAmountOfExercise)), z);
            return;
        }
        DBSportDataStat dBSportDataStatJ = this.e.j(ssoid, sportMode, i);
        if (dBSportDataStatJ != null) {
            if (dBSportDataStatJ.getSyncStatus() == 0) {
                this.e.y(dBSportDataStatJ);
                return;
            }
            dBSportDataStatJ.setSyncStatus(2);
            dBSportDataStatJ.setDisplay(2);
            this.e.v(dBSportDataStatJ);
        }
    }

    public final void j(Map.Entry<Integer, List<DBSportDataDetail>> entry) {
        wm4.c("SportDataDetailStat", "statDetailDataIfNoOldData start");
        DBSportDataDetail dBSportDataDetail = (DBSportDataDetail) Collections.max(entry.getValue(), Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.o6k
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((DBSportDataDetail) obj).getStartTimestamp();
            }
        }));
        String ssoid = dBSportDataDetail.getSsoid();
        int i = h55.i(dBSportDataDetail.getStartTimestamp());
        int syncStatus = dBSportDataDetail.getSyncStatus();
        long startTimestamp = dBSportDataDetail.getStartTimestamp();
        DBSportDataStat dBSportDataStatJ = this.e.j(ssoid, -4, i);
        wm4.a("SportDataDetailStat", "statDetailDataIfNoOldData statPhoneCalories: " + dBSportDataStatJ);
        if (dBSportDataStatJ == null) {
            dBSportDataStatJ = new DBSportDataStat();
            dBSportDataStatJ.setSsoid(ssoid);
            dBSportDataStatJ.setDate(i);
            dBSportDataStatJ.setSportMode(-4);
        } else if (dBSportDataStatJ.getUpdateTimestamp() == 0) {
            dBSportDataStatJ.setUpdateTimestamp(dBSportDataStatJ.getDate() < h55.i(System.currentTimeMillis()) ? h55.l(h55.a(dBSportDataStatJ.getDate())) : System.currentTimeMillis());
        }
        for (DBSportDataDetail dBSportDataDetail2 : entry.getValue()) {
            if (dBSportDataDetail2.getStartTimestamp() > dBSportDataStatJ.getUpdateTimestamp() && dBSportDataDetail2.getCalories() > 0 && dBSportDataDetail2.getDisplay() == 1) {
                dBSportDataStatJ.setTotalAltitudeOffset(dBSportDataStatJ.getTotalAltitudeOffset() + dBSportDataDetail2.getAltitudeOffset());
                dBSportDataStatJ.setTotalCalories(dBSportDataStatJ.getTotalCalories() + dBSportDataDetail2.getCalories());
                dBSportDataStatJ.setTotalDistance(dBSportDataStatJ.getTotalDistance() + dBSportDataDetail2.getDistance());
                dBSportDataStatJ.setTotalDuration(dBSportDataStatJ.getTotalDuration() + 60000);
                dBSportDataStatJ.setTotalSteps(dBSportDataStatJ.getTotalSteps() + dBSportDataDetail2.getSteps());
            }
        }
        dBSportDataStatJ.setUpdateTimestamp(startTimestamp);
        dBSportDataStatJ.setSyncStatus(syncStatus);
        l(dBSportDataStatJ);
    }

    public final void l(DBSportDataStat dBSportDataStat) {
        if (cgl.s(dBSportDataStat.getTotalSteps(), dBSportDataStat.getTotalDistance(), dBSportDataStat.getTotalCalories(), dBSportDataStat.getTotalAltitudeOffset(), dBSportDataStat.getTotalWorkoutMinutes(), dBSportDataStat.getTotalMoveAboutTimes())) {
            wm4.d("SportDataDetailStat", "updateStatData value is not right!");
            return;
        }
        int i = (dBSportDataStat.getCurrentDayStepsGoal() <= 0 || dBSportDataStat.getTotalSteps() <= dBSportDataStat.getCurrentDayStepsGoal()) ? 0 : 1;
        int i2 = (dBSportDataStat.getCurrentDayCaloriesGoal() <= 0 || dBSportDataStat.getTotalCalories() <= ((long) dBSportDataStat.getCurrentDayCaloriesGoal())) ? 0 : 1;
        dBSportDataStat.setStepsGoalComplete(i);
        dBSportDataStat.setCaloriesGoalComplete(i2);
        wm4.a("SportDataDetailStat", "statDetailDataIfNoOldData: " + dBSportDataStat);
        uck.b(1002).a(Collections.singletonList(dBSportDataStat), false);
        dBSportDataStat.setSportMode(-2);
        ((b8k) uck.b(1002)).j(dBSportDataStat, false, false);
    }
}
