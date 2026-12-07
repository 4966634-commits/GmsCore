package com.oplus.aiunit.vision;

import android.os.RemoteException;
import android.text.TextUtils;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.HealthOriginData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBHealthOriginData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;

/* loaded from: classes8.dex */
public class zy8 extends e8k<DBHealthOriginData, HealthOriginData> {
    public final my8 d = this.c.U();

    public zy8() {
        this.b = new yy8();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<HealthOriginData> list) {
        wm4.c("HealthOriginStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<HealthOriginData> g(List<DBHealthOriginData> list, DataReadOption dataReadOption) {
        return i25.a.p(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws RemoteException {
        wx4.f(i, nk8.d(nk8.g(list), HealthOriginData.class), iDataReadResultListener);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBHealthOriginData> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int readHealthDataType = dataReadOption.getReadHealthDataType();
        String ssoid = dataReadOption.getSsoid();
        String deviceUniqueId = dataReadOption.getDeviceUniqueId();
        wm4.c("HealthOriginStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("HealthOriginStore", sb.toString());
        return !TextUtils.isEmpty(deviceUniqueId) ? this.d.j(ssoid, startTime, endTime, deviceUniqueId, readHealthDataType) : this.d.f(ssoid, startTime, endTime, readHealthDataType);
    }
}
