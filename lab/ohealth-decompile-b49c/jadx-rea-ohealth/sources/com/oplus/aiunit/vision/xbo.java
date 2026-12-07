package com.oplus.aiunit.vision;

import android.os.Build;
import com.oplus.os.OplusBuild;

/* loaded from: classes12.dex */
public class xbo {
    public static boolean a() {
        try {
            return OplusBuild.getOplusOSVERSION() >= 22;
        } catch (Throwable th) {
            w1e.b("Get OsVersion Exception : " + th.toString());
            return false;
        }
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT >= 31;
    }
}
