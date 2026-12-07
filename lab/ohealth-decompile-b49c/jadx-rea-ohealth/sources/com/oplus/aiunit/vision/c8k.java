package com.oplus.aiunit.vision;

import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.sporthealth.blib.Consistents;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class c8k extends e8k<DBSportDataStat, SportDataStat> {
    public final y6k d = this.c.Q0();

    public static long o(long j, long j2) {
        return (j2 - j) / 86400000;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<SportDataStat> list) {
        wm4.c("SportDataStatStore", "saveSportHealthData list size is " + list.size());
        Iterator<SportDataStat> it = list.iterator();
        boolean zR = true;
        while (it.hasNext()) {
            zR = r(it.next());
        }
        return zR ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBSportDataStat> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_DAILY_ACTIVITY_COUNT);
        for (DBSportDataStat dBSportDataStat : list) {
            c8k c8kVar = this;
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_DAILY_ACTIVITY_COUNT).e(h55.a(dBSportDataStat.getDate())).f(c8kVar.j(h55.a(dBSportDataStat.getDate()), dataReadOption.getGroupUnitType(), 0L)).c(Element.ELEMENT_STEP, dBSportDataStat.getTotalSteps()).c(Element.ELEMENT_STEP_GOAL, dBSportDataStat.getCurrentDayStepsGoal()).c(Element.ELEMENT_DISTANCE, dBSportDataStat.getTotalDistance()).c(Element.ELEMENT_CALORIE, (int) dBSportDataStat.getTotalCalories()).c(Element.ELEMENT_CALORIE_GOAL, dBSportDataStat.getCurrentDayCaloriesGoal()).c(Element.ELEMENT_MOVE_TIME, dBSportDataStat.getTotalMoveAboutTimes()).c(Element.ELEMENT_WORK_MINUTE, dBSportDataStat.getTotalWorkoutMinutes()).a());
            this = c8kVar;
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SportDataStat> g(List<DBSportDataStat> list, DataReadOption dataReadOption) {
        return i25.a.N(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSportDataStat> k(DataReadOption dataReadOption) {
        c8k c8kVar;
        c8k c8kVar2;
        List<DBSportDataStat> listO;
        long jMax = Math.max(dataReadOption.getStartTime(), SlicePageUtil.CHART_DETAILS_START_TIME);
        long endTime = dataReadOption.getEndTime();
        int readSportMode = dataReadOption.getReadSportMode();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int aggregateType = dataReadOption.getAggregateType();
        int iY = cgl.y(LocalDateTime.now().toLocalDate().format(DateTimeFormatter.ofPattern("yyyyMMdd")));
        if (aggregateType == 114) {
            List<DBSportDataStat> listQ = this.d.q(ssoid);
            wm4.c("SportDataStatStore", "readHasFragmentedWorkout: size=" + listQ.size() + ", who is " + ssoid);
            return listQ;
        }
        wm4.c("SportDataStatStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + jMax + Consistents.SPLIT_DOS + endTime + ", who is " + ssoid);
        int i = h55.i(jMax);
        int i2 = h55.i(endTime);
        List<DBSportDataStat> arrayList = new ArrayList<>();
        if (groupUnitType >= 1) {
            listO = this.d.o(k5f.d().j(dataReadOption));
            if (dataReadOption.getSortOrder() == 0) {
                t(iY, listO, listO.size() - 1);
            } else {
                t(iY, listO, 0);
            }
        } else {
            if (readSportMode == -2 && aggregateType == 108) {
                c8kVar = this;
                c8kVar.n(readSportMode, ssoid, i, i2, arrayList, this.d.r(ssoid, i, i2));
            } else {
                c8kVar = this;
                if (readSportMode != -3) {
                    if (aggregateType == 102) {
                        c8kVar2 = c8kVar;
                        arrayList = c8kVar2.d.u(ssoid, i, i2, -2);
                    } else if (aggregateType != 109) {
                        c8kVar.n(readSportMode, ssoid, i, i2, arrayList, c8kVar.d.u(ssoid, i, i2, readSportMode));
                        c8kVar2 = c8kVar;
                    } else {
                        c8kVar2 = c8kVar;
                        r5l.g(c8kVar2.a, readSportMode, ssoid, i, i2, arrayList);
                    }
                    c8kVar = c8kVar2;
                } else {
                    c8kVar.n(readSportMode, ssoid, i, i2, arrayList, c8kVar.d.u(ssoid, i, i2, readSportMode));
                }
            }
            c8kVar.t(iY, arrayList, arrayList.size() - 1);
            listO = arrayList;
        }
        wm4.c("SportDataStatStore", "readSportHealthData: " + listO.size());
        return listO;
    }

    public final void n(int i, String str, int i2, int i3, List<DBSportDataStat> list, List<DBSportDataStat> list2) {
        ConcurrentHashMap<String, String> concurrentHashMapB = s9k.INSTANCE.a().b(str, this.a, Arrays.asList(0, 5, 9, 10));
        int iY = cgl.y(concurrentHashMapB.get(str + "_0"));
        int iY2 = cgl.y(concurrentHashMapB.get(str + "_5"));
        int iY3 = cgl.y(concurrentHashMapB.get(str + "_9"));
        int iY4 = cgl.y(concurrentHashMapB.get(str + "_10"));
        for (int iM = i2; iM <= i3; iM = h55.m(h55.a(iM))) {
            DBSportDataStat dBSportDataStat = new DBSportDataStat();
            dBSportDataStat.setCurrentDayStepsGoal(iY > 0 ? iY : cgl.y(UserGoalInfo.STEPS_GOAL_DEFAULT));
            dBSportDataStat.setCurrentDayCaloriesGoal(iY2 > 0 ? iY2 : cgl.y(UserGoalInfo.CONSUMPTION_GOAL_DEFAULT));
            dBSportDataStat.setCurrentDayWorkoutGoal(iY3 > 0 ? iY3 : 30);
            dBSportDataStat.setCurrentDayMoveAboutTimesGoal(iY4 > 0 ? iY4 : 12);
            dBSportDataStat.setSportMode(i);
            dBSportDataStat.setDate(iM);
            list.add(dBSportDataStat);
        }
        for (DBSportDataStat dBSportDataStat2 : list2) {
            list.set((int) o(h55.a(i2), h55.a(dBSportDataStat2.getDate())), dBSportDataStat2);
        }
    }

    public final void p(DBSportDataStat dBSportDataStat, long j, long j2) {
        if (dBSportDataStat.getStartTimestamp() != j) {
            dBSportDataStat.setStartTimestamp(j);
        }
        if (dBSportDataStat.getTimestamp() != j2) {
            dBSportDataStat.setEndTimestamp(j2);
        }
        dBSportDataStat.setSyncStatus(0);
    }

    public final void q(DBSportDataStat dBSportDataStat, String str) {
        dBSportDataStat.setSportMode(-2);
        dBSportDataStat.setDeviceUniqueId(q42.dataProcess.c0());
        dBSportDataStat.setClientDataId("");
        dBSportDataStat.setSyncStatus(0);
        dBSportDataStat.setSsoid(str);
        ((b8k) uck.b(1002)).j(dBSportDataStat, false, true);
        wm4.c("SportDataStatStore", String.format("saveOneStatData save send broadcast insert, watch or band steps:%s, calories:%s, floor:%s, distance:%s, moveAbout:%s, exercise:%s ", Integer.valueOf(dBSportDataStat.getTotalSteps()), Long.valueOf(dBSportDataStat.getTotalCalories()), Integer.valueOf(dBSportDataStat.getTotalAltitudeOffset()), Integer.valueOf(dBSportDataStat.getTotalDistance()), Integer.valueOf(dBSportDataStat.getTotalMoveAboutTimes()), Integer.valueOf(dBSportDataStat.getTotalWorkoutMinutes())));
        z12.v(this.a);
    }

    public final boolean r(SportHealthData sportHealthData) {
        DBSportDataStat dBSportDataStat = (DBSportDataStat) nk8.a(nk8.g(sportHealthData), DBSportDataStat.class);
        if (dBSportDataStat == null || dBSportDataStat.getDate() == 0 || cgl.s(dBSportDataStat.getTotalSteps(), dBSportDataStat.getTotalDistance(), dBSportDataStat.getTotalCalories(), dBSportDataStat.getTotalAltitudeOffset(), dBSportDataStat.getTotalWorkoutMinutes(), dBSportDataStat.getTotalMoveAboutTimes())) {
            wm4.d("SportDataStatStore", "saveOneStatData data is null or date or value is not right!");
            return true;
        }
        wm4.a("SportDataStatStore", "saveOneStatData save sportStat: " + dBSportDataStat);
        int date = dBSportDataStat.getDate();
        String ssoid = dBSportDataStat.getSsoid();
        long jR = h55.r(h55.a(date));
        p(dBSportDataStat, jR, h55.l(jR));
        boolean zJ = ((b8k) uck.b(1002)).j(dBSportDataStat, false, false);
        if (-2 == dBSportDataStat.getSportMode()) {
            s(dBSportDataStat, date, ssoid, System.currentTimeMillis(), "saveOneStatData save from phone, phone steps: ", false);
            return zJ;
        }
        if (-3 == dBSportDataStat.getSportMode()) {
            q(dBSportDataStat, ssoid);
        }
        return zJ;
    }

    public final void s(DBSportDataStat dBSportDataStat, int i, String str, long j, String str2, boolean z) {
        DBOneTimeSportStat dBOneTimeSportStatJ;
        dBSportDataStat.setSportMode(-4);
        dBSportDataStat.setDeviceUniqueId(q42.dataProcess.c0());
        dBSportDataStat.setClientDataId("");
        if (z && (dBOneTimeSportStatJ = AppDatabase.M(this.a).b1().j(str, -4, i)) != null) {
            dBSportDataStat.setTotalCalories(dBSportDataStat.getTotalCalories() + dBOneTimeSportStatJ.getTotalCalories());
        }
        dBSportDataStat.setUpdateTimestamp(j);
        ((b8k) uck.b(1002)).j(dBSportDataStat, false, true);
        wm4.c("SportDataStatStore", str2 + dBSportDataStat.getTotalSteps() + ", date: " + dBSportDataStat.getDate());
    }

    public final void t(int i, List<DBSportDataStat> list, int i2) {
        if (l80.b(list)) {
            return;
        }
        DBSportDataStat dBSportDataStat = list.get(i2);
        if (dBSportDataStat.getDate() == i) {
            list.get(i2).setTotalStaticCal((dBSportDataStat.getTotalStaticCal() * h55.v()) / 1440);
        }
    }
}
