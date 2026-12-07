package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBHearingHealth;
import com.heytap.databaseengineservice.db.table.DBHeartRate;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.heytap.databaseengineservice.db.table.DBTrackTemp;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressure;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import com.heytap.databaseengineservice.db.table.relax.DBRelax;
import com.heytap.databaseengineservice.db.table.stress.DBStress;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperature;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.qq9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;

/* loaded from: classes8.dex */
public class z4d {
    public final em a;
    public final dhd b;
    public final y6k c;
    public final prn d;
    public final AppDatabase e;
    public final Context f;

    public static class a {
        public static final z4d a = new z4d();
    }

    public static /* synthetic */ void a(long[] jArr, SportHealthData sportHealthData) {
        jArr[0] = sportHealthData.getStartTimestamp();
    }

    public static /* synthetic */ void b(long[] jArr, SportHealthData sportHealthData) {
        jArr[0] = sportHealthData.getStartTimestamp();
    }

    public static z4d h() {
        return a.a;
    }

    public int c(String str) {
        return this.d.delete(str);
    }

    public List<DBOneTimeSport> d(String str, long j, long j2, int i) {
        return this.b.o(str, j, j2, f(i));
    }

    public List<DBSportDataStat> e(String str, int i, int i2, int i3) {
        return this.c.p(str, i, i2, i3);
    }

