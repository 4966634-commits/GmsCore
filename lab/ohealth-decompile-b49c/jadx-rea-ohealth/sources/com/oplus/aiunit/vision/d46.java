package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public interface d46 extends em0 {
    static /* synthetic */ Integer e4(boolean z, uv5 uv5Var) {
        int i;
        if (z && !uv5Var.c9()) {
            gp4.a("DeviceStateAbility", d7b.a(uv5Var.Y8()) + ":disconnect");
            i = com.heytap.health.devicemanager.api.R$string.devicemanager_toast_disconnect;
        } else if (uv5Var.a9()) {
            hkb hkbVarO7 = uv5Var.o7();
            gp4.a("DeviceStateAbility", d7b.a(uv5Var.Y8()) + "mcuType:" + hkbVarO7.toString());
            i = hkbVarO7 == lua.a ? com.heytap.health.devicemanager.api.R$string.devicemanager_toast_light_intelligence_new : com.heytap.health.devicemanager.api.R$string.devicemanager_toast_long_battery_life_new;
        } else {
            gp4.a("DeviceStateAbility", d7b.a(uv5Var.Y8()) + ":getDeviceStateToast orther");
            i = -1;
        }
        return Integer.valueOf(i);
    }

    default int C(final boolean z) {
        return ((Integer) DeviceUtilsKt.b(this, new Function1() { // from class: com.oplus.aiunit.vision.c46
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d46.e4(z, (uv5) obj);
            }
        })).intValue();
    }
}
