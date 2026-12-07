package com.heytap.health.device.ota.check;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.m6d;

@Route(path = "/deviceota/OTAUpgradeServiceImpl")
/* loaded from: classes10.dex */
public class OTAUpgradeServiceImpl implements OTAUpgradeService {
    @Override // com.heytap.health.device.ota.check.OTAUpgradeService
    public void S0() {
        OobeStatusBean value = lo4.devicePrimary.nodeApi.c().getValue();
        f2b.o("OTACheckManager", "onMainActivityResume, getOobeStatusLivedata " + value);
        if (value == null || !value.isOobeFinish()) {
            return;
        }
        OTACheckManager.v(lo4.managerApi.getCurrentConnectId());
    }

    @Override // com.heytap.health.device.ota.check.OTAUpgradeService
    public void U0() {
        m6d.c().g();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.heytap.health.device.ota.check.OTAUpgradeService
    public void x0() {
        m6d.c().h();
    }
}
