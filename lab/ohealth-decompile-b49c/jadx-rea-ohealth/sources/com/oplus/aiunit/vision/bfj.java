package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public class bfj extends tck {
    public final gej c = this.b.F0();

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) throws Throwable {
        Iterator<SportHealthData> it = list.iterator();
        while (it.hasNext()) {
            h((DBSleepDataStat) it.next(), z, false);
        }
    }

    public final boolean b(DBSleepDataStat dBSleepDataStat, DBSleepDataStat dBSleepDataStat2) {
        Integer checkedSleepScore = dBSleepDataStat.getCheckedSleepScore();
        Integer checkedSleepScore2 = dBSleepDataStat2.getCheckedSleepScore();
        if (checkedSleepScore == null) {
            checkedSleepScore = -1;
        }
        if (checkedSleepScore2 == null) {
            checkedSleepScore2 = -1;
        }
        return checkedSleepScore.intValue() >= 0 && checkedSleepScore2.intValue() < 0;
    }

    public final boolean c(DBSleepDataStat dBSleepDataStat, DBSleepDataStat dBSleepDataStat2) {
        Integer checkedSleepScore = dBSleepDataStat.getCheckedSleepScore();
        Integer checkedSleepScore2 = dBSleepDataStat2.getCheckedSleepScore();
        if (checkedSleepScore == null) {
            checkedSleepScore = -1;
        }
        if (checkedSleepScore2 == null) {
            checkedSleepScore2 = -1;
        }
        return checkedSleepScore.intValue() < 0 && checkedSleepScore2.intValue() >= 0;
    }

    public final long d(long j, long j2, DBSleepDataStat dBSleepDataStat, DBSleepDataStat dBSleepDataStat2, boolean z) {
        if (!z) {
            long modifiedTimestamp = dBSleepDataStat.getModifiedTimestamp();
            long modifiedTimestamp2 = dBSleepDataStat2.getModifiedTimestamp();
            if (modifiedTimestamp != 0 ? !(modifiedTimestamp <= modifiedTimestamp2 ? !b(dBSleepDataStat, dBSleepDataStat2) : j2 < 0) : !(c(dBSleepDataStat, dBSleepDataStat2) || j2 < 0)) {
                return j2;
            }
        }
        return j;
    }

    public final Integer e(Integer num, Integer num2, long j, long j2) {
        return num == null ? num2 : (num2 != null && (j != 0 ? j <= j2 ? num.intValue() <= 0 : num2.intValue() > 0 : num2.intValue() > 0)) ? num2 : num;
    }

    public final boolean f(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = h55.i(h55.p(jCurrentTimeMillis));
        int i3 = h55.i(jCurrentTimeMillis);
        boolean z = i == i2 || i == i3;
        if (!z) {
            wm4.a("SleepStatProcess", "shouldRefreshHomeSleepCard skip, date=" + i + ", currentSleepDay=" + i2 + ", displayedSleepDay=" + i3);
        }
        return z;
    }

    public void g(List<SportHealthData> list, boolean z, boolean z2) throws Throwable {
        Iterator<SportHealthData> it = list.iterator();
        while (it.hasNext()) {
            h((DBSleepDataStat) it.next(), z, z2);
        }
    }

    public final synchronized void h(DBSleepDataStat dBSleepDataStat, boolean z, boolean z2) throws Throwable {
        boolean z3;
        bfj bfjVar = this;
        synchronized (this) {
            try {
                int date = dBSleepDataStat.getDate();
                DBSleepDataStat dBSleepDataStatM = bfjVar.c.m(dBSleepDataStat.getSsoid(), date);
                wm4.c("SleepStatProcess", String.format("insertOrUpdate() db stat data:(fallAsleep:%s, total:%s, deep:%s, light:%s, rem:%s, wakeUp:%s, sleepOut:%s, date:%s, mT:%S", Long.valueOf(dBSleepDataStat.getFallAsleep()), Long.valueOf(dBSleepDataStat.getTotalSleepTime()), Long.valueOf(dBSleepDataStat.getTotalDeepSleepTime()), Long.valueOf(dBSleepDataStat.getTotalLightlySleepTime()), Long.valueOf(dBSleepDataStat.getTotalRemTime()), Long.valueOf(dBSleepDataStat.getTotalWakeUpTime()), Long.valueOf(dBSleepDataStat.getSleepOut()), Integer.valueOf(date), Long.valueOf(dBSleepDataStat.getModifiedTimestamp())));
                if (dBSleepDataStatM != null) {
                    wm4.c("SleepStatProcess", String.format("insertOrUpdate() old stat data:(fallAsleep:%s, total:%s, deep:%s, light:%s, rem:%s, wakeUp:%s, sleepOut:%s, date:%s, mT:%s", Long.valueOf(dBSleepDataStatM.getFallAsleep()), Long.valueOf(dBSleepDataStatM.getTotalSleepTime()), Long.valueOf(dBSleepDataStatM.getTotalDeepSleepTime()), Long.valueOf(dBSleepDataStatM.getTotalLightlySleepTime()), Long.valueOf(dBSleepDataStatM.getTotalRemTime()), Long.valueOf(dBSleepDataStatM.getTotalWakeUpTime()), Long.valueOf(dBSleepDataStatM.getSleepOut()), Integer.valueOf(date), Long.valueOf(dBSleepDataStatM.getModifiedTimestamp())));
                    long totalSleepTime = dBSleepDataStatM.getTotalSleepTime();
                    long fallAsleep = dBSleepDataStatM.getFallAsleep();
                    long totalDeepSleepTime = dBSleepDataStatM.getTotalDeepSleepTime();
                    long totalRemTime = dBSleepDataStatM.getTotalRemTime();
                    long totalLightlySleepTime = dBSleepDataStatM.getTotalLightlySleepTime();
                    long totalWakeUpTime = dBSleepDataStatM.getTotalWakeUpTime();
                    long sleepOut = dBSleepDataStatM.getSleepOut();
                    Integer sleepScore = dBSleepDataStatM.getSleepScore();
                    Integer checkedSleepScore = dBSleepDataStatM.getCheckedSleepScore();
                    String metadata = dBSleepDataStatM.getMetadata();
                    try {
                        dBSleepDataStatM.setTotalSleepTime(bfjVar.d(dBSleepDataStatM.getTotalSleepTime(), dBSleepDataStat.getTotalSleepTime(), dBSleepDataStat, dBSleepDataStatM, z2));
                        dBSleepDataStatM.setFallAsleep(d(dBSleepDataStatM.getFallAsleep(), dBSleepDataStat.getFallAsleep(), dBSleepDataStat, dBSleepDataStatM, z2));
                        dBSleepDataStatM.setTotalDeepSleepTime(d(dBSleepDataStatM.getTotalDeepSleepTime(), dBSleepDataStat.getTotalDeepSleepTime(), dBSleepDataStat, dBSleepDataStatM, z2));
                        dBSleepDataStatM.setTotalRemTime(d(dBSleepDataStatM.getTotalRemTime(), dBSleepDataStat.getTotalRemTime(), dBSleepDataStat, dBSleepDataStatM, z2));
                        dBSleepDataStatM.setTotalLightlySleepTime(d(dBSleepDataStatM.getTotalLightlySleepTime(), dBSleepDataStat.getTotalLightlySleepTime(), dBSleepDataStat, dBSleepDataStatM, z2));
                        dBSleepDataStatM.setTotalWakeUpTime(d(dBSleepDataStatM.getTotalWakeUpTime(), dBSleepDataStat.getTotalWakeUpTime(), dBSleepDataStat, dBSleepDataStatM, z2));
                        dBSleepDataStatM.setSleepOut(d(dBSleepDataStatM.getSleepOut(), dBSleepDataStat.getSleepOut(), dBSleepDataStat, dBSleepDataStatM, z2));
                        dBSleepDataStatM.setSleepScore(e(dBSleepDataStatM.getSleepScore(), dBSleepDataStat.getSleepScore(), dBSleepDataStat.getModifiedTimestamp(), dBSleepDataStatM.getModifiedTimestamp()));
                        bfjVar = this;
                        dBSleepDataStatM.setCheckedSleepScore(bfjVar.e(dBSleepDataStatM.getCheckedSleepScore(), dBSleepDataStat.getCheckedSleepScore(), dBSleepDataStat.getModifiedTimestamp(), dBSleepDataStatM.getModifiedTimestamp()));
                        dBSleepDataStatM.setMetadata(cgl.O(dBSleepDataStatM.getMetadata(), dBSleepDataStat.getMetadata()));
                        if (dBSleepDataStat.getModifiedTimestamp() > dBSleepDataStatM.getModifiedTimestamp()) {
                            dBSleepDataStatM.setModifiedTimestamp(dBSleepDataStat.getModifiedTimestamp());
                        }
                        boolean z4 = (totalSleepTime == dBSleepDataStatM.getTotalSleepTime() && fallAsleep == dBSleepDataStatM.getFallAsleep() && totalDeepSleepTime == dBSleepDataStatM.getTotalDeepSleepTime() && totalRemTime == dBSleepDataStatM.getTotalRemTime() && totalLightlySleepTime == dBSleepDataStatM.getTotalLightlySleepTime() && totalWakeUpTime == dBSleepDataStatM.getTotalWakeUpTime() && sleepOut == dBSleepDataStatM.getSleepOut() && Objects.equals(sleepScore, dBSleepDataStatM.getSleepScore()) && Objects.equals(checkedSleepScore, dBSleepDataStatM.getCheckedSleepScore()) && Objects.equals(metadata, dBSleepDataStatM.getMetadata())) ? false : true;
                        wm4.a("SleepStatProcess", " insertOrUpdate() old data need update, dataChanged = " + z4 + ", date = " + date);
                        if (z4) {
                            dBSleepDataStatM.setSyncStatus(0);
                            dBSleepDataStatM.setUpdated(1);
                            wm4.c("SleepStatProcess", "insertOrUpdate() data changed, need sync cloud!, date = " + date);
                        }
                        if (!cgl.t(dBSleepDataStat.getClientDataId()) && dBSleepDataStat.getModifiedTimestamp() > 0) {
                            dBSleepDataStatM.setClientDataId(dBSleepDataStat.getClientDataId());
                        }
                        bfjVar.c.n(dBSleepDataStatM);
                        z3 = z4;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } else {
                    if (cgl.t(dBSleepDataStat.getClientDataId())) {
                        dBSleepDataStat.setClientDataId(cgl.o());
                    }
                    if (dBSleepDataStat.getSleepScore() != null && dBSleepDataStat.getSleepScore().intValue() <= 0) {
                        dBSleepDataStat.setSleepScore(null);
                    }
                    if (dBSleepDataStat.getCheckedSleepScore() != null && dBSleepDataStat.getCheckedSleepScore().intValue() <= 0) {
                        dBSleepDataStat.setCheckedSleepScore(null);
                    }
                    wm4.c("SleepStatProcess", " insertOrUpdate() insert result = " + bfjVar.c.o(dBSleepDataStat).longValue() + ", date = " + date);
                    z3 = true;
                }
                if (z3 && bfjVar.f(date)) {
                    wm4.c("SleepStatProcess", "insertOrUpdate() today sleep stat changed! date = " + date);
                    z12.e(bfjVar.a, 3);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }
}
