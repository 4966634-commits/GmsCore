package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;

/* loaded from: classes10.dex */
public abstract class erh implements iw9 {
    public iw9 a;
    public String b;

    @Override // com.oplus.aiunit.vision.iw9
    public void a(iw9 iw9Var) {
        this.a = iw9Var;
    }

    @Override // com.oplus.aiunit.vision.iw9
    public void c(Uri uri, String str, Intent intent) {
        if (uri != null) {
            uri = Uri.parse(uri.toString().replace(" ", ""));
        }
        if (!e(uri)) {
            f2b.g("SchemeInterceptor", "url is inValid, try to changed");
            return;
        }
        String host = uri.getHost();
        this.b = host;
        f2b.c("SchemeInterceptor", "dispatcher scheme = " + this.b + ", isSchemeMatch is " + b(host) + ", interceptor is " + this);
        if (!b(this.b)) {
            iw9 iw9Var = this.a;
            if (iw9Var != null) {
                iw9Var.c(uri, str, null);
                return;
            }
            return;
        }
        try {
            d(uri, str, intent);
        } catch (Exception e) {
            f2b.f("Scheme childDispatcher err :" + e);
        }
    }

    public abstract void d(Uri uri, String str, Intent intent);

    public boolean e(Uri uri) {
        return (uri == null || uri.getScheme() == null || !uri.getScheme().startsWith("healthap")) ? false : true;
    }
}
