package com.oplus.wearable.linkservice.transport.gms;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.wearableservice.api.GMSListenerManagaerApi;
import com.oplus.aiunit.vision.ug8;

@Route(path = "/gmsservice/GMSListenerManagaerApi")
/* loaded from: classes12.dex */
public class GMSListenerManagerImpl implements GMSListenerManagaerApi {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.heytap.health.wearableservice.api.GMSListenerManagaerApi
    public void l0(String str, ug8 ug8Var) {
        d.f().d(str, ug8Var);
    }

    @Override // com.heytap.health.wearableservice.api.GMSListenerManagaerApi
    public void q(String str, ug8 ug8Var) {
        d.f().l(str, ug8Var);
    }
}
