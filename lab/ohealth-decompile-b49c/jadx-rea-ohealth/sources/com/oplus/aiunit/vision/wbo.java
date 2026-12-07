package com.oplus.aiunit.vision;

import com.oplus.os.OplusBuild;

/* loaded from: classes7.dex */
public class wbo {
    public static boolean a() {
        try {
            return OplusBuild.getOplusOSVERSION() >= 22;
        } catch (Throwable unused) {
            return false;
        }
    }
}
