package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.base.constant.LaunchConstant;

/* loaded from: classes10.dex */
public class wt7 extends qra {
    @Override // com.oplus.aiunit.vision.qra
    public qra b() {
        return new i2f();
    }

    @Override // com.oplus.aiunit.vision.qra
    public void c(rra rraVar) {
        String strA = uy6.a(jf8.a(), tg0.B);
        boolean z = !TextUtils.isEmpty(strA) && (strA.contains("release") || strA.contains("stable"));
        boolean z2 = xim.v() && z && !ml0.m();
        f2b.o("LaunchActivity", "FirstLaunchHandler isFirstLaunch=" + rraVar.b + " branch = " + strA + " isRelease = " + z);
        if (z2) {
            o5h.c(rraVar.e);
            return;
        }
        e();
        if (!rraVar.b) {
            d(rraVar);
        } else {
            hnh.m(LaunchConstant.OOBE_NAME).D(LaunchConstant.IS_FIRST_LAUNCH, false);
            a(rraVar);
        }
    }

    public final void e() {
        if (xim.E() && "CN".equalsIgnoreCase(hnh.l().t("statement_region_key"))) {
            hnh.l().B("statement_region_key", "");
        }
    }
}
