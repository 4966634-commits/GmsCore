package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.oplus.aiunit.vision.qq9;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class o2m {
    public static String c = null;
    public static z4d d = null;
    public static boolean e = false;
    public static boolean f = false;
    public static final Object g = new Object();
    public static final Object h = new Object();
    public final Context a;
    public final List<Integer> b;

    public static class a {

        @SuppressLint({"StaticFieldLeak"})
        public static final o2m a = new o2m();
    }

    public static void A(boolean z) {
        f = z;
        Object obj = g;
        synchronized (obj) {
            if (!z) {
                try {
                    obj.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static o2m i() {
        d = z4d.h();
        c = qm.a.b();
        return a.a;
    }

    public void B(String str, long j) {
        q42.spData.s(q42.spData.v() + str, j);
    }

    public void C(String str, int i) {
        q42.spData.L("syncSp", "stepGoal_" + str, i);
    }

    public final void D(String str) {
        q42.spData.K("syncSp", "lastSyncBeginTime" + str, System.currentTimeMillis());
    }

    public void E(String str, Long l) {
        q42.spData.K("syncSp", "totalCalorie_" + str, l.longValue());
    }

    public void F(String str, int i) {
        q42.spData.L("syncSp", "totalStep_" + str, i);
    }

    public final void G(long j, int i, int i2, long j2, int i3, long j3) {
        int iY = cgl.y(LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().format(DateTimeFormatter.ofPattern("yyyyMMdd")));
        wm4.c("SyncControl", "setSportData, date: " + iY + ", steps: " + i + ", distance: " + i2 + ", cal: " + j2 + ", lastSyncTotalSteps:" + i3 + ", lastSyncTotalCal:" + j3);
        if (i > i3 || j2 > j3) {
            DBSportDataStat dBSportDataStat = new DBSportDataStat();
            dBSportDataStat.setSsoid(qm.a.b());
            dBSportDataStat.setDeviceUniqueId(q42.dataProcess.c0());
            dBSportDataStat.setDate(iY);
            dBSportDataStat.setSportMode(-2);
            dBSportDataStat.setTotalSteps(i);
            dBSportDataStat.setTotalDistance(i2);
            dBSportDataStat.setTotalCalories(j2);
            dBSportDataStat.setSyncStatus(0);
            dBSportDataStat.setTimezone(h55.s(null));
            dBSportDataStat.setUpdateTimestamp(j);
            wm4.a("SyncControl", "sport mode all: " + dBSportDataStat);
            ((b8k) uck.b(1002)).j(dBSportDataStat, false, true);
            dBSportDataStat.setSportMode(-4);
            ((b8k) uck.b(1002)).j(dBSportDataStat, false, false);
        }
    }

    public void H(String str, boolean z) {
        q42.spData.M("syncSp", "userFirstSyncKey_" + str, z);
    }

    public void I(DataSyncOption dataSyncOption) {
        wm4.c("SyncControl", "startSyncData() synCloud!");
        boolean zA = q42.com.platform.account.webview.constant.Constants.PRODUCT java.lang.String.a();
        if (nl0.f() && !zA) {
            f2b.o("SyncControl", "startSyncData isNotHealthCloudVersion");
            return;
        }
        if (f()) {
            return;
        }
        int syncDataType = dataSyncOption.getSyncDataType();
        int syncAction = dataSyncOption.getSyncAction();
        if ("0".equals(x()) && !zA) {
            if (1000 == syncDataType) {
                wm4.c("SyncControl", "startSyncData() syncStatue is false, only sync userInfo! type:" + syncDataType);
                dataSyncOption.setSyncDataType(3);
                syncDataType = 3;
            } else if (3 != syncDataType) {
                wm4.c("SyncControl", "startSyncData() syncStatue is false, end sync! type:" + syncDataType);
                z12.b(this.a, syncAction, syncDataType);
                return;
            }
        }
        d(c);
        wm4.c("SyncControl", String.format("startSyncData() syncType:%s, syncAction:%s ", Integer.valueOf(syncDataType), Integer.valueOf(syncAction)));
        if ((syncDataType == 1000 || syncDataType == 1) && !t() && syncDataType == 1) {
            wm4.d("SyncControl", String.format("startSyncData() steps and calories not change!! syncType:%s, syncAction:%s ", Integer.valueOf(syncDataType), Integer.valueOf(dataSyncOption.getSyncAction())));
            z12.b(this.a, syncAction, syncDataType);
        } else {
            synchronized (h) {
                g(dataSyncOption);
            }
        }
    }

    public final boolean J(int i, String str) {
        return Math.abs(System.currentTimeMillis() - p(str)) < 10000 && 1000 == i;
    }

    public final void K(int i, long j) {
        Bundle bundleA = q42.operationSport.a(this.a.getApplicationContext());
        int i2 = (int) bundleA.getLong("step");
        int i3 = (int) (bundleA.getDouble("distance") * 1000.0d);
        long j2 = (int) (bundleA.getDouble("calorie") * 1000.0d);
        long j3 = bundleA.getLong("timeStamp");
        if (h55.i(j3) == h55.i(System.currentTimeMillis())) {
            wm4.c("SyncControl", "getSteps from provider:\nproviderSteps: " + i2 + "\nproviderDistance:" + i3 + "\nproviderCalories:" + j2 + "\nproviderTime:" + j3);
            G(j3, i2, i3, j2, i, j);
        }
    }

    public void a(DataSyncOption dataSyncOption) {
        if (dataSyncOption.getSyncDataType() == 1 ? e(d(c)) : true) {
            I(dataSyncOption);
        }
    }

    public final void b(int i, String str) {
        if (2 == i) {
            q42.spData.L("syncSp", "statSyncTotalNum", o() + 1);
        } else {
            D(str);
        }
        q42.spData.r("appAutoSyncTimes", q42.spData.getInt("appAutoSyncTimes", 0) + 1);
    }

    public final boolean c(int i, String str) {
        long jAbs = Math.abs(System.currentTimeMillis() - l(str));
        if (jAbs > 3600000) {
            return true;
        }
        if (2 == i && e) {
            wm4.d("SyncControl", "basicAutoSyncCondition thousands steps sync!");
            return true;
        }
        wm4.d("SyncControl", "basicAutoSyncCondition the app has sync too quick, intervalTime is " + jAbs);
        return false;
    }

    public final int d(String str) {
        int i = h55.i(System.currentTimeMillis());
        int iH = h();
        wm4.c("SyncControl", "checkCurrentDayInSP currentDay: " + i + ",oldDay: " + iH);
        if (i != iH) {
            z(i);
            E(str, 0L);
            F(str, 0);
        }
        return i;
    }

    public final boolean e(int i) {
        List<DBSportDataStat> listE = d.e(c, i, i, -2);
        if (l80.b(listE)) {
            return false;
        }
        DBSportDataStat dBSportDataStat = listE.get(0);
        int totalSteps = dBSportDataStat.getTotalSteps();
        long totalCalories = dBSportDataStat.getTotalCalories();
        int currentDayStepsGoal = dBSportDataStat.getCurrentDayStepsGoal();
        long currentDayCaloriesGoal = dBSportDataStat.getCurrentDayCaloriesGoal();
        int iN = n(c);
        long jLongValue = m(c).longValue();
        int iK = k(c);
        long j = j(c);
        e = (totalSteps / 1000) - (iN / 1000) >= 1;
        wm4.c("SyncControl", "todaySteps: " + totalSteps + ",todayCalories: " + totalCalories + ", todayStepGoal: " + currentDayStepsGoal + ", todayCalGoal: " + currentDayCaloriesGoal + ",lastTotalStep: " + iN + ",lastTotalCalorie: " + jLongValue + ", lastStepGoal: " + iK + ", lastCalGoal: " + j);
        return (currentDayStepsGoal != iK && currentDayStepsGoal > 0) || (currentDayCaloriesGoal != j && currentDayCaloriesGoal > 0) || e;
    }

    public final boolean f() {
        qq9.c cVar = q42.spData;
        if (System.currentTimeMillis() - cVar.R(cVar.g0(), q42.spData.t(), System.currentTimeMillis()) <= 604800000) {
            return false;
        }
        List<DBSportDataStat> listF = AppDatabase.M(this.a).Q0().f(20190101, h55.i(System.currentTimeMillis()), 5000, 0, c);
        if (l80.b(listF)) {
            wm4.c("SyncControl", "startSyncData() user did not have step for too long, end sync!");
            return true;
        }
        Iterator<DBSportDataStat> it = listF.iterator();
        while (it.hasNext()) {
            if (it.next().getSportMode() == -3) {
                qq9.c cVar2 = q42.spData;
                cVar2.K(cVar2.g0(), q42.spData.t(), System.currentTimeMillis());
                return false;
            }
        }
        wm4.c("SyncControl", "startSyncData() user did not start app for too long, end sync!");
        return true;
    }

    public final void g(DataSyncOption dataSyncOption) {
        wm4.c("SyncControl", "startSync hiSyncOption = " + dataSyncOption + ", who = " + c);
        int syncAction = dataSyncOption.getSyncAction();
        int syncDataType = dataSyncOption.getSyncDataType();
        if (J(dataSyncOption.getSyncDataType(), dataSyncOption.getSsoid())) {
            wm4.d("SyncControl", "doSync sync time interval is lower than 10 second!, sync action is " + syncAction + ", sync data type is " + syncDataType);
            z12.b(this.a, syncAction, syncDataType);
            return;
        }
        if (!w(dataSyncOption, c)) {
            wm4.d("SyncControl", "doSync para check fail!");
            z12.b(this.a, syncAction, syncDataType);
            return;
        }
        if (v()) {
            if (f || !q(c)) {
                if (Math.abs(System.currentTimeMillis() - p(c)) > 3600000) {
                    wm4.d("SyncControl", "startSync sync timeout over 1 hour, reset syncing");
                    A(false);
                } else if (!this.b.contains(Integer.valueOf(dataSyncOption.getSyncDataType())) || q(c)) {
                    wm4.d("SyncControl", "startSync it is syncing right now! hiSyncOption is " + dataSyncOption);
                    mam.c(dataSyncOption.getSyncAction());
                    mam.b(this.a);
                    return;
                }
            } else {
                if (dataSyncOption.getSyncDataType() != 1000) {
                    wm4.d("SyncControl", "startSync first sync not completed, block non-ALL sync! hiSyncOption is " + dataSyncOption);
                    z12.b(this.a, syncAction, syncDataType);
                    return;
                }
                wm4.c("SyncControl", "startSync first sync not completed and not syncing, allow ALL sync retry");
            }
        }
        if (syncAction != 0 && !r(dataSyncOption.getSyncAction(), dataSyncOption.getSsoid())) {
            wm4.d("SyncControl", "if can auto sync not!");
            return;
        }
        if (!s()) {
            z12.s(this.a);
            z12.b(this.a, syncAction, syncDataType);
            wm4.d("SyncControl", "if can sync not!");
        } else {
            if (1000 == dataSyncOption.getSyncDataType()) {
                y(c);
            }
            wm4.c("SyncControl", "synCloud() start");
            new p25(c, dataSyncOption).h();
            b(dataSyncOption.getSyncAction(), dataSyncOption.getSsoid());
        }
    }

    public final int h() {
        return q42.spData.W("syncSp", "currentDay", 0);
    }

    public final long j(String str) {
        return q42.spData.getLong(q42.spData.v() + str, 0L);
    }

    public final int k(String str) {
        return q42.spData.W("syncSp", "stepGoal_" + str, 0);
    }

    public final long l(String str) {
        return q42.spData.R("syncSp", "lastSyncBeginTime" + str, 0L);
    }

    public final Long m(String str) {
        return Long.valueOf(q42.spData.getLong("totalCalorie_" + str, 0L));
    }

    public final int n(String str) {
        return q42.spData.W("syncSp", "totalStep_" + str, 0);
    }

    public final int o() {
        return q42.spData.W("syncSp", "statSyncTotalNum", 0);
    }

    public final long p(String str) {
        return q42.spData.R("syncSp", "syncServiceStartTimes" + str, 0L);
    }

    public boolean q(String str) {
        return q42.spData.d0("syncSp", "userFirstSyncKey_" + str, true);
    }

    public final boolean r(int i, String str) {
        if (c(i, str)) {
            return true;
        }
        wm4.d("SyncControl", "ifCanAutoSync basicSyncCondition is false");
        return false;
    }

    public final boolean s() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getApplicationContext().getSystemService("connectivity");
        try {
            networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        } catch (Exception e2) {
            wm4.b("SyncControl", "ifCanSync not! get networkCapabilities e = " + e2.getMessage());
            networkCapabilities = null;
        }
        if (networkCapabilities == null || !networkCapabilities.hasCapability(12)) {
            wm4.d("SyncControl", "ifCanSync not! no networkConnected");
            return false;
        }
        if (u()) {
            return true;
        }
        wm4.d("SyncControl", "ifCanSync not! not login in database");
        return false;
    }

    public final boolean t() {
        long j;
        long totalCalories;
        long currentDayCaloriesGoal;
        int totalSteps;
        int currentDayStepsGoal;
        boolean z;
        int iN = n(c);
        long jLongValue = m(c).longValue();
        int iK = k(c);
        long j2 = j(c);
        K(iN, jLongValue);
        DBSportDataStat dBSportDataStatJ = AppDatabase.M(this.a).Q0().j(c, -2, h55.i(System.currentTimeMillis()));
        if (dBSportDataStatJ != null) {
            totalSteps = dBSportDataStatJ.getTotalSteps();
            totalCalories = dBSportDataStatJ.getTotalCalories();
            currentDayStepsGoal = dBSportDataStatJ.getCurrentDayStepsGoal();
            currentDayCaloriesGoal = dBSportDataStatJ.getCurrentDayCaloriesGoal();
            StringBuilder sb = new StringBuilder();
            j = 0;
            sb.append("getSteps from db:\ndbSteps: ");
            sb.append(dBSportDataStatJ.getTotalSteps());
            sb.append("\ndbDistance: ");
            sb.append(dBSportDataStatJ.getTotalDistance());
            sb.append("\ndbCalories: ");
            sb.append(dBSportDataStatJ.getTotalCalories());
            sb.append("\ndate:");
            sb.append(dBSportDataStatJ.getDate());
            wm4.c("SyncControl", sb.toString());
        } else {
            j = 0;
            totalCalories = 0;
            currentDayCaloriesGoal = 0;
            totalSteps = 0;
            currentDayStepsGoal = 0;
        }
        if (totalSteps > iN) {
            e = (totalSteps / 1000) - (iN / 1000) >= 1;
            z = true;
        } else {
            z = false;
        }
        if (totalCalories > jLongValue) {
            z = true;
        }
        if (currentDayStepsGoal != iK && currentDayStepsGoal > 0) {
            z = true;
        }
        if (currentDayCaloriesGoal == j2 || currentDayCaloriesGoal <= j) {
            return z;
        }
        return true;
    }

    public final boolean u() {
        if (!TextUtils.isEmpty(c) && !c.contains("com.")) {
            return true;
        }
        wm4.d("SyncControl", "isLogin user can not sync");
        return false;
    }

    public final boolean v() {
        return f || q(c);
    }

    public final boolean w(DataSyncOption dataSyncOption, String str) {
        if (dataSyncOption == null) {
            wm4.d("SyncControl", "paraCheck dataSyncOption is null");
            return false;
        }
        if (l80.a(str)) {
            wm4.d("SyncControl", "paraCheck who is null or empty");
            return false;
        }
        if (fhm.a(dataSyncOption.getSyncDataType())) {
            return true;
        }
        wm4.d("SyncControl", "paraCheck error syncType type is " + dataSyncOption.getSyncDataType());
        return false;
    }

    public final String x() {
        String strF = q42.common.f();
        wm4.c("SyncControl", "querySyncState, value is: " + strF);
        return strF;
    }

    public final void y(String str) {
        q42.spData.K("syncSp", "syncServiceStartTimes" + str, System.currentTimeMillis());
    }

    public final void z(int i) {
        q42.spData.L("syncSp", "currentDay", i);
    }

    public o2m() {
        this.a = q42.common.c();
        this.b = Arrays.asList(3, 4, 5, 17, 18);
    }
}
