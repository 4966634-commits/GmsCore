package com.heytap.health.core.provider.auth;

import com.heytap.health.core.provider.auth.struct.PackageInfoBody;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.yib;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes10.dex */
public class PackageInfoStore {
    private static final String TAG = "PackageInfoStore";

    private void savePackageInfoToSp(List<PackageInfoBody> list) {
        f2b.c(TAG, "keySets: " + Arrays.toString(hnh.m("sdkCallerClientIdList").f()));
        hnh.m("sdkCallerClientIdList").c();
        for (PackageInfoBody packageInfoBody : list) {
            hnh.m("sdkCallerClientIdList").B(packageInfoBody.getClientId(), nk8.g(packageInfoBody));
        }
    }

    public yib<Boolean> initPackageInfo() {
        return yib.d();
    }
}
