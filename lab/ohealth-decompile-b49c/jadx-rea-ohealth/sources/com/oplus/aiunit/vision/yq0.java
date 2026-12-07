package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.atrialfibril.DBAtrialFibrilWarn;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class yq0 extends j8<DBAtrialFibrilWarn> {
    public final pq0 e;

    public yq0() {
        super(DBAtrialFibrilWarn.class);
        this.e = this.c.m();
    }

    private ConcurrentHashMap<Long, List<DBAtrialFibrilWarn>> e(long j, long j2) {
        List<DBAtrialFibrilWarn> listF = this.e.f(this.a, j, j2);
        ConcurrentHashMap<Long, List<DBAtrialFibrilWarn>> concurrentHashMap = new ConcurrentHashMap<>();
        if (!l80.b(listF)) {
            for (DBAtrialFibrilWarn dBAtrialFibrilWarn : listF) {
                List<DBAtrialFibrilWarn> list = concurrentHashMap.get(Long.valueOf(dBAtrialFibrilWarn.getDataCreatedTimestamp()));
                if (list != null) {
                    list.add(dBAtrialFibrilWarn);
                } else {
                    concurrentHashMap.put(Long.valueOf(dBAtrialFibrilWarn.getDataCreatedTimestamp()), new CopyOnWriteArrayList(Collections.singletonList(dBAtrialFibrilWarn)));
                }
            }
        }
        return concurrentHashMap;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBAtrialFibrilWarn> list) {
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        this.a = list.get(0).getSsoid();
        for (DBAtrialFibrilWarn dBAtrialFibrilWarn : list) {
            dataCreatedTimestamp = Math.min(dBAtrialFibrilWarn.getDataCreatedTimestamp(), dataCreatedTimestamp);
            dataCreatedTimestamp2 = Math.max(dBAtrialFibrilWarn.getDataCreatedTimestamp(), dataCreatedTimestamp2);
        }
        ConcurrentHashMap<Long, List<DBAtrialFibrilWarn>> concurrentHashMapE = e(dataCreatedTimestamp, dataCreatedTimestamp2);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        for (DBAtrialFibrilWarn dBAtrialFibrilWarn2 : list) {
            wm4.c("AtrialFibrilWarnMerge", "merge atrial fibril warn insert data, dataCreatedTimestamp: " + dBAtrialFibrilWarn2.getDataCreatedTimestamp() + ", status: " + dBAtrialFibrilWarn2.getAtrialFibrilStatus() + ", reliability : " + dBAtrialFibrilWarn2.getReliability());
            if (cgl.t(dBAtrialFibrilWarn2.getClientDataId())) {
                dBAtrialFibrilWarn2.setClientDataId(cgl.o());
            }
            List<DBAtrialFibrilWarn> list2 = concurrentHashMapE.get(Long.valueOf(dBAtrialFibrilWarn2.getDataCreatedTimestamp()));
            if (list2 == null) {
                copyOnWriteArrayList.add(dBAtrialFibrilWarn2);
            } else if (dBAtrialFibrilWarn2.getSyncStatus() > 0) {
                for (DBAtrialFibrilWarn dBAtrialFibrilWarn3 : list2) {
                    if (dBAtrialFibrilWarn2.getDeviceUniqueId().equals(dBAtrialFibrilWarn3.getDeviceUniqueId())) {
                        dBAtrialFibrilWarn3.setModifiedTimestamp(dBAtrialFibrilWarn2.getModifiedTimestamp());
                        dBAtrialFibrilWarn3.setSyncStatus(1);
                        dBAtrialFibrilWarn3.setUpdated(0);
                        copyOnWriteArrayList2.add(dBAtrialFibrilWarn3);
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
}
