package com.heytap.databaseengine.apiv2.userinfo;

import com.heytap.databaseengine.callback.ICommonListener;
import com.oplus.aiunit.vision.j7o;
import com.oplus.aiunit.vision.km8;
import java.util.List;

/* loaded from: classes8.dex */
class UserInfoQuery$1 extends ICommonListener.Stub {
    final /* synthetic */ j7o this$0;

    public UserInfoQuery$1(j7o j7oVar) {
    }

    @Override // com.heytap.databaseengine.callback.ICommonListener
    public void onFailure(int i, List list) {
        km8.e("UserInfoQuery", "readUserInfo onFailure: endTime = " + System.currentTimeMillis());
        j7o.c(null);
        throw null;
    }

    @Override // com.heytap.databaseengine.callback.ICommonListener
    public void onSuccess(int i, List list) {
        km8.e("UserInfoQuery", "readUserInfo onSuccess: endTime = " + System.currentTimeMillis());
        j7o.c(null);
        throw null;
    }
}
