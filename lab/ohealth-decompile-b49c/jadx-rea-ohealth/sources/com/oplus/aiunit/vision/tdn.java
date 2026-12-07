package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public class tdn {
    public static final sdn a = new cfd();
    public static final sdn b = new m56();

    public static sdn a() {
        ip4 ip4Var = lo4.managerApi;
        if (TextUtils.isEmpty(ip4Var.getCurrentConnectId())) {
            f2b.g("TimeHandlerFactory", "[get] --> node is null");
            return null;
        }
        if (!fdn.a(ip4Var.getCurrentConnectId()).y3()) {
            return b;
        }
        f2b.o("TimeHandlerFactory", "[get] --> watchV1 or band");
        return a;
    }
}
