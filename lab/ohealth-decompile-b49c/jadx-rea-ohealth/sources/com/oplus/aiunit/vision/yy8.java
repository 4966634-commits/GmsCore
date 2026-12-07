package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBHealthOriginData;
import java.util.List;

/* loaded from: classes8.dex */
public class yy8 extends j8<DBHealthOriginData> {
    public final my8 e;

    public yy8() {
        super(DBHealthOriginData.class);
        this.e = this.c.U();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBHealthOriginData> list) {
        while (true) {
            boolean z = true;
            for (DBHealthOriginData dBHealthOriginData : list) {
                wm4.a("HealthOriginDataMerge", "merge insert data is: " + dBHealthOriginData);
                this.a = dBHealthOriginData.getSsoid();
                List<DBHealthOriginData> listC = this.e.c(this.a, dBHealthOriginData.getStartTimestamp(), dBHealthOriginData.getEndTimestamp(), dBHealthOriginData.getDeviceUniqueId(), dBHealthOriginData.getDataType());
                if (l80.b(listC)) {
                    if (cgl.t(dBHealthOriginData.getClientDataId())) {
                        dBHealthOriginData.setClientDataId(cgl.o());
                    }
                    if (this.e.g(dBHealthOriginData).longValue() > 0) {
                        break;
                    }
                    z = false;
                } else {
                    for (DBHealthOriginData dBHealthOriginData2 : listC) {
                        if (dBHealthOriginData.getModifiedTimestamp() > dBHealthOriginData2.getModifiedTimestamp() && dBHealthOriginData2.getSyncStatus() == 0) {
                            dBHealthOriginData2.setSyncStatus(1);
                            dBHealthOriginData2.setModifiedTimestamp(dBHealthOriginData.getModifiedTimestamp());
                            dBHealthOriginData2.setClientDataId(dBHealthOriginData.getClientDataId());
                            this.e.a(dBHealthOriginData2);
                        }
                    }
                }
            }
            return z;
        }
    }
}
