package com.heytap.health.devicemanagerimpl.processor.apiimpl;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.api.DMLocalDeviceManagerApi;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.oplus.aiunit.vision.ebo;
import com.oplus.aiunit.vision.vn0;

@Route(path = "/devicemanager/DMLocalDeviceManagerApi")
/* loaded from: classes10.dex */
public class DMLocalDeviceManagerImpl implements DMLocalDeviceManagerApi {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.heytap.health.devicemanager.api.DMLocalDeviceManagerApi
    public ebo<vn0> o() {
        return DMLocalDeviceManager.a.u();
    }
}
