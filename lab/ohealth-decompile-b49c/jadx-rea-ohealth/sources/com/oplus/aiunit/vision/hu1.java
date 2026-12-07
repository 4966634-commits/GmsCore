package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressure;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class hu1 extends j8<DBBloodPressure> {
    public final st1 e;

    public hu1() {
        super(DBBloodPressure.class);
        this.e = this.c.p();
    }

    private ConcurrentHashMap<Long, List<DBBloodPressure>> e(long j, long j2) {
        List<DBBloodPressure> listF = this.e.f(this.a, j, j2, 1);
        ConcurrentHashMap<Long, List<DBBloodPressure>> concurrentHashMap = new ConcurrentHashMap<>();
        if (!l80.b(listF)) {
            for (DBBloodPressure dBBloodPressure : listF) {
                List<DBBloodPressure> list = concurrentHashMap.get(Long.valueOf(dBBloodPressure.getMeasureTimestamp()));
                if (list != null) {
                    list.add(dBBloodPressure);
                } else {
                    concurrentHashMap.put(Long.valueOf(dBBloodPressure.getMeasureTimestamp()), new ArrayList(Collections.singletonList(dBBloodPressure)));
                }
            }
        }
        return concurrentHashMap;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBBloodPressure> list) {
        this.a = list.get(0).getSsoid();
        long measureTimestamp = list.get(0).getMeasureTimestamp();
        long measureTimestamp2 = list.get(0).getMeasureTimestamp();
        for (DBBloodPressure dBBloodPressure : list) {
            measureTimestamp = Math.min(dBBloodPressure.getMeasureTimestamp(), measureTimestamp);
            measureTimestamp2 = Math.max(dBBloodPressure.getMeasureTimestamp(), measureTimestamp2);
        }
        ConcurrentHashMap<Long, List<DBBloodPressure>> concurrentHashMapE = e(measureTimestamp, measureTimestamp2);
        ArrayList arrayList = new ArrayList();
        for (DBBloodPressure dBBloodPressure2 : list) {
            if (cgl.c(Integer.valueOf(dBBloodPressure2.getSystolic())) || cgl.b(Integer.valueOf(dBBloodPressure2.getDiastolic()))) {
                wm4.c("BloodPressureMerge", "merge bloodOxygenSaturationValue is out of range, measureTimestamp: " + dBBloodPressure2.getMeasureTimestamp() + ", systolic: " + dBBloodPressure2.getSystolic() + ", diastolic: " + dBBloodPressure2.getDiastolic());
            } else {
                if (dBBloodPressure2.getDisplay() != 2) {
                    dBBloodPressure2.setDisplay(1);
                }
                List<DBBloodPressure> list2 = concurrentHashMapE.get(Long.valueOf(dBBloodPressure2.getMeasureTimestamp()));
                if (l80.b(list2)) {
                    arrayList.add(dBBloodPressure2);
                } else {
                    for (DBBloodPressure dBBloodPressure3 : list2) {
                        if (dBBloodPressure3.getDeviceUniqueId().equals(dBBloodPressure2.getDeviceUniqueId()) && dBBloodPressure2.getDisplay() == 2 && dBBloodPressure3.getDisplay() != 2) {
                            dBBloodPressure3.setDisplay(2);
                            dBBloodPressure3.setDeleted(1);
                            arrayList.add(dBBloodPressure3);
                        }
                    }
                    arrayList.add(dBBloodPressure2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        return !this.e.a(arrayList).isEmpty();
    }
}
