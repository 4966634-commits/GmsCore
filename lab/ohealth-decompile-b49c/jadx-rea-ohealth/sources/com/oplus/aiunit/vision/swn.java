package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBTumbleRecord;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class swn extends j8<DBTumbleRecord> {
    public final lwn e;

    public swn() {
        super(DBTumbleRecord.class);
        this.e = this.c.d1();
    }

    private ConcurrentHashMap<Long, List<DBTumbleRecord>> e(long j, long j2) {
        List<DBTumbleRecord> listF = this.e.f(this.a, j, j2);
        ConcurrentHashMap<Long, List<DBTumbleRecord>> concurrentHashMap = new ConcurrentHashMap<>();
        if (!l80.b(listF)) {
            for (DBTumbleRecord dBTumbleRecord : listF) {
                List<DBTumbleRecord> list = concurrentHashMap.get(Long.valueOf(dBTumbleRecord.getDataCreatedTimestamp()));
                if (list != null) {
                    list.add(dBTumbleRecord);
                } else {
                    concurrentHashMap.put(Long.valueOf(dBTumbleRecord.getDataCreatedTimestamp()), new CopyOnWriteArrayList(Collections.singletonList(dBTumbleRecord)));
                }
            }
        }
        return concurrentHashMap;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBTumbleRecord> list) {
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        this.a = list.get(0).getSsoid();
        for (DBTumbleRecord dBTumbleRecord : list) {
            dataCreatedTimestamp = Math.min(dBTumbleRecord.getDataCreatedTimestamp(), dataCreatedTimestamp);
            dataCreatedTimestamp2 = Math.max(dBTumbleRecord.getDataCreatedTimestamp(), dataCreatedTimestamp2);
        }
        ConcurrentHashMap<Long, List<DBTumbleRecord>> concurrentHashMapE = e(dataCreatedTimestamp, dataCreatedTimestamp2);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        for (DBTumbleRecord dBTumbleRecord2 : list) {
            wm4.c("TumbleRecordMerge", "merge tumble record insert data, dataCreatedTimestamp: " + dBTumbleRecord2.getDataCreatedTimestamp() + ", state: " + dBTumbleRecord2.getState());
            List<DBTumbleRecord> list2 = concurrentHashMapE.get(Long.valueOf(dBTumbleRecord2.getDataCreatedTimestamp()));
            if (list2 == null) {
                copyOnWriteArrayList.add(dBTumbleRecord2);
            } else if (dBTumbleRecord2.getModifiedTimestamp() > 0) {
                for (DBTumbleRecord dBTumbleRecord3 : list2) {
                    if (dBTumbleRecord2.getDeviceUniqueId().equals(dBTumbleRecord3.getDeviceUniqueId())) {
                        dBTumbleRecord3.setModifiedTimestamp(dBTumbleRecord2.getModifiedTimestamp());
                        dBTumbleRecord3.setSyncStatus(1);
                        dBTumbleRecord3.setUpdated(0);
                        copyOnWriteArrayList2.add(dBTumbleRecord3);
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
