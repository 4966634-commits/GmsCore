package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBHearingHealthStat;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class m19 extends tck {
    public final b19 c = this.b.X();

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        Iterator<SportHealthData> it = list.iterator();
        while (it.hasNext()) {
            f((DBHearingHealthStat) it.next(), z);
        }
    }

    public final double b(double d, double d2) {
        return Math.max(d2, d);
    }

    public final long c(long j, long j2) {
        return Math.max(j2, j);
    }

    public final double d(double d, double d2) {
        return Math.min(d2, d);
    }

    public boolean e(DBHearingHealthStat dBHearingHealthStat, boolean z) {
        return f(dBHearingHealthStat, z);
    }

    public final synchronized boolean f(DBHearingHealthStat dBHearingHealthStat, boolean z) {
        long jH;
        try {
            String ssoid = dBHearingHealthStat.getSsoid();
            int date = dBHearingHealthStat.getDate();
            DBHearingHealthStat dBHearingHealthStatM = this.c.m(ssoid, date);
            wm4.c("HearingHealthStatProcess", String.format("insertOrUpdate() db stat data:(maxValue:%s, minValue:%s, avgValue:%s, totalDuration:%s, exposure:%s, date:%s)", Double.valueOf(dBHearingHealthStat.getMaxValue()), Double.valueOf(dBHearingHealthStat.getMinValue()), Double.valueOf(dBHearingHealthStat.getAverageValue()), Long.valueOf(dBHearingHealthStat.getTotalDuration()), Double.valueOf(dBHearingHealthStat.getExposure()), Integer.valueOf(date)));
            if (dBHearingHealthStatM != null) {
                wm4.c("HearingHealthStatProcess", String.format("insertOrUpdate() old stat data:(maxValue:%s, minValue:%s, avgValue:%s, totalDuration:%s, exposure:%s, date:%s)", Double.valueOf(dBHearingHealthStatM.getMaxValue()), Double.valueOf(dBHearingHealthStatM.getMinValue()), Double.valueOf(dBHearingHealthStatM.getAverageValue()), Long.valueOf(dBHearingHealthStatM.getTotalDuration()), Double.valueOf(dBHearingHealthStatM.getExposure()), Integer.valueOf(date)));
                dBHearingHealthStatM.setMaxValue(b(dBHearingHealthStatM.getMaxValue(), dBHearingHealthStat.getMaxValue()));
                dBHearingHealthStatM.setMinValue(d(dBHearingHealthStatM.getMinValue(), dBHearingHealthStat.getMinValue()));
                dBHearingHealthStatM.setAverageValue(b(dBHearingHealthStatM.getAverageValue(), dBHearingHealthStat.getAverageValue()));
                dBHearingHealthStatM.setTotalDuration(c(dBHearingHealthStatM.getTotalDuration(), dBHearingHealthStat.getTotalDuration()));
                dBHearingHealthStatM.setExposure(b(dBHearingHealthStatM.getExposure(), dBHearingHealthStat.getExposure()));
                dBHearingHealthStatM.setExtension(cgl.O(dBHearingHealthStatM.getExtension(), dBHearingHealthStat.getExtension()));
                if (dBHearingHealthStat.getModifiedTimestamp() > dBHearingHealthStatM.getModifiedTimestamp()) {
                    dBHearingHealthStatM.setModifiedTimestamp(dBHearingHealthStat.getModifiedTimestamp());
                }
                if (z) {
                    dBHearingHealthStatM.setSyncStatus(0);
                    dBHearingHealthStatM.setUpdated(1);
                    wm4.c("HearingHealthStatProcess", "insertOrUpdate() old data need deleteDataUpdate sync cloud!, date = " + date);
                } else if (dBHearingHealthStat.getSyncStatus() == 0) {
                    dBHearingHealthStatM.setSyncStatus(0);
                    dBHearingHealthStatM.setUpdated(1);
                    wm4.c("HearingHealthStatProcess", "insertOrUpdate() old data need update sync cloud!, date = " + date);
                }
                jH = this.c.h(dBHearingHealthStatM);
            } else {
                long jLongValue = this.c.a(dBHearingHealthStat).longValue();
                wm4.c("HearingHealthStatProcess", " insertOrUpdate() insert result = " + jLongValue + ", date = " + date);
                jH = jLongValue;
            }
        } catch (Throwable th) {
            throw th;
        }
        return jH > 0;
    }
}
