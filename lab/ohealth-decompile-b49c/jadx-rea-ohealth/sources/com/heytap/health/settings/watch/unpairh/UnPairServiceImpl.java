package com.heytap.health.settings.watch.unpairh;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.device_settings.unpair.UnPairService;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qyn;
import com.oplus.aiunit.vision.ryn;
import com.oplus.aiunit.vision.z2h;
import kotlin.Unit;

@Route(path = "/device_settings_impl/device/UnPairServiceImpl")
/* loaded from: classes11.dex */
public class UnPairServiceImpl implements UnPairService {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.heytap.health.device_settings.unpair.UnPairService
    public ocd<z2h<Unit>> p(String str, String str2) {
        return ryn.a.c(str, str2);
    }

    @Override // com.heytap.health.device_settings.unpair.UnPairService
    public void q1(Context context, String str, String str2, qyn qynVar) {
        ryn.a.e(context, str, str2, qynVar);
    }
}
