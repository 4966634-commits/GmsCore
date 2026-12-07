package com.oplus.aiunit.vision;

import com.heytap.health.band.utils.Bandsp;

/* loaded from: classes8.dex */
public class bec {
    public static String c = "morebean";
    public int a;
    public String b;

    public static int b() {
        return hnh.l().p("k_hand_prefer", 0);
    }

    public static bec c(String str) {
        String strT = Bandsp.c(Bandsp.SpName.MOREMANAGER).t(str + c);
        int iB = b();
        bec becVar = (bec) nk8.a(strT, bec.class);
        if (becVar == null) {
            becVar = new bec();
            becVar.b = str;
        }
        becVar.a = iB;
        return becVar;
    }

    public int a() {
        return this.a;
    }

    public void d() {
        Bandsp.c(Bandsp.SpName.MOREMANAGER).B(this.b + c, nk8.g(this));
    }

    public void e(int i) {
        this.a = i;
        hnh.l().z("k_hand_prefer", i);
    }
}
