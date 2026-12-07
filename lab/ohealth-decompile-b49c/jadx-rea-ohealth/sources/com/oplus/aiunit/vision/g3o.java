package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.band.utils.Bandsp;

/* loaded from: classes8.dex */
public class g3o {
    public static String d = "UpdateSpBean";
    public String a;
    public boolean b = false;
    public boolean c = true;

    public static g3o c(String str) {
        String strT = Bandsp.c(Bandsp.SpName.MOREMANAGER).t(str + d);
        if (!TextUtils.isEmpty(strT)) {
            return (g3o) nk8.a(strT, g3o.class);
        }
        g3o g3oVar = new g3o();
        g3oVar.a = str;
        return g3oVar;
    }

    public boolean a() {
        return this.c;
    }

    public boolean b() {
        return this.b;
    }

    public void d() {
        Bandsp.c(Bandsp.SpName.MOREMANAGER).B(this.a + d, nk8.g(this));
    }

    public void e(boolean z) {
        this.b = z;
    }

    public void f(boolean z) {
        this.c = z;
    }
}
