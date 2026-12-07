package com.heytap.health.settings.me.minev2.ipml;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.api.DeviceInformationService;
import com.oplus.aiunit.vision.b26;

@Route(path = "/devicesetting/device")
/* loaded from: classes11.dex */
public class DeviceInformationServiceImpl implements DeviceInformationService {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.heytap.health.devicemanager.api.DeviceInformationService
    public LiveData<String> x2() {
        return b26.b;
    }
}
