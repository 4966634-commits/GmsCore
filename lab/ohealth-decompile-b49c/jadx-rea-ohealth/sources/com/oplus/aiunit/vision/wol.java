package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.stress.DBStressDataStat;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class wol extends tck {
    public final fol c = this.b.V0();

    private int b(int i, int i2) {
        return cgl.M(Integer.valueOf(i2)) ? i : i2;
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        Iterator<SportHealthData> it = list.iterator();
        while (it.hasNext()) {
            d((DBStressDataStat) it.next(), z);
        }
    }

    public final int c(int i, int i2) {
        return Math.max(i2, i);
    }

    public final synchronized void d(DBStressDataStat dBStressDataStat, boolean z) {
        try {
            String ssoid = dBStressDataStat.getSsoid();
            int date = dBStressDataStat.getDate();
            DBStressDataStat dBStressDataStatM = this.c.m(ssoid, date);
            wm4.c("StressStatProcess", String.format("insertOrUpdate() db stat data:(maxStress:%s, minStress:%s, avgStress:%s, maxStressTimestamp:%s, relaxTotalTime:%s, normalTotalTime:%s, middleTotalTime:%s, highTotalTime:%s, date:%s)", Integer.valueOf(dBStressDataStat.getMaxStress()), Integer.valueOf(dBStressDataStat.getMinStress()), Integer.valueOf(dBStressDataStat.getAverageStress()), Long.valueOf(dBStressDataStat.getMaxStressTimestamp()), Integer.valueOf(dBStressDataStat.getRelaxStressTotalTime()), Integer.valueOf(dBStressDataStat.getNormalStressTotalTime()), Integer.valueOf(dBStressDataStat.getMiddleStressTotalTime()), Integer.valueOf(dBStressDataStat.getHighStressTotalTime()), Integer.valueOf(date)));
            if (dBStressDataStatM != null) {
                wm4.c("StressStatProcess", String.format("insertOrUpdate() old stat data:(maxStress:%s, minStress:%s, avgStress:%s, maxStressTimestamp:%s, relaxTotalTime:%s, normalTotalTime:%s, middleTotalTime:%s, highTotalTime:%s, date:%s)", Integer.valueOf(dBStressDataStatM.getMaxStress()), Integer.valueOf(dBStressDataStatM.getMinStress()), Integer.valueOf(dBStressDataStatM.getAverageStress()), Long.valueOf(dBStressDataStatM.getMaxStressTimestamp()), Integer.valueOf(dBStressDataStatM.getRelaxStressTotalTime()), Integer.valueOf(dBStressDataStatM.getNormalStressTotalTime()), Integer.valueOf(dBStressDataStatM.getMiddleStressTotalTime()), Integer.valueOf(dBStressDataStatM.getHighStressTotalTime()), Integer.valueOf(date)));
                dBStressDataStatM.setMaxStress(b(dBStressDataStatM.getMaxStress(), dBStressDataStat.getMaxStress()));
                dBStressDataStatM.setMinStress(b(dBStressDataStatM.getMinStress(), dBStressDataStat.getMinStress()));
                dBStressDataStatM.setAverageStress(b(dBStressDataStatM.getAverageStress(), dBStressDataStat.getAverageStress()));
                dBStressDataStatM.setMaxStressTimestamp(dBStressDataStat.getMaxStressTimestamp());
                dBStressDataStatM.setRelaxStressTotalTime(c(dBStressDataStatM.getRelaxStressTotalTime(), dBStressDataStat.getRelaxStressTotalTime()));
                dBStressDataStatM.setNormalStressTotalTime(c(dBStressDataStatM.getNormalStressTotalTime(), dBStressDataStat.getNormalStressTotalTime()));
                dBStressDataStatM.setMiddleStressTotalTime(c(dBStressDataStatM.getMiddleStressTotalTime(), dBStressDataStat.getMiddleStressTotalTime()));
                dBStressDataStatM.setHighStressTotalTime(c(dBStressDataStatM.getHighStressTotalTime(), dBStressDataStat.getHighStressTotalTime()));
                dBStressDataStatM.setMetadata(cgl.O(dBStressDataStatM.getMetadata(), dBStressDataStat.getMetadata()));
                if (dBStressDataStat.getModifiedTimestamp() > dBStressDataStatM.getModifiedTimestamp()) {
                    dBStressDataStatM.setModifiedTimestamp(dBStressDataStat.getModifiedTimestamp());
                }
                if (z) {
                    dBStressDataStatM.setSyncStatus(0);
                    dBStressDataStatM.setUpdated(1);
                    wm4.c("StressStatProcess", "insertOrUpdate() old data need deleteDataUpdate sync cloud!, date = " + date);
                } else if (dBStressDataStat.getSyncStatus() == 0) {
                    dBStressDataStatM.setSyncStatus(0);
                    dBStressDataStatM.setUpdated(1);
                    wm4.c("StressStatProcess", "insertOrUpdate() old data need update sync cloud!, date = " + date);
                }
                if (!cgl.t(dBStressDataStat.getClientDataId()) && dBStressDataStat.getModifiedTimestamp() > 0) {
                    dBStressDataStatM.setClientDataId(dBStressDataStat.getClientDataId());
                }
                this.c.o(dBStressDataStatM);
            } else {
                if (cgl.t(dBStressDataStat.getClientDataId())) {
                    dBStressDataStat.setClientDataId(cgl.o());
                }
                wm4.c("StressStatProcess", " insertOrUpdate() insert result = " + this.c.j(dBStressDataStat).longValue() + ", date = " + date);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
