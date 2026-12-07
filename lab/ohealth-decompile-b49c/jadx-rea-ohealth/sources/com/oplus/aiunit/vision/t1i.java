package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengine.model.snore.SensorOsaData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.snore.DBSensorOsa;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes8.dex */
public class t1i extends e8k<DBSensorOsa, SensorOsaData> {
    public final a1i d = this.c.v0();

    public t1i() {
        this.b = new s1i();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<SensorOsaData> list) {
        wm4.c("SensorOsaStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SensorOsaData> g(List<DBSensorOsa> list, DataReadOption dataReadOption) {
        return i25.a.D(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSensorOsa> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        String deviceUniqueId = dataReadOption.getDeviceUniqueId();
        wm4.c("SensorOsaStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SensorOsaStore", sb.toString());
        return !TextUtils.isEmpty(deviceUniqueId) ? count > 0 ? this.d.c(ssoid, deviceUniqueId, startTime, endTime, 1, count) : this.d.g(ssoid, deviceUniqueId, startTime, endTime, 1) : count > 0 ? this.d.k(ssoid, startTime, endTime, 1, count) : this.d.j(ssoid, startTime, endTime, 1);
    }
}