    public List<Integer> f(int i) {
        ArrayList arrayList = new ArrayList();
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    arrayList.add(3);
                    return arrayList;
                }
                if (i != 7) {
                    if (i != 10 && i != 22 && i != 127) {
                        if (i != 809) {
                            if (i != 909 && i != 40) {
                                if (i != 41) {
                                    if (i != 43 && i != 44) {
                                        switch (i) {
                                            case 13:
                                            case 14:
                                            case 15:
                                            case 16:
                                            case 17:
                                            case 18:
                                                break;
                                            case 19:
                                                break;
                                            default:
                                                arrayList.add(Integer.valueOf(i));
                                                break;
                                        }
                                        return arrayList;
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList.add(7);
                arrayList.add(Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.OPEN_WATER_SWIMMING_VALUE));
                return arrayList;
            }
            arrayList.add(2);
            arrayList.add(10);
            arrayList.add(16);
            arrayList.add(15);
            arrayList.add(14);
            arrayList.add(13);
            arrayList.add(18);
            arrayList.add(17);
            arrayList.add(22);
            arrayList.add(127);
            arrayList.add(40);
            arrayList.add(43);
            arrayList.add(44);
            arrayList.add(Integer.valueOf(ScreenMirrorSportProto.OPPO_SPORT_TYPE.PLAYGROUND_RUN_VALUE));
            return arrayList;
        }
        arrayList.add(1);
        arrayList.add(19);
        arrayList.add(41);
        return arrayList;
    }

    public List<DBOneTimeSport> g(String str, long j, long j2, int i) {
        return this.b.h(str, j, j2, f(i));
    }

    public List<DBOneTimeSport> i(String str, String str2, long j, long j2, int i) {
        return this.b.q(str, str2, j, j2, f(i));
    }

    public List<DBOneTimeSport> j(String str, long j, long j2, int i) {
        return this.b.v(str, j, j2, f(i));
    }

    public List<DBTrackTemp> k(String str) {
        return this.d.query(str);
    }

    public long l(DBOneTimeSport dBOneTimeSport) {
        zm4.INSTANCE.a(dBOneTimeSport);
        cgl.G(Collections.singletonList(dBOneTimeSport));
        cgl.E(Collections.singletonList(dBOneTimeSport));
        png.t(this.e, dBOneTimeSport);
        return this.b.z(dBOneTimeSport).longValue();
    }

    public long m(DBTrackTemp dBTrackTemp) {
        return this.d.b(dBTrackTemp).longValue();
    }

    public final void n(List<SportHealthData> list) {
        final long[] jArr = {h55.q(System.currentTimeMillis())};
        final long[] jArr2 = {h55.p(System.currentTimeMillis())};
        Optional<SportHealthData> optionalMin = list.stream().min(Comparator.comparing(new Function() { // from class: com.oplus.aiunit.vision.w4d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((SportHealthData) obj).getStartTimestamp());
            }
        }));
        Optional<SportHealthData> optionalMax = list.stream().max(Comparator.comparing(new Function() { // from class: com.oplus.aiunit.vision.w4d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((SportHealthData) obj).getStartTimestamp());
            }
        }));
        optionalMin.ifPresent(new Consumer() { // from class: com.oplus.aiunit.vision.x4d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                z4d.a(jArr, (SportHealthData) obj);
            }
        });
        optionalMax.ifPresent(new Consumer() { // from class: com.oplus.aiunit.vision.y4d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                z4d.b(jArr2, (SportHealthData) obj);
            }
        });
        n80.b(1).a(list.get(0).getDeviceUniqueId(), jArr[0], jArr2[0], true);
    }

    public void o(int i) {
        wm4.a("OIHealthManagerHelper", "onDeviceConnectChanged enter");
        if (i != 0) {
            if (i == 1) {
                wm4.a("OIHealthManagerHelper", "device disconnected to phone");
                g00.a(this.f, "com.heytap.databaseengineservice.action.PHYSICAL_FITNESS.INIT_WORKOUT");
                return;
            }
            return;
        }
        wm4.a("OIHealthManagerHelper", "device connected to phone success");
        qq9.c cVar = q42.spData;
        if (System.currentTimeMillis() - cVar.getLong(cVar.l(), 0L) <= 86400000) {
            wm4.a("OIHealthManagerHelper", "start gomore timed task");
            g00.b(this.f, 86400000L, "com.heytap.databaseengineservice.action.PHYSICAL_FITNESS.INIT_WORKOUT");
            return;
        }
        wm4.c("OIHealthManagerHelper", "start gomore init workout");
        Intent intent = new Intent();
        intent.setAction("com.heytap.databaseengineservice.action.PHYSICAL_FITNESS.INIT_WORKOUT");
        intent.setPackage(this.f.getPackageName());
        intent.putExtra("immediately", true);
        this.f.sendBroadcast(intent);
    }

    public void p(List<SportHealthData> list, int i) {
        wm4.c("OIHealthManagerHelper", "processDataStat tableType = " + i + ", size is " + list.size());
        switch (i) {
            case 1001:
                q(list, i, DBSportDataDetail.class);
                break;
            case 1004:
                q(list, i, DBOneTimeSport.class);
                break;
            case 1008:
                q(list, i, DBHeartRate.class);
                break;
            case 1010:
                n(list);
                break;
            case 1014:
                q(list, i, DBBloodOxygenSaturation.class);
                break;
            case 1017:
                q(list, i, DBStress.class);
                break;
            case 1024:
                q(list, i, DBRelax.class);
                break;
            case 1036:
                q(list, i, DBBloodPressure.class);
                break;
            case 1038:
                q(list, i, DBHearingHealth.class);
                break;
            case 1058:
                q(list, i, DBBloodSugar.class);
                break;
            case 1063:
                q(list, i, DBWristTemperature.class);
                break;
        }
    }

    public final void q(List<SportHealthData> list, int i, Class<? extends SportHealthData> cls) {
        List<SportHealthData> listD = nk8.d(nk8.g(list), cls);
        wm4.a("OIHealthManagerHelper", "processDataStat " + i + " = " + listD);
        uck.b(i).a(listD, false);
    }

    public void r(DBOneTimeSport dBOneTimeSport) {
        cgl.G(Collections.singletonList(dBOneTimeSport));
        cgl.E(Collections.singletonList(dBOneTimeSport));
        png.t(this.e, dBOneTimeSport);
        this.b.r(dBOneTimeSport);
    }

    public void s(String str, String str2, int i, List<Integer> list) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = 5;
        int i9 = 10;
        if (Arrays.asList(0, 5, 10, 9, 6, 7).contains(Integer.valueOf(i))) {
            List<DBSportDataStat> listS = this.c.s(str2, list, h55.i(System.currentTimeMillis()));
            if (l80.b(listS)) {
                return;
            }
            for (DBSportDataStat dBSportDataStat : listS) {
                if (i == 0) {
                    try {
                        i2 = Integer.parseInt(str);
                    } catch (NumberFormatException unused) {
                        i2 = Integer.parseInt(UserGoalInfo.STEPS_GOAL_DEFAULT);
                    }
                    if (i2 != dBSportDataStat.getCurrentDayStepsGoal()) {
                        dBSportDataStat.setStepsGoalComplete(dBSportDataStat.getTotalSteps() >= i2 ? 1 : 0);
                        dBSportDataStat.setCurrentDayStepsGoal(i2);
                        dBSportDataStat.setSyncStatus(0);
                        dBSportDataStat.setUpdated(1);
                    }
                } else if (i == i8) {
                    try {
                        i3 = Integer.parseInt(str);
                    } catch (NumberFormatException unused2) {
                        i3 = Integer.parseInt(UserGoalInfo.CONSUMPTION_GOAL_DEFAULT);
                    }
                    if (i3 != dBSportDataStat.getCurrentDayCaloriesGoal()) {
                        dBSportDataStat.setCaloriesGoalComplete(dBSportDataStat.getTotalCalories() >= ((long) i3) ? 1 : 0);
                        dBSportDataStat.setCurrentDayCaloriesGoal(i3);
                        dBSportDataStat.setSyncStatus(0);
                        dBSportDataStat.setUpdated(1);
                    }
                } else if (i == 6) {
                    try {
                        i4 = Integer.parseInt(str);
                    } catch (NumberFormatException e) {
                        wm4.b("OIHealthManagerHelper", "MJK_TOTAL_CALORIES_GOAL e = " + e.getMessage());
                        i4 = 0;
                    }
                    if (i4 != dBSportDataStat.getMjkTotalCaloriesGoal()) {
                        dBSportDataStat.setMjkTotalCaloriesGoal(i4);
                        dBSportDataStat.setSyncStatus(0);
                        dBSportDataStat.setUpdated(1);
                    }
                } else if (i == 7) {
                    try {
                        i5 = Integer.parseInt(str);
                    } catch (NumberFormatException e2) {
                        wm4.b("OIHealthManagerHelper", "MJK_INTAKE_CALORIES_GOAL e = " + e2.getMessage());
                        i5 = 0;
                    }
                    if (i5 != dBSportDataStat.getMjkIntakeCaloriesGoal()) {
                        dBSportDataStat.setMjkIntakeCaloriesGoal(i5);
                        dBSportDataStat.setSyncStatus(0);
                        dBSportDataStat.setUpdated(1);
                    }
                } else if (i == 9) {
                    try {
                        i6 = Integer.parseInt(str);
                    } catch (NumberFormatException unused3) {
                        i6 = Integer.parseInt(UserGoalInfo.WORKOUT_GOAL_DEFAULT);
                    }
                    if (i6 != dBSportDataStat.getCurrentDayWorkoutGoal()) {
                        dBSportDataStat.setWorkoutGoalComplete(dBSportDataStat.getTotalWorkoutMinutes() >= i6 ? 1 : 0);
                        dBSportDataStat.setCurrentDayWorkoutGoal(i6);
                        dBSportDataStat.setSyncStatus(0);
                        dBSportDataStat.setUpdated(1);
                    }
                } else if (i == i9) {
                    try {
                        i7 = Integer.parseInt(str);
                    } catch (NumberFormatException unused4) {
                        i7 = Integer.parseInt(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT);
                    }
                    if (i7 != dBSportDataStat.getCurrentDayMoveAboutTimesGoal()) {
                        dBSportDataStat.setMoveAboutTimesGoalComplete(dBSportDataStat.getTotalMoveAboutTimes() >= i7 ? 1 : 0);
                        dBSportDataStat.setCurrentDayMoveAboutTimesGoal(i7);
                        dBSportDataStat.setSyncStatus(0);
                        dBSportDataStat.setUpdated(1);
                    }
                }
                dBSportDataStat.setDayGoalComplete(dBSportDataStat.getStepsGoalComplete() & dBSportDataStat.getCaloriesGoalComplete() & dBSportDataStat.getWorkoutGoalComplete() & dBSportDataStat.getMoveAboutTimesGoalComplete());
                i8 = 5;
                i9 = 10;
            }
            this.c.b(listS);
        }
    }

    public int t(DBTrackTemp dBTrackTemp) {
        return this.d.a(dBTrackTemp);
    }

    public z4d() {
        Context contextC = q42.common.c();
        this.f = contextC;
        AppDatabase appDatabaseM = AppDatabase.M(contextC);
        this.e = appDatabaseM;
        this.a = appDatabaseM.j();
        this.b = appDatabaseM.S0();
        this.c = appDatabaseM.Q0();
        this.d = appDatabaseM.c1();
    }
}
