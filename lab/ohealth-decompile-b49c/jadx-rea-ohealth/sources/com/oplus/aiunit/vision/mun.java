package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.api.WatchTransportService;

/* loaded from: classes8.dex */
public class mun extends y6a {
    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public String getTag() {
        return "TPInit";
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        eu.a(this.mApplication);
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterPrivacyAgreed() {
        ((WatchTransportService) u1.c().a("/watchmain/WatchTransportService").navigation()).a(this.mApplication);
    }
}
