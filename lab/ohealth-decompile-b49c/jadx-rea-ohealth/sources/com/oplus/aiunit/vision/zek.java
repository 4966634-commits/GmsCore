package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class zek extends j8<DBSportMetadata> {
    public final pek e;

    public zek() {
        super(DBSportMetadata.class);
        this.e = this.c.R0();
    }

    private ConcurrentHashMap<Long, List<DBSportMetadata>> f(long j, long j2) {
        List<DBSportMetadata> listF = this.e.f(this.a, j, j2);
        ConcurrentHashMap<Long, List<DBSportMetadata>> concurrentHashMap = new ConcurrentHashMap<>();
        if (!l80.b(listF)) {
            for (DBSportMetadata dBSportMetadata : listF) {
                List<DBSportMetadata> list = concurrentHashMap.get(Long.valueOf(dBSportMetadata.getStartTimestamp()));
                if (list != null) {
                    list.add(dBSportMetadata);
                } else {
                    concurrentHashMap.put(Long.valueOf(dBSportMetadata.getStartTimestamp()), new ArrayList(Collections.singletonList(dBSportMetadata)));
                }
            }
        }
        return concurrentHashMap;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBSportMetadata> list) {
        if (l80.b(list)) {
            wm4.d("SportMetadataMerge", "merge insert data is null or empty");
            return false;
        }
        long startTimestamp = list.get(0).getStartTimestamp();
        long endTimestamp = list.get(0).getEndTimestamp();
        this.a = list.get(0).getSsoid();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (DBSportMetadata dBSportMetadata : list) {
            wm4.c("SportMetadataMerge", "merge sport metadata insert data, startTime: " + dBSportMetadata.getStartTimestamp() + ", end time: " + dBSportMetadata.getEndTimestamp() + ", sport mode: " + dBSportMetadata.getSportMode() + ", client model: " + dBSportMetadata.getClientModel() + ", clientDataId: " + dBSportMetadata.getClientDataId());
            startTimestamp = Math.min(dBSportMetadata.getStartTimestamp(), startTimestamp);
            endTimestamp = Math.max(dBSportMetadata.getEndTimestamp(), endTimestamp);
            List list2 = (List) concurrentHashMap.get(dBSportMetadata.getDataClient());
            if (l80.b(list2)) {
                concurrentHashMap.put(dBSportMetadata.getDataClient(), new ArrayList(Collections.singletonList(dBSportMetadata)));
            } else {
                list2.add(dBSportMetadata);
            }
        }
        ConcurrentHashMap<Long, List<DBSportMetadata>> concurrentHashMapF = f(startTimestamp, endTimestamp);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            for (DBSportMetadata dBSportMetadata2 : (List) entry.getValue()) {
                List<DBSportMetadata> list3 = concurrentHashMapF.get(Long.valueOf(dBSportMetadata2.getStartTimestamp()));
                if (list3 != null) {
                    e(dBSportMetadata2, list3, arrayList2);
                }
            }
            arrayList.addAll((Collection) entry.getValue());
        }
        if (!arrayList2.isEmpty()) {
            this.e.j(arrayList2);
        }
        return !this.e.a(arrayList).isEmpty();
    }

    public final void e(DBSportMetadata dBSportMetadata, List<DBSportMetadata> list, List<DBSportMetadata> list2) {
        for (DBSportMetadata dBSportMetadata2 : list) {
            if (dBSportMetadata.getEndTimestamp() == dBSportMetadata2.getEndTimestamp() && dBSportMetadata2.getSportMode() == dBSportMetadata.getSportMode()) {
                wm4.c("SportMetadataMerge", String.format("same device and sport mode:(sportMode:%s, clientModel:%s, startTime:%s, endTime:%s, clientDataId:%s)", Integer.valueOf(dBSportMetadata2.getSportMode()), dBSportMetadata2.getClientModel(), Long.valueOf(dBSportMetadata2.getStartTimestamp()), Long.valueOf(dBSportMetadata2.getEndTimestamp()), dBSportMetadata2.getClientDataId()));
                list2.add(dBSportMetadata2);
            }
        }
    }
}
