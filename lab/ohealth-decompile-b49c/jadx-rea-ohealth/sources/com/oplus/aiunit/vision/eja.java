package com.oplus.aiunit.vision;

import com.alibaba.android.arouter.exception.NoRouteFoundException;
import com.alibaba.android.arouter.facade.Postcard;

/* loaded from: classes7.dex */
public class eja {
    public static void a(boolean z) {
        try {
            Postcard postcardA = u1.c().a("/app/MainActivity");
            d3b.c(postcardA);
            String name = postcardA.getClass().getName();
            boolean zD = bt.j().d(name);
            f2b.c("JumpUtils", "class:" + name + "    exists:" + zD + "    nfc:" + z);
            if (!zD) {
                u1.c().a("/app/MainActivity").navigation();
            } else if (z) {
                u1.c().a("/app/MainActivity").withString("tab", "2").navigation();
            }
        } catch (NoRouteFoundException e) {
            f2b.c("JumpUtils", e.getMessage());
        }
    }
}
