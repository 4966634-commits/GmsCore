package com.oplus.aiunit.vision;

import android.text.TextUtils;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class g25 {
    public static String b(int i, String str, boolean z) {
        String ssoid = bm.a().getSsoid();
        w9k w9kVarA = y9k.a(lo4.managerApi.getCurrentConnectId());
        if (!z || w9kVarA.f5()) {
            return zpl.d(ssoid + str + i);
        }
        return zpl.d(ssoid + str + i + "psm");
    }

    public static hnh c() {
        return hnh.m("band-sport-data");
    }

    public static int d(int i, String str, boolean z) {
        int iP;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (e(str)) {
            return h25.b(i, str, z);
        }
        int iP2 = c().p(b(i, str, z), 0);
        if (z && (iP = c().p(b(i, str, false), 0)) > 0 && iP > iP2) {
            f2b.o("Data-Sync", "Use main module startTime=" + iP + " dataType=" + i);
            iP2 = iP;
        }
        if (iP2 * 1000 > System.currentTimeMillis()) {
            iP2 = yfn.e();
        }
        if (iP2 > System.currentTimeMillis() / 1000) {
            f2b.g("Data-Sync", "Start time error, startTime=" + iP2 + " > " + (System.currentTimeMillis() / 1000));
            f(i, str, 0, z);
            iP2 = 0;
        }
        return Math.max(iP2, 0);
    }

    public static boolean e(String str) {
        return ((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.f25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).R7());
            }
        })).booleanValue();
    }

    public static void f(int i, String str, int i2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (e(str)) {
            h25.e(i, str, i2, z);
            return;
        }
        if (i2 < 0 || i2 > System.currentTimeMillis() / 1000) {
            f2b.c("Data-Sync", "Packet time error, dataType=" + i + ", errorTime=" + i2);
            return;
        }
        f2b.o("Data-Sync", "Save sport health data start time, dataType=" + i + ", time=" + i2 + ", mac=" + d7b.a(str));
        c().z(b(i, str, z), i2);
    }
}
