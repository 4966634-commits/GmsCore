package com.oplus.aiunit.vision;

import com.heytap.health.international.BuildConfig;

/* loaded from: classes8.dex */
public class x7b extends y6a {
    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 100;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public String getTag() {
        return "MainBackgroundInitializer";
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        uy6.a(this.mApplication, BuildConfig.Hello);
        c22.a(this.mApplication);
        esh.b(this.mApplication);
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterInternetAgreed() {
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterPrivacyAgreed() {
        f2b.o("MainBackgroundInitializer", "initAfterPrivacyAgreed");
    }
}
