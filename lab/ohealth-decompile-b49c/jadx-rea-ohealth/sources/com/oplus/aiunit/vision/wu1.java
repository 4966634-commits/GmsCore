package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressureStat;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class wu1 extends tck {
    public final ju1 c = this.b.q();

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        Iterator<SportHealthData> it = list.iterator();
        while (it.hasNext()) {
            e((DBBloodPressureStat) it.next(), z);
        }
    }

    public final int b(int i, int i2, boolean z) {
        return (!z && cgl.b(Integer.valueOf(i2))) ? i : i2;
    }

    public final int c(int i, int i2, boolean z) {
        return (!z && cgl.c(Integer.valueOf(i2))) ? i : i2;
    }

    public final int d(int i, int i2, boolean z) {
        return (!z && i <= 0) ? i2 : i;
    }

    public final synchronized void e(DBBloodPressureStat dBBloodPressureStat, boolean z) {
        try {
            String ssoid = dBBloodPressureStat.getSsoid();
            int date = dBBloodPressureStat.getDate();
            int bpType = dBBloodPressureStat.getBpType();
            DBBloodPressureStat dBBloodPressureStatJ = this.c.j(ssoid, date, bpType);
            wm4.c("BloodPressureStatProcess", String.format("insertOrUpdate() db stat data:(maxSystolic:%s, minSystolic:%s, maxDiastolic:%s, minDiastolic:%s, highNormalTimes:%s, mildTimes:%s, modeTimes:%s, severeTimes:%s, normalTimes:%s, date:%s, bpType:%s)", Integer.valueOf(dBBloodPressureStat.getMaxSystolic()), Integer.valueOf(dBBloodPressureStat.getMinSystolic()), Integer.valueOf(dBBloodPressureStat.getMaxDiastolic()), Integer.valueOf(dBBloodPressureStat.getMinDiastolic()), Integer.valueOf(dBBloodPressureStat.getHighNormalTimes()), Integer.valueOf(dBBloodPressureStat.getMildHypertensionTimes()), Integer.valueOf(dBBloodPressureStat.getModerateHypertensionTimes()), Integer.valueOf(dBBloodPressureStat.getSevereHypertensionTimes()), Integer.valueOf(dBBloodPressureStat.getNormalTimes()), Integer.valueOf(date), Integer.valueOf(bpType)));
            if (dBBloodPressureStatJ != null) {
                wm4.c("BloodPressureStatProcess", String.format("insertOrUpdate() db stat data:(oldMaxSystolic:%s, oldMinSystolic:%s, oldMaxDiastolic:%s, oldMinDiastolic:%s, oldHighNormalTimes:%s, oldMildTimes:%s, oldModeTimes:%s, oldSevereTimes:%s, oldNormalTimes:%s, date:%s, bpType:%s)", Integer.valueOf(dBBloodPressureStatJ.getMaxSystolic()), Integer.valueOf(dBBloodPressureStatJ.getMinSystolic()), Integer.valueOf(dBBloodPressureStatJ.getMaxDiastolic()), Integer.valueOf(dBBloodPressureStatJ.getMinDiastolic()), Integer.valueOf(dBBloodPressureStatJ.getHighNormalTimes()), Integer.valueOf(dBBloodPressureStatJ.getMildHypertensionTimes()), Integer.valueOf(dBBloodPressureStatJ.getModerateHypertensionTimes()), Integer.valueOf(dBBloodPressureStatJ.getSevereHypertensionTimes()), Integer.valueOf(dBBloodPressureStatJ.getNormalTimes()), Integer.valueOf(date), Integer.valueOf(bpType)));
                dBBloodPressureStatJ.setMaxSystolic(c(dBBloodPressureStatJ.getMaxSystolic(), dBBloodPressureStat.getMaxSystolic(), z));
                dBBloodPressureStatJ.setMinSystolic(c(dBBloodPressureStatJ.getMinSystolic(), dBBloodPressureStat.getMinSystolic(), z));
                dBBloodPressureStatJ.setAvgSystolic(c(dBBloodPressureStatJ.getAvgSystolic(), dBBloodPressureStat.getAvgSystolic(), z));
                dBBloodPressureStatJ.setMaxDiastolic(b(dBBloodPressureStatJ.getMaxDiastolic(), dBBloodPressureStat.getMaxDiastolic(), z));
                dBBloodPressureStatJ.setMinDiastolic(b(dBBloodPressureStatJ.getMinDiastolic(), dBBloodPressureStat.getMinDiastolic(), z));
                dBBloodPressureStatJ.setAvgDiastolic(b(dBBloodPressureStatJ.getAvgDiastolic(), dBBloodPressureStat.getAvgDiastolic(), z));
                dBBloodPressureStatJ.setNormalTimes(d(dBBloodPressureStat.getNormalTimes(), dBBloodPressureStatJ.getNormalTimes(), z));
                dBBloodPressureStatJ.setHighNormalTimes(d(dBBloodPressureStat.getHighNormalTimes(), dBBloodPressureStatJ.getHighNormalTimes(), z));
                dBBloodPressureStatJ.setMildHypertensionTimes(d(dBBloodPressureStat.getMildHypertensionTimes(), dBBloodPressureStatJ.getMildHypertensionTimes(), z));
                dBBloodPressureStatJ.setModerateHypertensionTimes(d(dBBloodPressureStat.getModerateHypertensionTimes(), dBBloodPressureStatJ.getModerateHypertensionTimes(), z));
                dBBloodPressureStatJ.setSevereHypertensionTimes(d(dBBloodPressureStat.getSevereHypertensionTimes(), dBBloodPressureStatJ.getSevereHypertensionTimes(), z));
                dBBloodPressureStatJ.setHighTimes(d(dBBloodPressureStat.getHighTimes(), dBBloodPressureStatJ.getHighTimes(), z));
                dBBloodPressureStatJ.setLowTimes(d(dBBloodPressureStat.getLowTimes(), dBBloodPressureStatJ.getLowTimes(), z));
                if (dBBloodPressureStat.getModifiedTimestamp() > dBBloodPressureStatJ.getModifiedTimestamp()) {
                    dBBloodPressureStatJ.setModifiedTimestamp(dBBloodPressureStat.getModifiedTimestamp());
                }
                if (z) {
                    dBBloodPressureStatJ.setSyncStatus(0);
                    dBBloodPressureStatJ.setUpdated(1);
                    wm4.c("BloodPressureStatProcess", "insertOrUpdate() old data need deleteDataUpdate sync cloud!, date = " + date);
                } else if (dBBloodPressureStat.getSyncStatus() == 0) {
                    dBBloodPressureStatJ.setSyncStatus(0);
                    dBBloodPressureStatJ.setUpdated(1);
                    wm4.c("BloodPressureStatProcess", "insertOrUpdate() old data need update sync cloud!, date = " + date);
                }
                this.c.l(dBBloodPressureStatJ);
            } else {
                wm4.c("BloodPressureStatProcess", " insertOrUpdate() insert result = " + this.c.n(dBBloodPressureStat).longValue() + ", date = " + date);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
