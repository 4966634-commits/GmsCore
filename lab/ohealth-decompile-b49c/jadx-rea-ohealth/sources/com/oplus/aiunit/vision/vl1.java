package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes9.dex */
public final class vl1 {
    public static ul1 a(List<w87> list) {
        int size = list.size() * 2;
        int i = size - 1;
        if (list.get(list.size() - 1).c() == null) {
            i = size - 2;
        }
        ul1 ul1Var = new ul1(i * 12);
        int i2 = 0;
        int iB = list.get(0).c().b();
        for (int i3 = 11; i3 >= 0; i3--) {
            if (((1 << i3) & iB) != 0) {
                ul1Var.q(i2);
            }
            i2++;
        }
        for (int i4 = 1; i4 < list.size(); i4++) {
            w87 w87Var = list.get(i4);
            int iB2 = w87Var.b().b();
            for (int i5 = 11; i5 >= 0; i5--) {
                if (((1 << i5) & iB2) != 0) {
                    ul1Var.q(i2);
                }
                i2++;
            }
            if (w87Var.c() != null) {
                int iB3 = w87Var.c().b();
                for (int i6 = 11; i6 >= 0; i6--) {
                    if (((1 << i6) & iB3) != 0) {
                        ul1Var.q(i2);
                    }
                    i2++;
                }
            }
        }
        return ul1Var;
    }
}
