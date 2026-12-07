package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengine.model.snore.HrvData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.snore.DBHrvData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes8.dex */
public class vk9 extends e8k<DBHrvData, HrvData> {
    public final oi9 d = this.c.c0();

    public vk9() {
        this.b = new uj9();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<HrvData> list) {
        wm4.c("HrvStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<HrvData> g(List<DBHrvData> list, DataReadOption dataReadOption) {
        return i25.a.t(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBHrvData> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        String deviceUniqueId = dataReadOption.getDeviceUniqueId();
        wm4.c("HrvStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("HrvStore", sb.toString());
        return !TextUtils.isEmpty(deviceUniqueId) ? count > 0 ? this.d.c(ssoid, deviceUniqueId, startTime, endTime, 1, count) : this.d.k(ssoid, deviceUniqueId, startTime, endTime, 1) : count > 0 ? this.d.j(ssoid, startTime, endTime, 1, count) : this.d.g(ssoid, startTime, endTime, 1);
    }
}
