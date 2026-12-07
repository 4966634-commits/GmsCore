package com.oplus.aiunit.vision;

import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.watch.sporthealthsettings2.SHSettingManager;

/* loaded from: classes11.dex */
public class am implements to9 {
    public static String a = xim.i();

    @Override // com.oplus.aiunit.vision.to9
    public void a(BaseActivity baseActivity, String str) {
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(str);
        if (boundDeviceInfoByMac != null) {
            SHSettingManager.v(str, boundDeviceInfoByMac.getModel()).I();
        }
    }

    @Override // com.oplus.aiunit.vision.to9
    public void b(BaseActivity baseActivity, yb1<Object> yb1Var, String str) {
        jzn jznVar = new jzn();
        jznVar.a(a);
        jznVar.b(str);
        yb1Var.d(new Object());
        yng.c().h(str);
    }
}
