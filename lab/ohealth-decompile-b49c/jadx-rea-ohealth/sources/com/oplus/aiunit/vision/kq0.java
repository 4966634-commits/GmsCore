package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilDetail;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class kq0 extends j8<DBAtrialFibrilDetail> {
    public final bq0 e;

    public kq0() {
        super(DBAtrialFibrilDetail.class);
        this.e = this.c.l();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBAtrialFibrilDetail> list) {
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        this.a = list.get(0).getSsoid();
        for (DBAtrialFibrilDetail dBAtrialFibrilDetail : list) {
            dataCreatedTimestamp = Math.min(dBAtrialFibrilDetail.getDataCreatedTimestamp(), dataCreatedTimestamp);
            dataCreatedTimestamp2 = Math.max(dBAtrialFibrilDetail.getDataCreatedTimestamp(), dataCreatedTimestamp2);
        }
        ConcurrentHashMap<Long, List<DBAtrialFibrilDetail>> concurrentHashMapE = e(dataCreatedTimestamp, dataCreatedTimestamp2);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        for (DBAtrialFibrilDetail dBAtrialFibrilDetail2 : list) {
            wm4.c("AtrialFibrilDetailMerge", "merge atrial fibril detail insert data, dataCreatedTimestamp: " + dBAtrialFibrilDetail2.getDataCreatedTimestamp() + ", status: " + dBAtrialFibrilDetail2.getAtrialFibrilStatus() + ", warn flag : " + dBAtrialFibrilDetail2.getWarnFlag());
            if (cgl.t(dBAtrialFibrilDetail2.getClientDataId())) {
                dBAtrialFibrilDetail2.setClientDataId(cgl.o());
            }
            List<DBAtrialFibrilDetail> list2 = concurrentHashMapE.get(Long.valueOf(dBAtrialFibrilDetail2.getDataCreatedTimestamp()));
            if (list2 == null) {
                copyOnWriteArrayList.add(dBAtrialFibrilDetail2);
            } else if (dBAtrialFibrilDetail2.getSyncStatus() > 0) {
                for (DBAtrialFibrilDetail dBAtrialFibrilDetail3 : list2) {
                    if (dBAtrialFibrilDetail2.getDeviceUniqueId().equals(dBAtrialFibrilDetail3.getDeviceUniqueId())) {
                        dBAtrialFibrilDetail3.setModifiedTimestamp(dBAtrialFibrilDetail2.getModifiedTimestamp());
                        dBAtrialFibrilDetail3.setSyncStatus(1);
                        dBAtrialFibrilDetail3.setUpdated(0);
                        copyOnWriteArrayList2.add(dBAtrialFibrilDetail3);
                    }
                }
            }
        }
        if (!l80.b(copyOnWriteArrayList)) {
            this.e.a(copyOnWriteArrayList);
        }
        if (!l80.b(copyOnWriteArrayList2)) {
            this.e.b(copyOnWriteArrayList2);
        }
        return true;
    }

    public final ConcurrentHashMap<Long, List<DBAtrialFibrilDetail>> e(long j, long j2) {
        List<DBAtrialFibrilDetail> listF = this.e.f(this.a, j, j2);
        ConcurrentHashMap<Long, List<DBAtrialFibrilDetail>> concurrentHashMap = new ConcurrentHashMap<>();
        if (!l80.b(listF)) {
            for (DBAtrialFibrilDetail dBAtrialFibrilDetail : listF) {
                List<DBAtrialFibrilDetail> list = concurrentHashMap.get(Long.valueOf(dBAtrialFibrilDetail.getDataCreatedTimestamp()));
                if (list != null) {
                    list.add(dBAtrialFibrilDetail);
                } else {
                    concurrentHashMap.put(Long.valueOf(dBAtrialFibrilDetail.getDataCreatedTimestamp()), new CopyOnWriteArrayList(Collections.singletonList(dBAtrialFibrilDetail)));
                }
            }
        }
        return concurrentHashMap;
    }
}
