package com.heytap.health.settings.watch.sporthealthsettings2;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.device_settings.health.SHSServiceApi;

@Route(path = "/settings/device/SHSettingManager")
/* loaded from: classes11.dex */
public class SHSServiceImpl implements SHSServiceApi {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.heytap.health.device_settings.health.SHSServiceApi
    public void t(String str, String str2) {
        SHSettingManager.v(str, str2).I();
    }
}
