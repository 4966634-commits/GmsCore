package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBHeartRateWarning;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public class ab9 extends j8<DBHeartRateWarning> {
    public final ma9 e;

    public ab9() {
        super(DBHeartRateWarning.class);
        this.e = this.c.b0();
    }

    private HashMap<Long, List<DBHeartRateWarning>> e(long j, long j2) {
        List<DBHeartRateWarning> listF = this.e.f(this.a, j, j2);
        HashMap<Long, List<DBHeartRateWarning>> map = new HashMap<>();
        if (!l80.b(listF)) {
            for (DBHeartRateWarning dBHeartRateWarning : listF) {
                List<DBHeartRateWarning> list = map.get(Long.valueOf(dBHeartRateWarning.getStartTimestamp()));
                if (list != null) {
                    list.add(dBHeartRateWarning);
                } else {
                    map.put(Long.valueOf(dBHeartRateWarning.getStartTimestamp()), new ArrayList(Collections.singletonList(dBHeartRateWarning)));
                }
            }
        }
        return map;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBHeartRateWarning> list) {
        long startTimestamp = list.get(0).getStartTimestamp();
        long startTimestamp2 = list.get(0).getStartTimestamp();
        this.a = list.get(0).getSsoid();
        for (DBHeartRateWarning dBHeartRateWarning : list) {
            startTimestamp = Math.min(dBHeartRateWarning.getStartTimestamp(), startTimestamp);
            startTimestamp2 = Math.max(dBHeartRateWarning.getStartTimestamp(), startTimestamp2);
        }
        HashMap<Long, List<DBHeartRateWarning>> mapE = e(startTimestamp, startTimestamp2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (DBHeartRateWarning dBHeartRateWarning2 : list) {
            wm4.c("HeartRateWarningMerge", "merge heart rate warning insert data, dataCreatedTimestamp: " + dBHeartRateWarning2.getStartTimestamp() + ", heart rate type: " + dBHeartRateWarning2.getWarningHeartRateType() + ", heart rate value max: " + dBHeartRateWarning2.getMaxHeartRateThreshold());
            if (cgl.t(dBHeartRateWarning2.getClientDataId())) {
                dBHeartRateWarning2.setClientDataId(cgl.o());
            }
            List<DBHeartRateWarning> list2 = mapE.get(Long.valueOf(dBHeartRateWarning2.getStartTimestamp()));
            if (list2 == null) {
                arrayList.add(dBHeartRateWarning2);
            } else if (dBHeartRateWarning2.getModifiedTimestamp() > 0) {
                for (DBHeartRateWarning dBHeartRateWarning3 : list2) {
                    if (dBHeartRateWarning2.getDeviceUniqueId().equals(dBHeartRateWarning3.getDeviceUniqueId())) {
                        dBHeartRateWarning3.setModifiedTimestamp(dBHeartRateWarning2.getModifiedTimestamp());
                        dBHeartRateWarning3.setSyncStatus(1);
                        dBHeartRateWarning3.setUpdated(0);
                        arrayList2.add(dBHeartRateWarning3);
                    }
                }
            }
        }
        if (!l80.b(arrayList)) {
            this.e.a(arrayList);
        }
        if (!l80.b(arrayList2)) {
            this.e.b(arrayList2);
        }
        return true;
    }
}
