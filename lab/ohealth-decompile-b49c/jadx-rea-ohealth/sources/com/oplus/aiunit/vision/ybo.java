package com.oplus.aiunit.vision;

import com.oplus.os.OplusBuild;

/* loaded from: classes12.dex */
public class ybo {
    public static synchronized boolean a() {
        try {
        } catch (Throwable th) {
            r2b.b("VersionUtils", "Get OsVersion Exception : " + th.toString(), new Object[0]);
            return false;
        }
        return OplusBuild.getOplusOSVERSION() >= 22;
    }
}
