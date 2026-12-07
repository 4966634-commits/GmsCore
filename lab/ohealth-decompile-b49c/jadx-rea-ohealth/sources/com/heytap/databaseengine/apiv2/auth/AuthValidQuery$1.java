package com.heytap.databaseengine.apiv2.auth;

import com.heytap.databaseengine.callback.ICommonListener;
import com.oplus.aiunit.vision.km8;
import com.oplus.aiunit.vision.qu0;
import java.util.List;

/* loaded from: classes8.dex */
class AuthValidQuery$1 extends ICommonListener.Stub {
    final /* synthetic */ qu0 this$0;

    public AuthValidQuery$1(qu0 qu0Var) {
    }

    @Override // com.heytap.databaseengine.callback.ICommonListener
    public void onFailure(int i, List list) {
        km8.e("AuthValidQuery", "app has something wrong.");
        qu0.c(null);
        throw null;
    }

    @Override // com.heytap.databaseengine.callback.ICommonListener
    public void onSuccess(int i, List list) {
        km8.e("AuthValidQuery", "app status is ok.");
        qu0.c(null);
        throw null;
    }
}
