package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.snore.SnoreEnvNoise;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreEnvNoise;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes8.dex */
public class vkj extends e8k<DBSnoreEnvNoise, SnoreEnvNoise> {
    public final ikj d = this.c.I0();

    public vkj() {
        this.b = new tkj();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<SnoreEnvNoise> list) {
        wm4.c("SnoreEnvNoiseStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SnoreEnvNoise> g(List<DBSnoreEnvNoise> list, DataReadOption dataReadOption) {
        return i25.a.J(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSnoreEnvNoise> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        wm4.c("SnoreEnvNoiseStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SnoreEnvNoiseStore", sb.toString());
        return count > 0 ? this.d.k(ssoid, startTime, endTime, 1, count) : this.d.j(ssoid, startTime, endTime, 1);
    }
}
