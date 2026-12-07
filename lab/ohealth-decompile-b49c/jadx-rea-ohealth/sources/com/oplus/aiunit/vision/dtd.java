package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class dtd {
    public static void a() {
        rnp.j().i().put("EXPERIENCE_MAC", b());
    }

    public static t51 b() {
        return new und(c());
    }

    public static Proto.DeviceInfo c() {
        return Proto.DeviceInfo.newBuilder().setDeviceMac("EXPERIENCE_MAC").setDeviceCategory(String.valueOf(1)).setScreenType(Proto.ScreenType.SCREEN_TYPE_SQUARE).setDeviceUniqueId("EXPERIENCE_MAC").setScreenHeight(476).setScreenWidth(402).setScreenRadius(74).setScaledDensity(2.0f).setDensity(2.0f).build();
    }

    public static boolean d(String str) {
        return "EXPERIENCE_MAC".equals(str);
    }

    public static void e() {
        HashMap<String, t51> mapI = rnp.j().i();
        if (mapI.containsKey("EXPERIENCE_MAC")) {
            mapI.remove("EXPERIENCE_MAC");
        }
    }
}
