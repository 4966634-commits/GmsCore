package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBHeartRate;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.DBUserGoalInfo;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressure;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat;
import com.oplus.aiunit.vision.xzg;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class wlf {
    public static final Object a = new Object();

    public static void a(Context context, String str, int i, int i2) {
        int i3;
        wm4.c("ReStatUserOldData", "calHistoryPMDetail upgrade " + i + " start...");
        AppDatabase appDatabaseM = AppDatabase.M(context.getApplicationContext());
        long jCurrentTimeMillis = System.currentTimeMillis();
        do {
            List<DBPhysicalMentalStatus> listK = appDatabaseM.m0().k(str, 0L, jCurrentTimeMillis, 1, 10000);
            i3 = 0;
            if (!l80.b(listK)) {
                int size = listK.size();
                long startTimestamp = listK.get(size - 1).getStartTimestamp() - 1;
                wm4.c("ReStatUserOldData", "calHistoryPMDetail startTimestamp-1:" + startTimestamp);
                uck.b(1073).a(new ArrayList(listK), false);
                i3 = size;
                jCurrentTimeMillis = startTimestamp;
            }
        } while (i3 >= 10000);
        oei.b(str, i2);
        wm4.c("ReStatUserOldData", "calHistoryPMDetail upgrade " + i + " end!");
    }

    public static void b(Context context, String str, int i, int i2) {
        int i3;
        wm4.c("ReStatUserOldData", "insertSportMetadata upgrade " + i + " start...");
        AppDatabase appDatabaseM = AppDatabase.M(context.getApplicationContext());
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (true) {
            String str2 = str;
            List<DBOneTimeSport> listI = appDatabaseM.S0().i(0L, jCurrentTimeMillis, 50, str2);
            if (l80.b(listI)) {
                i3 = 0;
            } else {
                int size = listI.size();
                long startTimestamp = listI.get(size - 1).getStartTimestamp() - 1;
                cgl.E(listI);
                listI.clear();
                i3 = size;
                jCurrentTimeMillis = startTimestamp;
            }
            if (i3 < 50) {
                oei.b(str2, i2);
                wm4.c("ReStatUserOldData", "insertSportMetadata upgrade " + i + " end!");
                return;
            }
            str = str2;
        }
    }

    public static void c(Context context, String str, int i, int i2) {
        int i3;
        wm4.c("ReStatUserOldData", "insertTrackMetadata upgrade " + i + " start...");
        AppDatabase appDatabaseM = AppDatabase.M(context.getApplicationContext());
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (true) {
            String str2 = str;
            List<DBOneTimeSport> listI = appDatabaseM.S0().i(0L, jCurrentTimeMillis, 50, str2);
            if (l80.b(listI)) {
                i3 = 0;
            } else {
                int size = listI.size();
                long startTimestamp = listI.get(size - 1).getStartTimestamp() - 1;
                cgl.G(listI);
                listI.clear();
                i3 = size;
                jCurrentTimeMillis = startTimestamp;
            }
            if (i3 < 50) {
                oei.b(str2, i2);
                wm4.c("ReStatUserOldData", "insertTrackMetadata upgrade " + i + " end!");
                return;
            }
            str = str2;
        }
    }

    public static void d(String str, int i, int i2) {
        wm4.c("ReStatUserOldData", "invokeHrOnlineLearning upgrade " + i + " start...");
        long jCurrentTimeMillis = System.currentTimeMillis();
        n80.b(3).a("", jCurrentTimeMillis, jCurrentTimeMillis, false);
        oei.b(str, i2);
        wm4.c("ReStatUserOldData", "invokeHrOnlineLearning upgrade $currentVersion end.");
    }

    public static SupportSQLiteQuery e(String str) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.BloodPressure.DETAIL_TABLE_NAME).orderBy("measure_timestamp desc").selection("ssoid = ? and display = ?", new Object[]{str, 1}).create();
    }

    public static SupportSQLiteQuery f(String str) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBHeartRateTable.TABLE_NAME).orderBy("data_created_timestamp desc").selection("ssoid = ? and display = ?", new Object[]{str, 1}).create();
    }

    public static void g(Context context) {
        String strB = qm.a.b();
        if (TextUtils.isEmpty(strB)) {
            wm4.d("ReStatUserOldData", "reStatUserOldData() not get valid user login info");
        } else {
            i(context, strB);
        }
    }

    public static void h(Context context, String str, int i, int i2) {
        wm4.c("ReStatUserOldData", "refreshBloodPressureStat upgrade " + i + " start...");
        List<DBBloodPressure> listI = AppDatabase.M(context.getApplicationContext()).p().i(e(str));
        if (l80.b(listI)) {
            wm4.d("ReStatUserOldData", "stat() BP dbDataList is null or empty! upgrade " + i + " end!");
            oei.b(str, i2);
            return;
        }
        ArrayList arrayList = new ArrayList(listI);
        uck.b(1036).a(arrayList, true);
        oei.b(str, i2);
        wm4.c("ReStatUserOldData", "upgrade " + i + " end!");
        arrayList.clear();
        listI.clear();
    }

    public static void i(Context context, String str) {
        synchronized (a) {
            for (int iA = oei.a(str); iA < 32; iA++) {
                if (iA == 2) {
                    m(context, str, iA, iA + 1);
                } else if (iA == 11) {
                    o(context, str, iA, iA + 1);
                } else if (iA == 13) {
                    h(context, str, iA, iA + 1);
                } else if (iA == 7) {
                    c(context, str, iA, iA + 1);
                } else if (iA == 8) {
                    q(context, str, iA, iA + 1);
                } else if (iA == 9) {
                    p(context, str, iA, iA + 1);
                } else if (iA == 15) {
                    k(context, str, iA, iA + 1);
                } else if (iA == 16) {
                    l(context, str, iA, iA + 1);
                } else if (iA == 30) {
                    int i = iA + 1;
                    n(context, str, iA, i);
                    d(str, iA, i);
                } else {
                    if (iA != 31) {
                        switch (iA) {
                            case 20:
                                b(context, str, iA, iA + 1);
                                continue;
                            case 21:
                                a(context, str, iA, iA + 1);
                                continue;
                            case 22:
                                try {
                                    xzg.Companion companion = xzg.INSTANCE;
                                    int i2 = iA + 1;
                                    companion.b(context, str, iA, i2);
                                    companion.c(context, str, iA, i2);
                                    continue;
                                } catch (Throwable th) {
                                    throw th;
                                }
                        }
                        throw th;
                    }
                    i9c.a(context, str, iA, iA + 1);
                }
            }
        }
    }

    public static void j(DBUserGoalInfo dBUserGoalInfo, String str) {
        if (dBUserGoalInfo.getModifiedTime() <= 1) {
            dBUserGoalInfo.setValue(str);
            dBUserGoalInfo.setModifiedTime(1L);
        }
    }

    public static void k(Context context, String str, int i, int i2) {
        wm4.c("ReStatUserOldData", "updateGoals upgrade " + i + " start...");
        g6o g6oVarG1 = AppDatabase.M(context.getApplicationContext()).g1();
        List<DBUserGoalInfo> listD = g6oVarG1.d(str, Arrays.asList(0, 5, 9, 10));
        if (!l80.b(listD)) {
            for (DBUserGoalInfo dBUserGoalInfo : listD) {
                zx4.f(dBUserGoalInfo, 2);
                int type = dBUserGoalInfo.getType();
                if (type == 0) {
                    j(dBUserGoalInfo, UserGoalInfo.STEPS_GOAL_DEFAULT);
                } else if (type == 5) {
                    j(dBUserGoalInfo, UserGoalInfo.CONSUMPTION_GOAL_DEFAULT);
                } else if (type == 9) {
                    j(dBUserGoalInfo, UserGoalInfo.WORKOUT_GOAL_DEFAULT);
                } else if (type == 10) {
                    j(dBUserGoalInfo, UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT);
                }
                zx4.f(dBUserGoalInfo, 1);
            }
            List<Long> listA = g6oVarG1.a(listD);
            if (!l80.b(listA)) {
                wm4.c("ReStatUserOldData", "updateGoals result:" + listA.size());
            }
        }
        oei.b(str, i2);
        wm4.c("ReStatUserOldData", "updateGoals upgrade " + i + " end!");
    }

    public static void l(Context context, String str, int i, int i2) {
        wm4.c("ReStatUserOldData", "updateUserBoundDevice upgrade " + i + " start...");
        AppDatabase.M(context).f1().a(qm.a.a());
        oei.b(str, i2);
        wm4.c("ReStatUserOldData", "updateUserBoundDevice upgrade " + i + " end!");
    }

    public static void m(Context context, String str, int i, int i2) {
        wm4.c("ReStatUserOldData", "ReStatUserOldData upgrade " + i + " start...");
        List<DBHeartRate> listO = AppDatabase.M(context.getApplicationContext()).Y().o(f(str));
        if (l80.b(listO)) {
            wm4.d("ReStatUserOldData", "stat() dbHeartRateList is null or empty! upgrade " + i + " end!");
            oei.b(str, i2);
            return;
        }
        ArrayList arrayList = new ArrayList(listO);
        uck.b(1008).a(arrayList, true);
        oei.b(str, i2);
        wm4.c("ReStatUserOldData", "upgrade " + i + " end!");
        arrayList.clear();
        listO.clear();
    }

    public static void n(Context context, String str, int i, int i2) {
        int i3;
        wm4.c("ReStatUserOldData", "upgradeHeartRateStat upgrade " + i + " start...");
        AppDatabase appDatabaseM = AppDatabase.M(context.getApplicationContext());
        int i4 = h55.i(System.currentTimeMillis());
        while (true) {
            String str2 = str;
            List<DBHeartRateDataStat> listJ = appDatabaseM.Z().j(0, i4, 10000, 1, str2);
            if (l80.b(listJ)) {
                wm4.d("ReStatUserOldData", "upgradeHeartRateStat data is empty!");
                i3 = 0;
            } else {
                int size = listJ.size();
                int date = listJ.get(size - 1).getDate();
                wm4.c("ReStatUserOldData", "upgradeHeartRateStat endDate:" + date);
                Iterator<DBHeartRateDataStat> it = listJ.iterator();
                while (it.hasNext()) {
                    i99.d(it.next());
                }
                appDatabaseM.Z().a(listJ);
                i3 = size;
                i4 = date;
            }
            if (i3 < 10000) {
                oei.b(str2, i2);
                wm4.c("ReStatUserOldData", "upgradeHeartRateStat " + i + " end!");
                return;
            }
            str = str2;
        }
    }

    public static void o(Context context, String str, int i, int i2) {
        wm4.c("ReStatUserOldData", "upgradeOldSleepStat upgrade " + i + " start...");
        List<DBSleepDayStat> listQuery = AppDatabase.M(context.getApplicationContext()).A0().query(str);
        if (l80.b(listQuery)) {
            wm4.c("ReStatUserOldData", "upgradeOldSleepStat data is null or empty, upgrade " + i + " end!");
            oei.b(str, i2);
            return;
        }
        List<DBSleepDataStat> listQuery2 = AppDatabase.M(context.getApplicationContext()).F0().query(str);
        if (l80.b(listQuery2)) {
            wm4.c("ReStatUserOldData", "upgradeOldSleepStat data is null or empty, upgrade " + i + " end!");
            oei.b(str, i2);
            return;
        }
        HashMap<String, DBSleepDayStat> mapN = f2j.n(listQuery);
        for (DBSleepDataStat dBSleepDataStat : listQuery2) {
            DBSleepDayStat dBSleepDayStat = mapN.get(dBSleepDataStat.getSsoid() + "_" + dBSleepDataStat.getDate());
            if (dBSleepDayStat != null && dBSleepDayStat.getTotalSleepTime() != dBSleepDataStat.getTotalSleepTime()) {
                wm4.c("ReStatUserOldData", "upgradeOldSleepStat setData update, total:" + dBSleepDayStat.getTotalSleepTime() + ", date:" + dBSleepDataStat.getDate());
                dBSleepDataStat.setFallAsleep(cgl.g(dBSleepDayStat.getSleepInTime(), true));
                dBSleepDataStat.setSleepOut(cgl.g(dBSleepDayStat.getSleepOutTime(), false));
                dBSleepDataStat.setTotalSleepTime((long) dBSleepDayStat.getTotalSleepTime());
                dBSleepDataStat.setTotalDeepSleepTime((long) dBSleepDayStat.getTotalDeepSleepTime());
                dBSleepDataStat.setTotalLightlySleepTime((long) dBSleepDayStat.getTotalLightlySleepTime());
                dBSleepDataStat.setTotalRemTime(dBSleepDayStat.getTotalREMSleepTime());
                dBSleepDataStat.setTotalWakeUpTime(dBSleepDayStat.getTotalWakeTime());
                dBSleepDataStat.setSyncStatus(0);
                dBSleepDataStat.setUpdated(1);
            }
        }
        List<Long> listA = AppDatabase.M(context.getApplicationContext()).F0().a(listQuery2);
        if (!l80.b(listA)) {
            wm4.c("ReStatUserOldData", "upgradeOldSleepStat result:" + listA.size());
            mapN.clear();
            listQuery2.clear();
        }
        oei.b(str, i2);
        wm4.c("ReStatUserOldData", "upgradeOldSleepStat " + i + " end!");
    }

    public static void p(Context context, String str, int i, int i2) {
        wm4.c("ReStatUserOldData", "upgradeSleepStat upgrade " + i + " start...");
        List<String> listJ = AppDatabase.M(context.getApplicationContext()).x0().j();
        if (listJ == null || listJ.size() != 1) {
            wm4.d("ReStatUserOldData", "upgradeSleepStat detail data id is invalid! upgrade " + i + " end!");
            oei.b(str, i2);
            return;
        }
        List<DBSleepDataStat> listQuery = AppDatabase.M(context.getApplicationContext()).F0().query("");
        if (!l80.b(listQuery)) {
            Iterator<DBSleepDataStat> it = listQuery.iterator();
            while (it.hasNext()) {
                it.next().setSsoid(listJ.get(0));
            }
            List<Long> listInsertData = AppDatabase.M(context.getApplicationContext()).F0().insertData(listQuery);
            if (!l80.b(listInsertData)) {
                wm4.c("ReStatUserOldData", "upgradeSleepStat result:" + listInsertData.size());
            }
            listQuery.clear();
        }
        oei.b(str, i2);
        wm4.c("ReStatUserOldData", "upgradeSleepStat " + i + " end!");
    }

    public static void q(Context context, String str, int i, int i2) {
        wm4.c("ReStatUserOldData", "upgradeSpo2 upgrade " + i + " start...");
        List<DBBloodOxygenSaturation> listL = AppDatabase.M(context.getApplicationContext()).n().l(str, 1);
        if (l80.b(listL)) {
            wm4.d("ReStatUserOldData", "stat() dbBloodOxygenSaturationList is null or empty! upgrade " + i + " end!");
            oei.b(str, i2);
            return;
        }
        ArrayList arrayList = new ArrayList(listL);
        uck.b(1014).a(arrayList, true);
        oei.b(str, i2);
        wm4.c("ReStatUserOldData", "upgrade " + i + " end!");
        arrayList.clear();
        listL.clear();
    }
}
