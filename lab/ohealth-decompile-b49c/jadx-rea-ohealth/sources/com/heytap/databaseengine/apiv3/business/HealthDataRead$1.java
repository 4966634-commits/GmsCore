package com.heytap.databaseengine.apiv3.business;

import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.oplus.aiunit.vision.km8;
import com.oplus.aiunit.vision.qv8;
import java.util.List;

/* loaded from: classes8.dex */
class HealthDataRead$1 extends IDataReadResultListener.Stub {
    final /* synthetic */ qv8 this$0;
    final /* synthetic */ List val$dataSets;

    public HealthDataRead$1(qv8 qv8Var, List list) {
        this.val$dataSets = list;
    }

    @Override // com.heytap.databaseengine.callback.IDataReadResultListener
    public void onResult(List list, int i, int i2) {
        if (qv8.d(null, list, i2, this.val$dataSets)) {
            if (i == 0) {
                qv8.c(null);
                throw null;
            }
            km8.e("HealthDataRead", "get data failed, errorCode: " + i);
            qv8.c(null);
            throw null;
        }
    }
}
