package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes10.dex */
public class vn9 {
    public static final String a = "vn9";

    public static synchronized void a() {
        if (zoh.INSTANCE.b(jf8.a())) {
            f2b.o(a, "token invalid intercept ignored in sales mode");
            return;
        }
        f2b.o(a, "token invalid intercept, send login broadcast");
        Context contextA = v9k.a();
        String packageName = contextA.getPackageName();
        Intent intent = new Intent("com.heytap.health.action.account_token_invalid");
        intent.setPackage(packageName);
        contextA.sendOrderedBroadcast(intent, null);
    }
}
