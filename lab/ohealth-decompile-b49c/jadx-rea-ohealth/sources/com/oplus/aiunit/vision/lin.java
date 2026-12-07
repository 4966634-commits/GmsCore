package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.health.base.router.libcore.LibCoreRrouterService;

@Deprecated
/* loaded from: classes8.dex */
public class lin {
    public static volatile lin c;
    public volatile String a;
    public Context b;

    public lin(Context context) {
        this.b = context;
    }

    public static lin a(Context context) {
        if (c != null) {
            return c;
        }
        synchronized (lin.class) {
            try {
                if (c == null) {
                    c = new lin(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    public String b() {
        LibCoreRrouterService libCoreRrouterService;
        synchronized (LibCoreRrouterService.class) {
            libCoreRrouterService = (LibCoreRrouterService) u1.c().a("/lib_core/LibCoreRrouterService").navigation();
        }
        this.a = libCoreRrouterService.E3();
        String strE3 = "";
        if (TextUtils.isEmpty(this.a)) {
            strE3 = libCoreRrouterService.E3();
            if (!TextUtils.isEmpty(strE3)) {
                this.a = strE3;
            }
            f2b.c("TokenHelper", "getToken | isLogin=" + libCoreRrouterService.isLogin() + " token=" + strE3);
        }
        f2b.c("TokenHelper", "getToken: " + this.a + " process=" + c0f.a() + " token=" + strE3);
        return this.a;
    }
}
