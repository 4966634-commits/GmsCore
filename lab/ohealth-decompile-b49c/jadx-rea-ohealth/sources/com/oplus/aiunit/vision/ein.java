package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Binder;
import android.text.TextUtils;

/* loaded from: classes12.dex */
public class ein {
    public final Context a;
    public final eu0 b;

    public ein(Context context) {
        this.a = context;
        this.b = new eu0(context);
    }

    public final boolean a(mu0 mu0Var, String str) {
        int iC = mu0Var.c();
        if (iC == 1001) {
            return false;
        }
        e(iC, str);
        return true;
    }

    public final boolean b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            w1e.c("Tingle Authentication Failed Cause Caller Package Empty");
            return true;
        }
        if (!TextUtils.isEmpty(str2)) {
            return false;
        }
        w1e.c("Tingle Authentication Failed Cause Descriptor Empty : " + str);
        return true;
    }

    public final boolean c(String str) {
        return this.b.d(str);
    }

    public final boolean d() {
        return Binder.getCallingUid() == 1000;
    }

    public final void e(int i, String str) {
        w1e.c("Tingle Authentication Failed " + dj3.a(i) + " Package : " + str);
    }

    public final void f(boolean z, String str, String str2, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("Tingle verity ");
        sb.append(z ? "SUCCESS" : "FAILED");
        sb.append(" Caller : [");
        sb.append(str);
        sb.append("] Descriptor : [");
        sb.append(str2);
        sb.append("] Method : [");
        sb.append(i4i.a(str2, i));
        sb.append("]");
        w1e.b(sb.toString());
    }

    public final boolean g(String str, String str2) {
        if (!i4i.c(str2)) {
            return false;
        }
        w1e.b("Tingle verity SUCCESS cause descriptor is [" + str2 + "], Caller Package [" + str + "]");
        return true;
    }

    public boolean h(String str, int i) {
        if (this.b.c()) {
            return true;
        }
        String strC = f70.e.c(this.a, Binder.getCallingUid(), Binder.getCallingPid());
        String strF = v13.f(this.a, strC);
        if (b(strC, str)) {
            return false;
        }
        if (d() || c(strF) || g(strC, str)) {
            return true;
        }
        if (this.b.b(strC, strF)) {
            boolean zI = i(i4i.a(str, i), strC);
            f(zI, strC, str, i);
            return zI;
        }
        mu0 mu0VarA = tu0.a(this.a, strC);
        if (a(mu0VarA, strC)) {
            return false;
        }
        this.b.e(strC, mu0VarA, strF);
        boolean zI2 = i(i4i.a(str, i), strC);
        f(zI2, strC, str, i);
        return zI2;
    }

    public final boolean i(String str, String str2) {
        mu0 mu0VarA = this.b.a(str2);
        if (mu0VarA != null) {
            return mu0VarA.a("tingle", str);
        }
        return false;
    }
}
