package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBSpo2Warning;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public class zxj extends e8k<DBSpo2Warning, Spo2Warning> {
    public final mxj d = this.c.O0();

    public zxj() {
        this.b = new yxj();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<Spo2Warning> list) {
        wm4.c("Spo2WarningStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<Spo2Warning> g(List<DBSpo2Warning> list, DataReadOption dataReadOption) {
        return i25.a.M(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws RemoteException {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        if ("number_of_warnings".equals(dataReadOption.getDataReadType())) {
            wx4.k(i, Collections.singletonList(Long.valueOf(this.d.j(startTime, endTime, ssoid))), iDataReadResultListener);
        } else {
            super.i(i, list, iDataReadResultListener, dataReadOption);
        }
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSpo2Warning> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        int count = dataReadOption.getCount();
        wm4.c("Spo2WarningStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("Spo2WarningStore", sb.toString());
        if ("number_of_warnings".equals(dataReadOption.getDataReadType())) {
            return null;
        }
        if (count > 0) {
            return this.d.f(startTime, endTime, dataReadOption.getSortOrder(), count, ssoid);
        }
        return this.d.h(ssoid, startTime, endTime, "start_timestamp" + str);
    }
}
