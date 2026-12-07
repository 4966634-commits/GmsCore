package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBTrackMetadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class pqn extends j8<DBTrackMetadata> {
    public final dqn e;

    public pqn() {
        super(DBTrackMetadata.class);
        this.e = this.c.a1();
    }

    private ConcurrentHashMap<Long, List<DBTrackMetadata>> f(long j, long j2) {
        List<DBTrackMetadata> listF = this.e.f(this.a, j, j2);
        ConcurrentHashMap<Long, List<DBTrackMetadata>> concurrentHashMap = new ConcurrentHashMap<>();
        if (!l80.b(listF)) {
            for (DBTrackMetadata dBTrackMetadata : listF) {
                List<DBTrackMetadata> list = concurrentHashMap.get(Long.valueOf(dBTrackMetadata.getStartTimestamp()));
                if (list != null) {
                    list.add(dBTrackMetadata);
                } else {
                    concurrentHashMap.put(Long.valueOf(dBTrackMetadata.getStartTimestamp()), new ArrayList(Collections.singletonList(dBTrackMetadata)));
                }
            }
        }
        return concurrentHashMap;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBTrackMetadata> list) {
        if (l80.b(list)) {
            wm4.d("TrackMetadataMerge", "merge insert data is null or empty");
            return false;
        }
        long startTimestamp = list.get(0).getStartTimestamp();
        long endTimestamp = list.get(0).getEndTimestamp();
        this.a = list.get(0).getSsoid();
        for (DBTrackMetadata dBTrackMetadata : list) {
            startTimestamp = Math.min(dBTrackMetadata.getStartTimestamp(), startTimestamp);
            endTimestamp = Math.max(dBTrackMetadata.getEndTimestamp(), endTimestamp);
        }
        ConcurrentHashMap<Long, List<DBTrackMetadata>> concurrentHashMapF = f(startTimestamp, endTimestamp);
        ArrayList arrayList = new ArrayList();
        for (DBTrackMetadata dBTrackMetadata2 : list) {
            wm4.c("TrackMetadataMerge", "merge sleep insert data, startTime: " + dBTrackMetadata2.getStartTimestamp() + ", end time: " + dBTrackMetadata2.getEndTimestamp() + ", sport mode: " + dBTrackMetadata2.getSportMode() + ", device category: " + dBTrackMetadata2.getDeviceCategory());
            List<DBTrackMetadata> list2 = concurrentHashMapF.get(Long.valueOf(dBTrackMetadata2.getStartTimestamp()));
            if (list2 == null) {
                arrayList.add(dBTrackMetadata2);
            } else if (!e(dBTrackMetadata2, list2, arrayList)) {
                arrayList.add(dBTrackMetadata2);
            }
        }
        return !this.e.a(arrayList).isEmpty();
    }

    public final boolean e(DBTrackMetadata dBTrackMetadata, List<DBTrackMetadata> list, List<DBTrackMetadata> list2) {
        for (DBTrackMetadata dBTrackMetadata2 : list) {
            if (dBTrackMetadata.getEndTimestamp() == dBTrackMetadata2.getEndTimestamp() && dBTrackMetadata2.getSportMode() == dBTrackMetadata.getSportMode()) {
                wm4.c("TrackMetadataMerge", String.format("same device and sport mode:(sportMode:%s, deviceCategory:%s, startTime:%s, endTime:%s)", Integer.valueOf(dBTrackMetadata.getSportMode()), dBTrackMetadata.getDeviceCategory(), Long.valueOf(dBTrackMetadata.getStartTimestamp()), Long.valueOf(dBTrackMetadata.getEndTimestamp())));
                if (dBTrackMetadata2.getClientDataId() == null || dBTrackMetadata.getClientDataId() == null) {
                    return true;
                }
                this.e.e(dBTrackMetadata2);
                dBTrackMetadata2.setAbnormalTrack(dBTrackMetadata.getAbnormalTrack());
                dBTrackMetadata2.setTotalDistance(dBTrackMetadata.getTotalDistance());
                dBTrackMetadata2.setTotalCalories(dBTrackMetadata.getTotalCalories());
                dBTrackMetadata2.setAvgPace(dBTrackMetadata.getAvgPace());
                dBTrackMetadata2.setClientDataId(dBTrackMetadata.getClientDataId());
                dBTrackMetadata2.setStrengthTrainingExtra(dBTrackMetadata.getStrengthTrainingExtra());
                list2.add(dBTrackMetadata2);
                return true;
            }
        }
        return false;
    }
}
