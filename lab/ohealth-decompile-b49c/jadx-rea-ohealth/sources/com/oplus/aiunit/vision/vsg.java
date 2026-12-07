package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.relax.DBRelaxStat;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class vsg extends tck {
    public final ytg c = this.b.t0();

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        Iterator<SportHealthData> it = list.iterator();
        while (it.hasNext()) {
            c((DBRelaxStat) it.next(), z);
        }
    }

    public void b(DBRelaxStat dBRelaxStat, boolean z) {
        c(dBRelaxStat, z);
    }

    public final synchronized void c(DBRelaxStat dBRelaxStat, boolean z) {
        boolean z2;
        try {
            String ssoid = dBRelaxStat.getSsoid();
            int type = dBRelaxStat.getType();
            int date = dBRelaxStat.getDate();
            DBRelaxStat dBRelaxStatJ = this.c.j(ssoid, type, date);
            wm4.a("RelaxDataStatProcess", " insertOrUpdate() dbstat data = " + dBRelaxStat + ", date = " + date);
            wm4.a("RelaxDataStatProcess", " insertOrUpdate() old data = " + dBRelaxStatJ + ", date = " + date);
            if (dBRelaxStatJ != null) {
                boolean z3 = true;
                if (dBRelaxStat.getTotalDuration() > dBRelaxStatJ.getTotalDuration() || (z && dBRelaxStat.getTotalDuration() != dBRelaxStatJ.getTotalDuration())) {
                    dBRelaxStatJ.setTotalDuration(dBRelaxStat.getTotalDuration());
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (dBRelaxStat.getTotalCounts() > dBRelaxStatJ.getTotalCounts() || (z && dBRelaxStat.getTotalCounts() != dBRelaxStatJ.getTotalCounts())) {
                    dBRelaxStatJ.setTotalCounts(dBRelaxStat.getTotalCounts());
                } else {
                    z3 = z2;
                }
                if (z3) {
                    wm4.c("RelaxDataStatProcess", " insertOrUpdate() old data need update, data = " + dBRelaxStatJ + ", date = " + date);
                    this.c.c(dBRelaxStatJ);
                }
            } else {
                wm4.a("RelaxDataStatProcess", " insertOrUpdate() insert result = " + this.c.f(dBRelaxStat).longValue() + ", date = " + date + ", type = " + type);
            }
        } finally {
        }
    }

    public void d(String str, int i, int i2, boolean z) {
        List<DBRelaxStat> listA = this.c.a(str, i, Arrays.asList(1, 2, 3));
        if (l80.b(listA)) {
            DBRelaxStat dBRelaxStatJ = this.c.j(str, -2, i);
            if (dBRelaxStatJ != null) {
                this.c.b(dBRelaxStatJ);
                return;
            }
            return;
        }
        DBRelaxStat dBRelaxStat = listA.get(0);
        dBRelaxStat.setType(-2);
        dBRelaxStat.setSyncStatus(i2);
        wm4.a("RelaxDataStatProcess", "RelaxStat: " + dBRelaxStat);
        b(dBRelaxStat, z);
    }
}
