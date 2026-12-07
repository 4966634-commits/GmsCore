package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ue7 {
    public static /* synthetic */ Boolean a(uv5 uv5Var) {
        boolean zE9 = uv5Var.e9();
        f2b.u("FamilyDeviceUtil", "isFamilyDeviceByMac=" + zE9);
        return Boolean.valueOf(zE9);
    }

    public static boolean b() {
        return c(lo4.managerApi.getCurrActiveMac());
    }

    public static boolean c(String str) {
        return ((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.te7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ue7.a((uv5) obj);
            }
        })).booleanValue();
    }
}
