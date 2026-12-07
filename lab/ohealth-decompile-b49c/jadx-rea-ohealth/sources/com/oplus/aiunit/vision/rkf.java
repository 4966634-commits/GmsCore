package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.health.band.utils.Bandsp;

/* loaded from: classes8.dex */
public class rkf {
    public String a;

    public rkf(Bundle bundle) {
        if (bundle != null) {
            this.a = bundle.getString("settingsDeviceMac", "");
        }
    }

    public final String a(String str) {
        return this.a + str;
    }

    public ftc b() {
        String strT = Bandsp.c(Bandsp.SpName.RAISEMANAGER).t(a("night"));
        return TextUtils.isEmpty(strT) ? ftc.a() : (ftc) nk8.a(strT, ftc.class);
    }

    public qkf c() {
        String strT = Bandsp.c(Bandsp.SpName.RAISEMANAGER).t(a("rasise"));
        return TextUtils.isEmpty(strT) ? qkf.a() : (qkf) nk8.a(strT, qkf.class);
    }

    public void d(qkf qkfVar) {
        Bandsp.c(Bandsp.SpName.RAISEMANAGER).B(a("rasise"), qkfVar.d());
    }

    public void e(ftc ftcVar) {
        Bandsp.c(Bandsp.SpName.RAISEMANAGER).B(a("night"), ftcVar.d());
    }
}
