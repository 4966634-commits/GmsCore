package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class wid extends tck {
    public final gid c = this.b.b1();

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        Iterator<SportHealthData> it = list.iterator();
        while (it.hasNext()) {
            b((DBOneTimeSportStat) it.next(), z);
        }
    }

    public final synchronized void b(DBOneTimeSportStat dBOneTimeSportStat, boolean z) {
        boolean z2;
        try {
            String ssoid = dBOneTimeSportStat.getSsoid();
            int sportMode = dBOneTimeSportStat.getSportMode();
            int date = dBOneTimeSportStat.getDate();
            DBOneTimeSportStat dBOneTimeSportStatJ = this.c.j(ssoid, sportMode, date);
            wm4.a("OneTimeSportStatProcess", " insertOrUpdate() dbstat data = " + dBOneTimeSportStat + ", date = " + date);
            wm4.a("OneTimeSportStatProcess", " insertOrUpdate() old data = " + dBOneTimeSportStatJ + ", date = " + date);
            if (dBOneTimeSportStatJ != null) {
                if (dBOneTimeSportStat.getTotalSteps() > dBOneTimeSportStatJ.getTotalSteps() || (z && dBOneTimeSportStat.getTotalSteps() != dBOneTimeSportStatJ.getTotalSteps())) {
                    dBOneTimeSportStatJ.setTotalSteps(dBOneTimeSportStat.getTotalSteps());
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (dBOneTimeSportStat.getTotalDistance() > dBOneTimeSportStatJ.getTotalDistance() || (z && dBOneTimeSportStat.getTotalDistance() != dBOneTimeSportStatJ.getTotalDistance())) {
                    dBOneTimeSportStatJ.setTotalDistance(dBOneTimeSportStat.getTotalDistance());
                    z2 = true;
                }
                if (dBOneTimeSportStat.getTotalCalories() > dBOneTimeSportStatJ.getTotalCalories() || (z && dBOneTimeSportStat.getTotalCalories() != dBOneTimeSportStatJ.getTotalCalories())) {
                    dBOneTimeSportStatJ.setTotalCalories(dBOneTimeSportStat.getTotalCalories());
                    z2 = true;
                }
                if (dBOneTimeSportStat.getTotalAltitudeOffset() > dBOneTimeSportStatJ.getTotalAltitudeOffset() || (z && dBOneTimeSportStat.getTotalAltitudeOffset() != dBOneTimeSportStatJ.getTotalAltitudeOffset())) {
                    dBOneTimeSportStatJ.setTotalAltitudeOffset(dBOneTimeSportStat.getTotalAltitudeOffset());
                    z2 = true;
                }
                if (dBOneTimeSportStat.getTotalDuration() > dBOneTimeSportStatJ.getTotalDuration() || (z && dBOneTimeSportStat.getTotalDuration() != dBOneTimeSportStatJ.getTotalDuration())) {
                    dBOneTimeSportStatJ.setTotalDuration(dBOneTimeSportStat.getTotalDuration());
                    z2 = true;
                }
                if (dBOneTimeSportStat.getTotalCounts() > dBOneTimeSportStatJ.getTotalCounts() || (z && dBOneTimeSportStat.getTotalCounts() != dBOneTimeSportStatJ.getTotalCounts())) {
                    dBOneTimeSportStatJ.setTotalCounts(dBOneTimeSportStat.getTotalCounts());
                    z2 = true;
                }
                if (dBOneTimeSportStat.getTotalAbnormalCounts() > dBOneTimeSportStatJ.getTotalAbnormalCounts() || (z && dBOneTimeSportStat.getTotalAbnormalCounts() != dBOneTimeSportStatJ.getTotalAbnormalCounts())) {
                    dBOneTimeSportStatJ.setTotalAbnormalCounts(dBOneTimeSportStat.getTotalAbnormalCounts());
                    z2 = true;
                }
                if (dBOneTimeSportStat.getFastestPace() < dBOneTimeSportStatJ.getFastestPace() || (z && dBOneTimeSportStat.getFastestPace() != dBOneTimeSportStatJ.getFastestPace())) {
                    dBOneTimeSportStatJ.setFastestPace(dBOneTimeSportStat.getFastestPace());
                    z2 = true;
                }
                if (dBOneTimeSportStat.getLongestDistance() > dBOneTimeSportStatJ.getLongestDistance() || (z && dBOneTimeSportStat.getLongestDistance() != dBOneTimeSportStatJ.getLongestDistance())) {
                    dBOneTimeSportStatJ.setLongestDistance(dBOneTimeSportStat.getLongestDistance());
                    z2 = true;
                }
                if (dBOneTimeSportStat.getOxMax() > dBOneTimeSportStatJ.getOxMax() || (z && dBOneTimeSportStat.getOxMax() != dBOneTimeSportStatJ.getOxMax())) {
                    dBOneTimeSportStatJ.setOxMax(dBOneTimeSportStat.getOxMax());
                    z2 = true;
                }
                if (dBOneTimeSportStat.getBritishFastestPace() < dBOneTimeSportStatJ.getBritishFastestPace() || (z && dBOneTimeSportStat.getBritishFastestPace() != dBOneTimeSportStatJ.getBritishFastestPace())) {
                    dBOneTimeSportStatJ.setBritishFastestPace(dBOneTimeSportStat.getBritishFastestPace());
                    z2 = true;
                }
                if (dBOneTimeSportStat.getMaxDuration() > dBOneTimeSportStatJ.getMaxDuration() || (z && dBOneTimeSportStat.getMaxDuration() != dBOneTimeSportStatJ.getMaxDuration())) {
                    dBOneTimeSportStatJ.setMaxDuration(dBOneTimeSportStat.getMaxDuration());
                    z2 = true;
                }
                if (dBOneTimeSportStat.getModifiedTime() > dBOneTimeSportStatJ.getModifiedTime()) {
                    dBOneTimeSportStatJ.setModifiedTime(dBOneTimeSportStat.getModifiedTime());
                    z2 = true;
                }
                if (z2) {
                    wm4.a("OneTimeSportStatProcess", " insertOrUpdate() old data need update! trackType = " + sportMode + ", date = " + date);
                    if (dBOneTimeSportStat.getSyncStatus() == 0) {
                        dBOneTimeSportStatJ.setSyncStatus(0);
                        dBOneTimeSportStatJ.setUpdated(1);
                        wm4.a("OneTimeSportStatProcess", "insertOrUpdate() old data need update sync cloud! trackType = " + sportMode + ", date = " + date);
                    }
                    if (!cgl.t(dBOneTimeSportStat.getClientDataId()) && dBOneTimeSportStat.getModifiedTime() > 0) {
                        dBOneTimeSportStatJ.setClientDataId(dBOneTimeSportStat.getClientDataId());
                    }
                    wm4.a("OneTimeSportStatProcess", " insertOrUpdate() old data need update, data = " + dBOneTimeSportStatJ + ", date = " + date);
                    this.c.m(dBOneTimeSportStatJ);
                }
            } else {
                if (cgl.t(dBOneTimeSportStat.getClientDataId())) {
                    dBOneTimeSportStat.setClientDataId(cgl.o());
                }
                wm4.a("OneTimeSportStatProcess", " insertOrUpdate() insert result = " + this.c.g(dBOneTimeSportStat).longValue() + ", date = " + date + ", trackType = " + sportMode);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
