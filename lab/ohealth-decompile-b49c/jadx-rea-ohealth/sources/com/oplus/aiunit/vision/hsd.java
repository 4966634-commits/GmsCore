package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes2.dex */
public class hsd {
    public static void a(vfl vflVar, List<String> list) {
        String strD = vflVar.d();
        if (strD == null) {
            return;
        }
        if (list.size() <= 5) {
            list.add(strD);
        } else {
            list.remove(5);
            list.add(5, strD);
        }
    }
}
