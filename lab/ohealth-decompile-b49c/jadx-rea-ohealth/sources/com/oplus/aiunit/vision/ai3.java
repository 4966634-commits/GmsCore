package com.oplus.aiunit.vision;

import android.content.pm.PackageManager;
import com.heytap.health.base.track.NxTrackHelper;

/* loaded from: classes8.dex */
public class ai3 extends y6a {
    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 100;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return y6a.PROCESS_ALL;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public String getTag() {
        return "CommonBackgroundInitializer";
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        bm.a();
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterInternetAgreed() {
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterPrivacyAgreed() throws PackageManager.NameNotFoundException {
        dxg.b();
        NxTrackHelper.t();
    }
}
