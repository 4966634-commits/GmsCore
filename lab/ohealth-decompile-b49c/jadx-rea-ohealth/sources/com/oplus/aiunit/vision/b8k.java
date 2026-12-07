package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.oplus.aiunit.vision.qq9;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.ToLongFunction;

/* loaded from: classes8.dex */
public class b8k extends tck {
    public static final int[] e = {-3, -4};
    public final y6k c = this.b.Q0();
    public final gid d = this.b.b1();

    @Override // com.oplus.aiunit.vision.vw9
    public synchronized void a(List<SportHealthData> list, boolean z) {
        try {
            ConcurrentHashMap<String, DBSportDataStat> concurrentHashMap = new ConcurrentHashMap<>();
            for (SportHealthData sportHealthData : list) {
                DBSportDataStat dBSportDataStat = (DBSportDataStat) sportHealthData;
                if (concurrentHashMap.get(dBSportDataStat.getSsoid() + "_" + dBSportDataStat.getDate() + "_" + dBSportDataStat.getSportMode()) == null) {
                    for (DBSportDataStat dBSportDataStat2 : this.c.e(dBSportDataStat.getSsoid(), dBSportDataStat.getDate(), dBSportDataStat.getDate())) {
                        concurrentHashMap.putIfAbsent(dBSportDataStat2.getSsoid() + "_" + dBSportDataStat2.getDate() + "_" + dBSportDataStat2.getSportMode(), dBSportDataStat2);
                    }
                }
                k((DBSportDataStat) sportHealthData, concurrentHashMap, z, false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final long b(DBSportDataStat dBSportDataStat, String str) {
        int i;
        long j;
        int i2;
        int i3;
        int i4;
        if (cgl.r(dBSportDataStat.getTotalSteps(), dBSportDataStat.getTotalDistance(), dBSportDataStat.getTotalCalories(), dBSportDataStat.getTotalAltitudeOffset(), dBSportDataStat.getTotalWorkoutMinutes())) {
            wm4.d("SportDataStatProcess", "getInsertResult value is not right!");
            return 101001L;
        }
        if (dBSportDataStat.getModifiedTime() > 0 && dBSportDataStat.getUpdated() == 0) {
            return this.c.w(dBSportDataStat).longValue();
        }
        ConcurrentHashMap<String, String> concurrentHashMapB = s9k.INSTANCE.a().b(str, this.a, Arrays.asList(0, 5, 9, 10));
        if (dBSportDataStat.getCurrentDayStepsGoal() > 0) {
            i = dBSportDataStat.getTotalSteps() >= dBSportDataStat.getCurrentDayStepsGoal() ? 1 : 0;
        } else {
            int iY = cgl.y(concurrentHashMapB.get(str + "_0"));
            if (iY <= 0) {
                iY = cgl.y(UserGoalInfo.STEPS_GOAL_DEFAULT);
            }
            int i5 = dBSportDataStat.getTotalSteps() >= iY ? 1 : 0;
            dBSportDataStat.setCurrentDayStepsGoal(iY);
            i = i5;
        }
        if (dBSportDataStat.getCurrentDayCaloriesGoal() > 0) {
            j = 0;
            i2 = dBSportDataStat.getTotalCalories() >= ((long) dBSportDataStat.getCurrentDayCaloriesGoal()) ? 1 : 0;
        } else {
            j = 0;
            int iY2 = cgl.y(concurrentHashMapB.get(str + "_5"));
            if (iY2 <= 0) {
                iY2 = cgl.y(UserGoalInfo.CONSUMPTION_GOAL_DEFAULT);
            }
            int i6 = dBSportDataStat.getTotalCalories() >= ((long) iY2) ? 1 : 0;
            dBSportDataStat.setCurrentDayCaloriesGoal(iY2);
            i2 = i6;
        }
        if (dBSportDataStat.getCurrentDayMoveAboutTimesGoal() > 0) {
            i3 = dBSportDataStat.getTotalMoveAboutTimes() >= dBSportDataStat.getCurrentDayMoveAboutTimesGoal() ? 1 : 0;
        } else {
            int iY3 = cgl.y(concurrentHashMapB.get(str + "_10"));
            if (iY3 <= 0) {
                iY3 = cgl.y(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT);
            }
            int i7 = dBSportDataStat.getTotalMoveAboutTimes() >= (iY3 > 0 ? iY3 : 12) ? 1 : 0;
            dBSportDataStat.setCurrentDayMoveAboutTimesGoal(iY3);
            i3 = i7;
        }
        if (dBSportDataStat.getCurrentDayWorkoutGoal() > 0) {
            i4 = dBSportDataStat.getTotalWorkoutMinutes() >= dBSportDataStat.getCurrentDayWorkoutGoal() ? 1 : 0;
        } else {
            int iY4 = cgl.y(concurrentHashMapB.get(str + "_9"));
            if (iY4 <= 0) {
                iY4 = cgl.y(UserGoalInfo.WORKOUT_GOAL_DEFAULT);
            }
            i4 = dBSportDataStat.getTotalWorkoutMinutes() >= (iY4 > 0 ? iY4 : 30) ? 1 : 0;
            dBSportDataStat.setCurrentDayWorkoutGoal(iY4);
        }
        h(dBSportDataStat, Arrays.asList(8, 6, 7));
        dBSportDataStat.setStepsGoalComplete(i);
        dBSportDataStat.setCaloriesGoalComplete(i2);
        dBSportDataStat.setWorkoutGoalComplete(i4);
        dBSportDataStat.setMoveAboutTimesGoalComplete(i3);
        dBSportDataStat.setDayGoalComplete(i & i2 & i3 & i4);
        dBSportDataStat.setTimezone(h55.s(dBSportDataStat.getTimezone()));
        if (cgl.t(dBSportDataStat.getClientDataId())) {
            dBSportDataStat.setClientDataId(cgl.o());
        }
        m(dBSportDataStat);
        if (dBSportDataStat.getTotalStaticCal() == j) {
            r5l.i(str, r5l.f(this.b.h1().query(str)), this.b.k1().k(str, 0L, System.currentTimeMillis()), dBSportDataStat);
        }
        return this.c.w(dBSportDataStat).longValue();
    }

    public final long c(DBSportDataStat dBSportDataStat, int i, int i2, DBSportDataStat dBSportDataStat2) {
        if (dBSportDataStat.getUpdateTimestamp() > dBSportDataStat2.getUpdateTimestamp()) {
            dBSportDataStat2.setUpdateTimestamp(dBSportDataStat.getUpdateTimestamp());
        }
        if (dBSportDataStat.getSyncStatus() == 0 || dBSportDataStat.getUpdated() == 1) {
            dBSportDataStat2.setSyncStatus(0);
            if (dBSportDataStat2.getModifiedTime() > 0) {
                dBSportDataStat2.setUpdated(1);
            }
            wm4.c("SportDataStatProcess", "insertOrUpdate() old data need update sync cloud! sportMode = " + i + ", date = " + i2);
        } else if (dBSportDataStat.getSyncStatus() == 1 && d(dBSportDataStat2, dBSportDataStat)) {
            dBSportDataStat2.setUpdated(1);
            wm4.c("SportDataStatProcess", "insertOrUpdate() local has larger values than cloud, mark re-push! sportMode = " + i + ", date = " + i2);
        }
        if (!cgl.t(dBSportDataStat.getClientDataId()) && dBSportDataStat.getModifiedTime() > 0) {
            dBSportDataStat2.setClientDataId(dBSportDataStat.getClientDataId());
        }
        m(dBSportDataStat2);
        return this.c.v(dBSportDataStat2);
    }

    public final boolean d(DBSportDataStat dBSportDataStat, DBSportDataStat dBSportDataStat2) {
        return dBSportDataStat.getTotalSteps() > dBSportDataStat2.getTotalSteps() || dBSportDataStat.getTotalDistance() > dBSportDataStat2.getTotalDistance() || dBSportDataStat.getTotalCalories() > dBSportDataStat2.getTotalCalories() || dBSportDataStat.getTotalAltitudeOffset() > dBSportDataStat2.getTotalAltitudeOffset() || dBSportDataStat.getTotalDuration() > dBSportDataStat2.getTotalDuration() || dBSportDataStat.getTotalWorkoutMinutes() > dBSportDataStat2.getTotalWorkoutMinutes() || dBSportDataStat.getTotalMoveAboutTimes() > dBSportDataStat2.getTotalMoveAboutTimes() || dBSportDataStat.getTotalStaticCal() > dBSportDataStat2.getTotalStaticCal() || dBSportDataStat.getSedentaryCounts() > dBSportDataStat2.getSedentaryCounts() || dBSportDataStat.getSedentaryTotalDuration() > dBSportDataStat2.getSedentaryTotalDuration() || cgl.x(dBSportDataStat.getTotalFragmentedWorkoutCount()) > cgl.x(dBSportDataStat2.getTotalFragmentedWorkoutCount());
    }

    public final void e(DBSportDataStat dBSportDataStat, DBSportDataStat dBSportDataStat2) {
        if (dBSportDataStat.getStartTimestamp() < dBSportDataStat2.getStartTimestamp()) {
            dBSportDataStat.setStartTimestamp(dBSportDataStat2.getStartTimestamp());
        }
        if (dBSportDataStat.getTimestamp() < dBSportDataStat2.getTimestamp()) {
            dBSportDataStat.setEndTimestamp(dBSportDataStat2.getTimestamp());
        }
    }

    public final boolean f(DBSportDataStat dBSportDataStat, boolean z, DBSportDataStat dBSportDataStat2) {
        boolean z2;
        int i;
        int i2;
        boolean z3 = true;
        if (dBSportDataStat.getTotalSteps() > dBSportDataStat2.getTotalSteps() || z) {
            dBSportDataStat2.setTotalSteps(dBSportDataStat.getTotalSteps());
            z2 = true;
        } else {
            z2 = false;
        }
        if (dBSportDataStat.getTotalDistance() > dBSportDataStat2.getTotalDistance() || z) {
            dBSportDataStat2.setTotalDistance(dBSportDataStat.getTotalDistance());
            z2 = true;
        }
        if (dBSportDataStat.getTotalCalories() > dBSportDataStat2.getTotalCalories() || z) {
            dBSportDataStat2.setTotalCalories(dBSportDataStat.getTotalCalories());
            z2 = true;
        }
        if (dBSportDataStat.getTotalAltitudeOffset() > dBSportDataStat2.getTotalAltitudeOffset() || z) {
            dBSportDataStat2.setTotalAltitudeOffset(dBSportDataStat.getTotalAltitudeOffset());
            z2 = true;
        }
        if (dBSportDataStat.getTotalDuration() > dBSportDataStat2.getTotalDuration() || z) {
            dBSportDataStat2.setTotalDuration(dBSportDataStat.getTotalDuration());
            z2 = true;
        }
        if (dBSportDataStat.getTotalWorkoutMinutes() > dBSportDataStat2.getTotalWorkoutMinutes() || z) {
            dBSportDataStat2.setTotalWorkoutMinutes(dBSportDataStat.getTotalWorkoutMinutes());
            z2 = true;
        }
        if (dBSportDataStat.getTotalMoveAboutTimes() > dBSportDataStat2.getTotalMoveAboutTimes() || z) {
            dBSportDataStat2.setTotalMoveAboutTimes(dBSportDataStat.getTotalMoveAboutTimes());
            z2 = true;
        }
        if (dBSportDataStat.getTotalAmountOfExercise() > dBSportDataStat2.getTotalAmountOfExercise() || z) {
            dBSportDataStat2.setTotalAmountOfExercise(dBSportDataStat.getTotalAmountOfExercise());
            z2 = true;
        }
        if (cgl.x(dBSportDataStat.getTotalFragmentedWorkoutCount()) > cgl.x(dBSportDataStat2.getTotalFragmentedWorkoutCount()) || z) {
            dBSportDataStat2.setTotalFragmentedWorkoutCount(dBSportDataStat.getTotalFragmentedWorkoutCount());
            z2 = true;
        }
        if (dBSportDataStat.getCurrentDayStepsGoal() > 0) {
            dBSportDataStat2.setCurrentDayStepsGoal(dBSportDataStat.getCurrentDayStepsGoal());
        }
        if (dBSportDataStat.getCurrentDayCaloriesGoal() > 0) {
            dBSportDataStat2.setCurrentDayCaloriesGoal(dBSportDataStat.getCurrentDayCaloriesGoal());
        }
        if (dBSportDataStat.getCurrentDayMoveAboutTimesGoal() > 0) {
            dBSportDataStat2.setCurrentDayMoveAboutTimesGoal(dBSportDataStat.getCurrentDayMoveAboutTimesGoal());
        }
        if (dBSportDataStat.getCurrentDayWorkoutGoal() > 0) {
            dBSportDataStat2.setCurrentDayWorkoutGoal(dBSportDataStat.getCurrentDayWorkoutGoal());
        }
        if (h55.i(System.currentTimeMillis()) == dBSportDataStat2.getDate()) {
            h(dBSportDataStat2, Arrays.asList(0, 5, 9, 10, 6, 7));
        }
        if (dBSportDataStat2.getCurrentDayStepsGoal() > 0) {
            i = dBSportDataStat2.getTotalSteps() >= dBSportDataStat2.getCurrentDayStepsGoal() ? 1 : 0;
            dBSportDataStat2.setStepsGoalComplete(i);
        } else {
            i = 0;
        }
        if (dBSportDataStat2.getCurrentDayCaloriesGoal() > 0) {
            i2 = dBSportDataStat2.getTotalCalories() >= ((long) dBSportDataStat2.getCurrentDayCaloriesGoal()) ? 1 : 0;
            dBSportDataStat2.setCaloriesGoalComplete(i2);
        } else {
            i2 = 0;
        }
        int i3 = dBSportDataStat2.getTotalWorkoutMinutes() >= (dBSportDataStat2.getCurrentDayWorkoutGoal() > 0 ? dBSportDataStat2.getCurrentDayWorkoutGoal() : 30) ? 1 : 0;
        dBSportDataStat2.setWorkoutGoalComplete(i3);
        int i4 = dBSportDataStat2.getTotalMoveAboutTimes() >= (dBSportDataStat2.getCurrentDayMoveAboutTimesGoal() > 0 ? dBSportDataStat2.getCurrentDayMoveAboutTimesGoal() : 12) ? 1 : 0;
        dBSportDataStat2.setMoveAboutTimesGoalComplete(i4);
        int i5 = i & i2 & i4 & i3;
        if (i5 != dBSportDataStat2.getDayGoalComplete()) {
            dBSportDataStat2.setDayGoalComplete(i5);
        }
        if (dBSportDataStat.getSedentaryTotalDuration() > dBSportDataStat2.getSedentaryTotalDuration() || z) {
            dBSportDataStat2.setSedentaryTotalDuration(dBSportDataStat.getSedentaryTotalDuration());
            z2 = true;
        }
        if (dBSportDataStat.getSedentaryCounts() > dBSportDataStat2.getSedentaryCounts() || z) {
            dBSportDataStat2.setSedentaryCounts(dBSportDataStat.getSedentaryCounts());
            z2 = true;
        }
        if (dBSportDataStat.getTotalStaticCal() > dBSportDataStat2.getTotalStaticCal() || z) {
            dBSportDataStat2.setTotalStaticCal(dBSportDataStat.getTotalStaticCal());
            z2 = true;
        }
        if (dBSportDataStat.getModifiedTime() > dBSportDataStat2.getModifiedTime()) {
            dBSportDataStat2.setModifiedTime(dBSportDataStat.getModifiedTime());
        } else {
            z3 = z2;
        }
        dBSportDataStat2.setTimezone(h55.s(dBSportDataStat.getTimezone()));
        return z3;
    }

    public void g(String str, int i, int i2, boolean z, long j, long j2, String str2, String str3, int i3) {
        DBSportDataStat dBSportDataStat;
        long updateTimestamp;
        List<DBSportDataStat> listX = this.c.x(str, i, j, j2, str2, str3);
        List<DBSportDataStat> listM = this.c.m(str, i, j, j2);
        wm4.c("SportDataStatProcess", "saveTotalStat deviceStats = " + listM + ",\r\n dbSportDataStats: " + listX);
        if (l80.b(listX) && l80.b(listM)) {
            wm4.d("SportDataStatProcess", " saveTotalStat() data is null or empty, date is " + i);
            wm4.a("SportDataStatProcess", " saveTotalStat() data is null or empty, date is " + i + ", who = " + str);
            return;
        }
        if (l80.b(listX)) {
            dBSportDataStat = (DBSportDataStat) Collections.max(listM, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.z7k
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((DBSportDataStat) obj).getTotalCalories();
                }
            }));
            updateTimestamp = ((DBSportDataStat) Collections.max(listM, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.a8k
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((DBSportDataStat) obj).getUpdateTimestamp();
                }
            }))).getUpdateTimestamp();
        } else if (l80.b(listM) || l80.b(listX)) {
            dBSportDataStat = (DBSportDataStat) Collections.max(listX, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.z7k
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((DBSportDataStat) obj).getTotalCalories();
                }
            }));
            updateTimestamp = ((DBSportDataStat) Collections.max(listX, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.a8k
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((DBSportDataStat) obj).getUpdateTimestamp();
                }
            }))).getUpdateTimestamp();
        } else {
            dBSportDataStat = (DBSportDataStat) Collections.max(listX, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.z7k
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((DBSportDataStat) obj).getTotalCalories();
                }
            }));
            DBSportDataStat dBSportDataStat2 = (DBSportDataStat) Collections.max(listX, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.a8k
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((DBSportDataStat) obj).getUpdateTimestamp();
                }
            }));
            DBSportDataStat dBSportDataStat3 = (DBSportDataStat) Collections.max(listM, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.z7k
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((DBSportDataStat) obj).getTotalCalories();
                }
            }));
            DBSportDataStat dBSportDataStat4 = (DBSportDataStat) Collections.max(listM, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.a8k
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((DBSportDataStat) obj).getUpdateTimestamp();
                }
            }));
            if (dBSportDataStat.getTotalCalories() < dBSportDataStat3.getTotalCalories()) {
                dBSportDataStat = dBSportDataStat3;
            }
            updateTimestamp = Math.max(dBSportDataStat2.getUpdateTimestamp(), dBSportDataStat4.getUpdateTimestamp());
        }
        if (dBSportDataStat == null) {
            wm4.d("SportDataStatProcess", " saveTotalStat() dbSportDataStat is null, date is " + i);
            wm4.a("SportDataStatProcess", " saveTotalStat() dbSportDataStat is null, date is " + i + ", who = " + str);
            return;
        }
        dBSportDataStat.setUpdateTimestamp(updateTimestamp);
        dBSportDataStat.setSportMode(-2);
        dBSportDataStat.setTotalMoveAboutTimes(i3);
        dBSportDataStat.setSyncStatus(i2);
        if (cgl.s(dBSportDataStat.getTotalSteps(), dBSportDataStat.getTotalDistance(), dBSportDataStat.getTotalCalories(), dBSportDataStat.getTotalAltitudeOffset(), dBSportDataStat.getTotalWorkoutMinutes(), dBSportDataStat.getTotalMoveAboutTimes())) {
            DBSportDataStat dBSportDataStatJ = this.c.j(str, -2, i);
            if (dBSportDataStatJ != null) {
                if (dBSportDataStatJ.getSyncStatus() == 0) {
                    this.c.y(dBSportDataStatJ);
                    return;
                }
                dBSportDataStatJ.setSyncStatus(2);
                dBSportDataStatJ.setDisplay(2);
                this.c.v(dBSportDataStatJ);
                return;
            }
            return;
        }
        List<DBOneTimeSportStat> listA = this.d.a(str, e, i);
        long totalCalories = dBSportDataStat.getTotalCalories();
        int totalWorkoutMinutes = dBSportDataStat.getTotalWorkoutMinutes();
        long totalCalories2 = dBSportDataStat.getTotalCalories();
        if (!l80.b(listA)) {
            for (DBOneTimeSportStat dBOneTimeSportStat : listA) {
                if (dBOneTimeSportStat.getSportMode() == -4) {
                    totalCalories += dBOneTimeSportStat.getTotalCalories();
                }
                totalCalories2 += dBOneTimeSportStat.getTotalCalories();
                totalWorkoutMinutes += (int) (dBOneTimeSportStat.getTotalDuration() / 60000);
            }
            dBSportDataStat.setTotalCalories(totalCalories2);
            dBSportDataStat.setTotalWorkoutMinutes(totalWorkoutMinutes);
        }
        j(dBSportDataStat, z, true);
        l(str, i, totalCalories, updateTimestamp);
    }

    public final void h(DBSportDataStat dBSportDataStat, List<Integer> list) {
        int iY;
        String ssoid = dBSportDataStat.getSsoid();
        ConcurrentHashMap<String, String> concurrentHashMapB = s9k.INSTANCE.a().b(ssoid, this.a, list);
        for (Integer num : list) {
            String str = ssoid + "_" + num;
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                int iY2 = cgl.y(concurrentHashMapB.get(str));
                if (iY2 > 0) {
                    dBSportDataStat.setCurrentDayStepsGoal(iY2);
                }
            } else if (iIntValue == 5) {
                int iY3 = cgl.y(concurrentHashMapB.get(str));
                if (iY3 > 0) {
                    dBSportDataStat.setCurrentDayCaloriesGoal(iY3);
                }
            } else if (iIntValue == 6) {
                int iY4 = cgl.y(concurrentHashMapB.get(str));
                if (iY4 > 0) {
                    dBSportDataStat.setMjkTotalCaloriesGoal(iY4);
                }
            } else if (iIntValue == 7) {
                int iY5 = cgl.y(concurrentHashMapB.get(str));
                if (iY5 > 0) {
                    dBSportDataStat.setMjkIntakeCaloriesGoal(iY5);
                }
            } else if (iIntValue == 9) {
                int iY6 = cgl.y(concurrentHashMapB.get(str));
                if (iY6 > 0) {
                    dBSportDataStat.setCurrentDayWorkoutGoal(iY6);
                }
            } else if (iIntValue == 10 && (iY = cgl.y(concurrentHashMapB.get(str))) > 0) {
                dBSportDataStat.setCurrentDayMoveAboutTimesGoal(iY);
            }
        }
    }

    public synchronized void i(List<DBSportDataStat> list, boolean z, boolean z2) {
        try {
            ConcurrentHashMap<String, DBSportDataStat> concurrentHashMap = new ConcurrentHashMap<>();
            for (DBSportDataStat dBSportDataStat : list) {
                if (concurrentHashMap.get(dBSportDataStat.getSsoid() + "_" + dBSportDataStat.getDate() + "_" + dBSportDataStat.getSportMode()) == null) {
                    for (DBSportDataStat dBSportDataStat2 : this.c.e(dBSportDataStat.getSsoid(), dBSportDataStat.getDate(), dBSportDataStat.getDate())) {
                        concurrentHashMap.putIfAbsent(dBSportDataStat2.getSsoid() + "_" + dBSportDataStat2.getDate() + "_" + dBSportDataStat2.getSportMode(), dBSportDataStat2);
                    }
                }
                k(dBSportDataStat, concurrentHashMap, z, z2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean j(DBSportDataStat dBSportDataStat, boolean z, boolean z2) {
        return k(dBSportDataStat, null, z, z2);
    }

    public final synchronized boolean k(DBSportDataStat dBSportDataStat, ConcurrentHashMap<String, DBSportDataStat> concurrentHashMap, boolean z, boolean z2) {
        boolean z3;
        boolean zF;
        try {
            String ssoid = dBSportDataStat.getSsoid();
            int sportMode = dBSportDataStat.getSportMode();
            int date = dBSportDataStat.getDate();
            dBSportDataStat.setStartTimestamp(h55.r(h55.a(date)));
            dBSportDataStat.setEndTimestamp(h55.l(h55.a(date)));
            String str = dBSportDataStat.getSsoid() + "_" + dBSportDataStat.getDate() + "_" + dBSportDataStat.getSportMode();
            DBSportDataStat dBSportDataStatJ = (concurrentHashMap == null || concurrentHashMap.get(str) == null) ? this.c.j(ssoid, sportMode, date) : concurrentHashMap.get(str);
            wm4.c("SportDataStatProcess", String.format("insertOrUpdate() dbStat data:(date:%s, sportMode:%s, steps:%s, distance:%s, calories:%s, workouts:%s, floor:%s, syncStatus:%s, modifiedTime:%s, updateTimestamp:%s)", Integer.valueOf(date), Integer.valueOf(sportMode), Integer.valueOf(dBSportDataStat.getTotalSteps()), Integer.valueOf(dBSportDataStat.getTotalDistance()), Long.valueOf(dBSportDataStat.getTotalCalories()), Integer.valueOf(dBSportDataStat.getTotalWorkoutMinutes()), Integer.valueOf(dBSportDataStat.getTotalAltitudeOffset()), Integer.valueOf(dBSportDataStat.getSyncStatus()), Long.valueOf(dBSportDataStat.getModifiedTime()), Long.valueOf(dBSportDataStat.getUpdateTimestamp())));
            if (dBSportDataStatJ != null) {
                wm4.c("SportDataStatProcess", String.format("insertOrUpdate() old data:(date:%s, sportMode:%s, steps:%s, distance:%s, calories:%s, workouts:%s, floor:%s, syncStatus:%s, modifiedTime:%s, updateTimestamp:%s)", Integer.valueOf(date), Integer.valueOf(sportMode), Integer.valueOf(dBSportDataStatJ.getTotalSteps()), Integer.valueOf(dBSportDataStatJ.getTotalDistance()), Long.valueOf(dBSportDataStatJ.getTotalCalories()), Integer.valueOf(dBSportDataStatJ.getTotalWorkoutMinutes()), Integer.valueOf(dBSportDataStatJ.getTotalAltitudeOffset()), Integer.valueOf(dBSportDataStatJ.getSyncStatus()), Long.valueOf(dBSportDataStatJ.getModifiedTime()), Long.valueOf(dBSportDataStatJ.getUpdateTimestamp())));
                e(dBSportDataStatJ, dBSportDataStat);
                zF = f(dBSportDataStat, z, dBSportDataStatJ);
                if (zF) {
                    z3 = c(dBSportDataStat, sportMode, date, dBSportDataStatJ) > 0;
                    wm4.c("SportDataStatProcess", "insertOrUpdate() old data need update! sportMode = " + sportMode + ", date = " + date + ", result = " + z3);
                } else {
                    z3 = true;
                }
            } else {
                z3 = b(dBSportDataStat, ssoid) > 0;
                wm4.c("SportDataStatProcess", " insertOrUpdate() insert result = " + z3 + ", date = " + date);
                zF = true;
            }
            if (z2 && zF && date == h55.i(System.currentTimeMillis())) {
                wm4.c("SportDataStatProcess", "insertOrUpdate() send stepSum changed broadcast");
                z12.f(this.a, 1, dBSportDataStat.getSsoid());
            }
        } finally {
        }
        return z3;
    }

    public final void l(String str, int i, long j, long j2) {
        DBSportDataStat dBSportDataStat = new DBSportDataStat();
        dBSportDataStat.setSportMode(-4);
        dBSportDataStat.setSsoid(str);
        dBSportDataStat.setTotalCalories(j);
        dBSportDataStat.setDate(i);
        dBSportDataStat.setUpdateTimestamp(j2);
        dBSportDataStat.setSyncStatus(0);
        wm4.c("SportDataStatProcess", String.format("saveTotalStat() phoneConsumptionsStat data:(date:%s, sportMode:%s, steps:%s, distance:%s, calories:%s, workouts:%s, floor:%s, syncStatus:%s, modifiedTime:%s, updateTimestamp:%s)", Integer.valueOf(i), -4, Integer.valueOf(dBSportDataStat.getTotalSteps()), Integer.valueOf(dBSportDataStat.getTotalDistance()), Long.valueOf(dBSportDataStat.getTotalCalories()), Integer.valueOf(dBSportDataStat.getTotalWorkoutMinutes()), Integer.valueOf(dBSportDataStat.getTotalAltitudeOffset()), Integer.valueOf(dBSportDataStat.getSyncStatus()), Long.valueOf(dBSportDataStat.getModifiedTime()), Long.valueOf(dBSportDataStat.getUpdateTimestamp())));
        j(dBSportDataStat, false, false);
    }

    public final void m(DBSportDataStat dBSportDataStat) {
        if (dBSportDataStat.getDate() != h55.i(System.currentTimeMillis())) {
            wm4.c("SportDataStatProcess", "not today, don't check valid");
            return;
        }
        if (pao.i(dBSportDataStat.getTotalSteps()) && pao.g(dBSportDataStat.getTotalDistance()) && pao.d(dBSportDataStat.getTotalCalories()) && pao.c(dBSportDataStat.getTotalAltitudeOffset())) {
            if (dBSportDataStat.getSportMode() == -2) {
                qq9.c cVar = q42.spData;
                cVar.L(cVar.g0(), q42.spData.S(), 0);
            }
            if (dBSportDataStat.getSyncStatus() == 2) {
                dBSportDataStat.setSyncStatus(0);
                return;
            }
            return;
        }
        if (dBSportDataStat.getDate() == h55.i(System.currentTimeMillis()) && dBSportDataStat.getSportMode() == -2) {
            qq9.c cVar2 = q42.spData;
            cVar2.L(cVar2.g0(), q42.spData.S(), 1);
        }
        dBSportDataStat.setSyncStatus(2);
        dBSportDataStat.setUpdated(0);
    }
}
