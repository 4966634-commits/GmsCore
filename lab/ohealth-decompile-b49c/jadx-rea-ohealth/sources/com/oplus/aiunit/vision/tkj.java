package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.snore.DBSnoreEnvNoise;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class tkj extends j8<DBSnoreEnvNoise> {
    public final ikj e;

    public tkj() {
        super(DBSnoreEnvNoise.class);
        this.e = this.c.I0();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBSnoreEnvNoise> list) {
        if (l80.b(list)) {
            wm4.c("SnoreEnvNoiseMerge", "insertData param is null or empty");
            return true;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSnoreEnvNoise dBSnoreEnvNoise : list) {
            if (cgl.K(dBSnoreEnvNoise.getValue())) {
                wm4.c("SnoreEnvNoiseMerge", "insertData data value is out of range");
            } else {
                arrayList.add(dBSnoreEnvNoise);
            }
        }
        return !this.e.a(arrayList).isEmpty();
    }
}
