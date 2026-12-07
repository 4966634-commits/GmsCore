package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ir5 {
    public static boolean b() {
        return ((Boolean) ur5.d(lo4.managerApi.getCurrActiveMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.hr5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                uv5 uv5Var = (uv5) obj;
                return Boolean.valueOf(uv5Var.a9() && (uv5Var.u8() || uv5Var.o8() || uv5Var.p8()));
            }
        })).booleanValue();
    }
}
