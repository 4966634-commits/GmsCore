package com.oplus.aiunit.vision;

import android.os.Build;

/* loaded from: classes11.dex */
public class ug {
    public static final String a = hk.b("kge&gxd}{&g{&Gxd}{J}adl", 8);
    public static final String b = hk.b("om|Gxd}{G[^MZ[AGF", 8);

    public static String a() {
        return Build.VERSION.SDK_INT >= 30 ? a : hk.a("kge&kgdgz&g{&KgdgzJ}adl");
    }

    public static String b() {
        return Build.VERSION.SDK_INT >= 30 ? b : hk.a("om|KgdgzG[^MZ[AGF");
    }
}
