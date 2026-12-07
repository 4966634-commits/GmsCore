package com.oplus.aiunit.vision;

import com.heytap.health.base.constant.LaunchConstant;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class iln {
    public static String a = "com.heytap.health.international";

    public static void a(@NotNull hji hjiVar) {
        f2b.g("TouristHelper", "addClickProtoListener() not yet implemented");
    }

    public static boolean b() {
        f2b.g("TouristHelper", "checkHasAgreeHealth() not yet implemented");
        return true;
    }

    public static boolean c() {
        f2b.g("TouristHelper", "checkIsInTouristMode()");
        return !hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false);
    }

    public static boolean d() {
        f2b.g("TouristHelper", "getIsInTouristMode() not yet implemented");
        return false;
    }
}
