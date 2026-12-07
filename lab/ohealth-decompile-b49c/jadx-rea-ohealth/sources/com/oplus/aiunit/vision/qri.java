package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import com.heytap.databaseengine.model.DisturbSleep;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import com.heytap.databaseengineservice.db.table.snore.DBOsaResult;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreResult;
import com.heytap.health.sleepcheck.jni.SleepAnalysisAlgorithm;
import com.heytap.health.sleepcheck.jni.SleepLogListener;
import com.heytap.health.sleepcheck.para.OsaResult;
import com.heytap.health.sleepcheck.para.SnoreUserBean;
import com.heytap.health.sleepcheck.result.SleepCheckAndSleepScoreResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class qri extends mv8 {

    public class a implements SleepLogListener {
        public a() {
        }

        @Override // com.heytap.health.sleepcheck.jni.SleepLogListener
        public void debug(String str) {
            wm4.a("SleepAlgDataProcess", str);
        }

        @Override // com.heytap.health.sleepcheck.jni.SleepLogListener
        public void error(String str) {
            wm4.b("SleepAlgDataProcess", str);
        }

        @Override // com.heytap.health.sleepcheck.jni.SleepLogListener
        public void info(String str) {
            wm4.c("SleepAlgDataProcess", str);
        }
    }

    @Override // com.oplus.aiunit.vision.uo9
    public void a(final String str, final long j, final long j2, final boolean z) {
        wm4.c("SleepAlgDataProcess", "process start...");
        this.d.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ori
            @Override // java.lang.Runnable
            public final void run() {
                this.i.q(j, j2, z, str);
            }
        });
    }

    public final void j(HashMap<Integer, List<DBSleep>> map) {
        Iterator<Map.Entry<Integer, List<DBSleep>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            uck.b(1011).a(Collections.singletonList(new afj().c(it.next().getValue())), false);
        }
    }

    public final void k(int i, byte[] bArr, long j, ArrayMap<Long, Integer> arrayMap) {
        for (int i2 = 0; i2 < i; i2++) {
            Integer num = arrayMap.get(Long.valueOf((i2 * 60000) + j));
            if (num != null) {
                if (num.intValue() > 45) {
                    bArr[i2] = 1;
                } else {
                    bArr[i2] = 0;
                }
            }
        }
        wm4.c("SleepAlgDataProcess", "getAppMinuteTime exchange to sleep data size state: size: " + i + ", data: " + Arrays.toString(bArr));
    }

    public final void l(Map.Entry<Integer, List<DBSleep>> entry, boolean z, String str) {
        int i;
        int i2;
        boolean z2;
        if (!z) {
            Iterator<DBSleep> it = entry.getValue().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = z;
                    break;
                }
                DBSleep next = it.next();
                if (next.getModifiedTimestamp() == 0 && next.getSyncStatus() == 0) {
                    z12.d(jf8.b().getApplicationContext());
                    z2 = true;
                    break;
                }
            }
            if (!z2) {
                wm4.c("SleepAlgDataProcess", "checkDayData all data from cloud, don't need stat again!");
                return;
            }
        }
        h55.k(h55.p(System.currentTimeMillis()));
        int iIntValue = entry.getKey().intValue();
        wm4.c("SleepAlgDataProcess", "data's date: " + iIntValue);
        long jA = h55.a(iIntValue);
        long jQ = h55.q(jA);
        long jP = h55.p(jA);
        List<DBSleep> value = entry.getValue();
        OsaResult osaResultO = o(jQ, jP, iIntValue, value.size());
        int i3 = q42.spData.getInt(q42.spData.e0() + iIntValue, 0);
        if (l80.b(value) || i3 == value.size() + osaResultO.osaLevel) {
            wm4.c("SleepAlgDataProcess", "process does not have sleep data or data not change, date:" + iIntValue);
            return;
        }
        int size = value.size() + osaResultO.osaLevel;
        short[] sArrC = c(value);
        byte[] bArrM = m(value.get(0).getStartTimestamp(), value.get(value.size() - 1).getStartTimestamp(), sArrC.length);
        SnoreUserBean snoreUserBeanE = e(iIntValue);
        wm4.a("SleepAlgDataProcess", "h:" + snoreUserBeanE.height + ", w:" + snoreUserBeanE.weight + ", s:" + snoreUserBeanE.sex + ", a:" + snoreUserBeanE.age);
        StringBuilder sb = new StringBuilder();
        sb.append("osaResult:");
        sb.append(osaResultO);
        wm4.a("SleepAlgDataProcess", sb.toString());
        int iY = cgl.y(f(value.get(0).getStartTimestamp(), "HHmmss"));
        SleepAnalysisAlgorithm.initLog(new a());
        if (bArrM.length > 0) {
            i2 = size;
            i = iIntValue;
            SleepCheckAndSleepScoreResult sleepCheckAndSleepScoreResultSleepCheckAndSleepScore = SleepAnalysisAlgorithm.sleepCheckAndSleepScore(cgl.w(q42.common.b(this.b.C0().k(this.c, jA, jA)).getSleepRecoveryRate()), value.get(0).getStartTimestamp(), iY, sArrC, bArrM, sArrC.length, snoreUserBeanE, osaResultO);
            if (sleepCheckAndSleepScoreResultSleepCheckAndSleepScore == null) {
                wm4.d("SleepAlgDataProcess", "updateNewCheckData alg result is null");
                final DBSleepDataStat dBSleepDataStatC = new afj().c(value);
                q42.common.d("SleepAlgDataProcess").execute(new Runnable() { // from class: com.oplus.aiunit.vision.pri
                    @Override // java.lang.Runnable
                    public final void run() {
                        uck.b(1011).a(Collections.singletonList(dBSleepDataStatC), false);
                    }
                });
                return;
            }
            q42.deviceDataSync.c(this.c, value, sArrC, sleepCheckAndSleepScoreResultSleepCheckAndSleepScore, str);
            q42.deviceDataSync.g(sleepCheckAndSleepScoreResultSleepCheckAndSleepScore.sleepScoreCheck, i);
        } else {
            i = iIntValue;
            i2 = size;
        }
        q42.spData.r(q42.spData.e0() + i, i2);
    }

    public final byte[] m(long j, long j2, int i) {
        List<DisturbSleep> listF = q42.deviceDataSync.f(j - 10800000, j2 + 10800000);
        ArrayMap<Long, Integer> arrayMap = new ArrayMap<>();
        if (l80.b(listF)) {
            wm4.c("SleepAlgDataProcess", "getAppMinuteTime, disturb sleep data is empty, fill OFF state");
            byte[] bArr = new byte[i];
            Arrays.fill(bArr, (byte) 0);
            return bArr;
        }
        wm4.c("SleepAlgDataProcess", "getAppMinuteTime, disturb data size: " + listF.size());
        byte[] bArr2 = new byte[i];
        Arrays.fill(bArr2, (byte) 2);
        for (DisturbSleep disturbSleep : listF) {
            wm4.a("SleepAlgDataProcess", "disturb data: " + disturbSleep);
            long jY = h55.y(disturbSleep.getStartTimestamp() / 1000);
            long jY2 = h55.y((disturbSleep.getStartTimestamp() / 1000) + ((long) disturbSleep.getUseTime()));
            int i2 = (int) ((jY2 - jY) / 60000);
            if (i2 > 0) {
                p(arrayMap, (int) (60 - ((disturbSleep.getStartTimestamp() % 60000) / 1000)), jY, j, j2);
                for (int i3 = 1; i3 < i2; i3++) {
                    p(arrayMap, 60, jY + (i3 * 60000), j, j2);
                }
                p(arrayMap, (int) (((disturbSleep.getStartTimestamp() + (disturbSleep.getUseTime() * 1000)) % 60000) / 1000), jY2, j, j2);
            } else {
                p(arrayMap, disturbSleep.getUseTime(), jY, j, j2);
            }
        }
        wm4.c("SleepAlgDataProcess", "getAppMinuteTime data size: " + arrayMap.size() + ", data: " + arrayMap);
        k(i, bArr2, j, arrayMap);
        return bArr2;
    }

    public final HashMap<Integer, List<DBSleep>> n(List<DBSleep> list) {
        HashMap<Integer, List<DBSleep>> map = new HashMap<>();
        if (!l80.b(list)) {
            for (DBSleep dBSleep : list) {
                int iY = cgl.y(f(h55.p(dBSleep.getStartTimestamp()), "yyyyMMdd"));
                List<DBSleep> list2 = map.get(Integer.valueOf(iY));
                if (list2 == null) {
                    map.put(Integer.valueOf(iY), new ArrayList(Collections.singletonList(dBSleep)));
                } else {
                    list2.add(dBSleep);
                }
            }
        }
        return map;
    }

    @NotNull
    public final OsaResult o(long j, long j2, int i, int i2) {
        DBOsaResult dBOsaResultD = this.b.i0().d(this.c, i);
        OsaResult osaResult = new OsaResult();
        osaResult.osaLevel = -1;
        osaResult.continueSpo2 = -1;
        osaResult.snore = -1;
        osaResult.stepSpo2 = -1;
        if (dBOsaResultD != null) {
            osaResult.osaLevel = dBOsaResultD.getOsaLevel();
            DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStatO = this.b.n().o(ns1.d(this.c, j, j2, i));
            if (dBBloodOxygenSaturationDataStatO != null) {
                osaResult.continueSpo2 = dBBloodOxygenSaturationDataStatO.getAverageBloodOxygenSaturation();
            }
            DBSnoreResult dBSnoreResultF = this.b.M0().f(this.c, i);
            if (dBSnoreResultF != null) {
                osaResult.snore = (dBSnoreResultF.getSnoreDbBuffLen() * 100) / i2;
            }
        }
        return osaResult;
    }

    public final void p(@NotNull ArrayMap<Long, Integer> arrayMap, int i, long j, long j2, long j3) {
        if (j < j2 || j >= j3) {
            return;
        }
        Integer num = arrayMap.get(Long.valueOf(j));
        if (num != null) {
            i += num.intValue();
        }
        arrayMap.put(Long.valueOf(j), Integer.valueOf(i));
    }

    public final /* synthetic */ void q(long j, long j2, boolean z, String str) {
        long jQ = h55.q(j);
        long jP = h55.p(j2);
        List<DBSleep> listP = this.b.x0().p(this.c, jQ, jP, 1, 0);
        if (l80.b(listP)) {
            wm4.c("SleepAlgDataProcess", "process does not have sleep data, time in " + jQ + " and " + jP);
            return;
        }
        HashMap<Integer, List<DBSleep>> mapN = n(listP);
        wm4.c("SleepAlgDataProcess", "process start day:" + h55.k(h55.p(j)) + ", end day:" + h55.k(h55.p(j2)));
        if (mapN.size() > 15) {
            wm4.c("SleepAlgDataProcess", "process time interval over check max days!");
            j(mapN);
        } else {
            Iterator<Map.Entry<Integer, List<DBSleep>>> it = mapN.entrySet().iterator();
            while (it.hasNext()) {
                l(it.next(), z, str);
            }
        }
    }
}
