package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.snore.SnoreFeature;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreFeature;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class amj extends e8k<DBSnoreFeature, SnoreFeature> {
    public final plj d = this.c.J0();

    public amj() {
        this.b = new zlj();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<SnoreFeature> list) {
        if (l80.b(list)) {
            wm4.d("SnoreFeatureStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SnoreFeatureStore", "saveSportHealthData list size is " + list.size());
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (SnoreFeature snoreFeature : list) {
            if (snoreFeature != null) {
                DBSnoreFeature dBSnoreFeature = new DBSnoreFeature();
                dBSnoreFeature.setSsoid(snoreFeature.getSsoid());
                dBSnoreFeature.setClientId(snoreFeature.getClientId());
                dBSnoreFeature.setDeviceUniqueId(snoreFeature.getDeviceUniqueId());
                dBSnoreFeature.setRecordStartTimestamp(snoreFeature.getRecordStartTimestamp());
                dBSnoreFeature.setRecordEndTimestamp(snoreFeature.getRecordEndTimestamp());
                dBSnoreFeature.setSnoreStartTimestamp(snoreFeature.getSnoreStartTimestamp());
                dBSnoreFeature.setSnoreEndTimestamp(snoreFeature.getSnoreEndTimestamp());
                dBSnoreFeature.setFeatures(nk8.g(snoreFeature.getFeatures()));
                copyOnWriteArrayList.add(dBSnoreFeature);
            }
        }
        return !this.d.a(copyOnWriteArrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SnoreFeature> g(List<DBSnoreFeature> list, DataReadOption dataReadOption) {
        if (l80.b(list)) {
            wm4.d("SnoreFeatureStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSnoreFeature dBSnoreFeature : list) {
            SnoreFeature snoreFeature = new SnoreFeature();
            snoreFeature.setSsoid(dBSnoreFeature.getSsoid());
            snoreFeature.setDeviceUniqueId(dBSnoreFeature.getDeviceUniqueId());
            snoreFeature.setClientId(dBSnoreFeature.getClientId());
            snoreFeature.setRecordStartTimestamp(dBSnoreFeature.getRecordStartTimestamp());
            snoreFeature.setRecordEndTimestamp(dBSnoreFeature.getRecordEndTimestamp());
            snoreFeature.setSnoreStartTimestamp(dBSnoreFeature.getSnoreStartTimestamp());
            snoreFeature.setSnoreEndTimestamp(dBSnoreFeature.getSnoreEndTimestamp());
            snoreFeature.setFeatures(nk8.d(dBSnoreFeature.getFeatures(), Float.class));
            arrayList.add(snoreFeature);
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSnoreFeature> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        wm4.c("SnoreFeatureStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SnoreFeatureStore", sb.toString());
        return count > 0 ? this.d.k(ssoid, startTime, endTime, 1, count) : this.d.j(ssoid, startTime, endTime, 1);
    }
}
