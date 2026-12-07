package com.heytap.databaseengine.apiv2.auth;

import com.heytap.databaseengine.callback.ICommonListener;
import com.oplus.aiunit.vision.km8;
import com.oplus.aiunit.vision.ou0;
import java.util.List;

/* loaded from: classes8.dex */
class AuthRevokeQuery$1 extends ICommonListener.Stub {
    final /* synthetic */ ou0 this$0;

    public AuthRevokeQuery$1(ou0 ou0Var) {
    }

    @Override // com.heytap.databaseengine.callback.ICommonListener
    public void onFailure(int i, List list) {
        km8.e("AuthRevokeQuery", "revoke failed.");
        ou0.c(null);
        throw null;
    }

    @Override // com.heytap.databaseengine.callback.ICommonListener
    public void onSuccess(int i, List list) {
        km8.e("AuthRevokeQuery", "revoke succeed.");
        ou0.c(null);
        throw null;
    }
}
