package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.HeartRateWarning;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBHeartRateWarning;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public class bb9 extends e8k<DBHeartRateWarning, HeartRateWarning> {
    public final ma9 d;

    public bb9() {
        this.b = new ab9();
        this.d = this.c.b0();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<HeartRateWarning> list) {
        wm4.c("HeartRateWarningStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<HeartRateWarning> g(List<DBHeartRateWarning> list, DataReadOption dataReadOption) {
        return i25.a.o(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws RemoteException {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        if ("number_of_warnings".equals(dataReadOption.getDataReadType())) {
            wx4.k(i, Collections.singletonList(Long.valueOf(this.d.k(startTime, endTime, 1, ssoid))), iDataReadResultListener);
        } else {
            super.i(i, list, iDataReadResultListener, dataReadOption);
        }
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBHeartRateWarning> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int sortOrder = dataReadOption.getSortOrder();
        int count = dataReadOption.getCount();
        wm4.c("HeartRateWarningStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("HeartRateWarningStore", sb.toString());
        if ("number_of_warnings".equals(dataReadOption.getDataReadType())) {
            return null;
        }
        return count > 0 ? this.d.l(startTime, endTime, 1, sortOrder, count, ssoid) : this.d.j(ssoid, startTime, endTime, sortOrder);
    }
}
