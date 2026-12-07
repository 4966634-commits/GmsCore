package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.relax.DBRelax;
import com.heytap.databaseengineservice.db.table.relax.DBRelaxStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class usg extends tck {
    public boolean d = false;
    public final fsg c = this.b.s0();

    private synchronized void e(List<SportHealthData> list) {
        wm4.c("RelaxDataStat", "stat start size is " + list.size());
        if (l80.b(list)) {
            wm4.d("RelaxDataStat", "stat() dbRelaxes is null or empty!");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.d = false;
        Iterator<SportHealthData> it = list.iterator();
        while (it.hasNext()) {
            DBRelax dBRelax = (DBRelax) it.next();
            boolean z = true;
            if (dBRelax.getDel() != 1) {
                z = false;
            }
            c(dBRelax, z);
        }
        if (this.d) {
            wm4.c("RelaxDataStat", "statRelax today relax Stat changed!");
            z12.e(this.a, 15);
        }
        wm4.c("RelaxDataStat", "saveStat size = " + list.size() + ", totalTime = " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        e(list);
    }

    public final DBRelaxStat b(String str, int i, String str2, int i2, long j, int i3, int i4, int i5) {
        DBRelaxStat dBRelaxStat = new DBRelaxStat();
        dBRelaxStat.setSsoid(str);
        dBRelaxStat.setDate(i);
        dBRelaxStat.setTimezone(str2);
        dBRelaxStat.setType(i2);
        dBRelaxStat.setTotalDuration(j);
        dBRelaxStat.setTotalCounts(i3);
        dBRelaxStat.setExtension(null);
        dBRelaxStat.setDisplay(i4);
        dBRelaxStat.setSyncStatus(i5);
        return dBRelaxStat;
    }

    public final void c(DBRelax dBRelax, boolean z) {
        String ssoid = dBRelax.getSsoid();
        int type = dBRelax.getType();
        long jR = h55.r(dBRelax.getStartTimestamp());
        long jL = h55.l(dBRelax.getStartTimestamp());
        int i = h55.i(dBRelax.getStartTimestamp());
        d(this.c.g(ssoid, jR, jL, type), dBRelax, z);
        ((vsg) uck.b(1025)).d(ssoid, i, dBRelax.getSyncStatus() != 1 ? 0 : 1, z);
        if (i == h55.i(System.currentTimeMillis())) {
            this.d = true;
        }
    }

    public final void d(List<DBRelax> list, DBRelax dBRelax, boolean z) {
        List<DBRelax> arrayList;
        if (l80.b(list)) {
            wm4.d("RelaxDataStat", "statDayRelax dbRelaxes is null or empty!");
            arrayList = new ArrayList<>();
        } else {
            arrayList = list;
        }
        wm4.a("RelaxDataStat", "statDayRelax dbRelaxes = " + arrayList.size() + ", type: " + dBRelax.getType());
        long relaxDuration = 0L;
        while (arrayList.iterator().hasNext()) {
            relaxDuration += r2.next().getRelaxDuration();
        }
        int i = h55.i(dBRelax.getStartTimestamp());
        int i2 = dBRelax.getSyncStatus() != 1 ? 0 : 1;
        String ssoid = dBRelax.getSsoid();
        int type = dBRelax.getType();
        String strS = h55.s(null);
        wm4.c("RelaxDataStat", String.format("totalDuration:%s, type:%s, count:%s, date:%s", Long.valueOf(relaxDuration), Integer.valueOf(type), Integer.valueOf(arrayList.size()), Integer.valueOf(i)));
        uck.b(1025).a(Collections.singletonList(b(ssoid, i, strS, type, relaxDuration, arrayList.size(), 1, i2)), z);
    }
}
