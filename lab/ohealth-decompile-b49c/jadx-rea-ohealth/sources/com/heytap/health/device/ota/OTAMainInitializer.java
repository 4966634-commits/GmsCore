package com.heytap.health.device.ota;

import androidx.annotation.Keep;
import com.heytap.health.device.ota.OTAMainInitializer;
import com.heytap.health.device.ota.check.OTACheckManager;
import com.heytap.health.device.ota.check.OTAUpgradeService;
import com.heytap.health.device.ota.viewmodel.ConnectionStatusViewModel;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mrd;
import com.oplus.aiunit.vision.tx5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.y6a;
import java.util.List;

@Keep
/* loaded from: classes10.dex */
public class OTAMainInitializer extends y6a {

    public class a implements ConnectionStatusViewModel.b {
        public a() {
        }

        @Override // com.heytap.health.device.ota.viewmodel.ConnectionStatusViewModel.b
        public String a(String str) {
            return mrd.a(str).T();
        }
    }

    public static /* synthetic */ void a(List list) {
        if (list.isEmpty()) {
            ((OTAUpgradeService) u1.c().a("/deviceota/OTAUpgradeServiceImpl").navigation()).x0();
        } else {
            ((OTAUpgradeService) u1.c().a("/deviceota/OTAUpgradeServiceImpl").navigation()).U0();
        }
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 30;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        ConnectionStatusViewModel.y(new a());
        lo4.managerApi.e(new tx5() { // from class: com.oplus.aiunit.vision.c7d
            @Override // com.oplus.aiunit.vision.tx5
            public final void q(List list) {
                OTAMainInitializer.a(list);
            }
        });
        OTACheckManager.y();
    }
}
