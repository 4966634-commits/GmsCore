package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class fu0 {
    public LruCache<String, nu0> a = new LruCache<>(nz3.b);
    public Context b;
    public String c;

    public fu0(Context context) {
        this.b = context;
        this.c = w13.e(context, "android");
    }

    public boolean a(String str, String str2) {
        nu0 nu0VarB = uu0.b(this.b, str, g00.e.b(this.b, str));
        nu0 nu0Var = this.a.get(str);
        if (nu0VarB == null || nu0Var == null || nu0Var.f() || !TextUtils.equals(str2, nu0Var.d())) {
            return false;
        }
        return Arrays.equals(nu0VarB.c(), nu0Var.c());
    }

    public boolean b(String str) {
        return TextUtils.equals(this.c, str);
    }

    public void c(String str, nu0 nu0Var, String str2) {
        nu0Var.e();
        nu0Var.h();
        nu0Var.g(str2);
        this.a.put(str, nu0Var);
    }

    public boolean d(String str, String str2, String str3) {
        nu0 nu0Var = this.a.get(str);
        if (nu0Var == null) {
            return false;
        }
        if (vim.c(str2, ".").size() > 2) {
            str2 = str2.substring(str2.lastIndexOf(".") + 1);
        }
        boolean z = nu0Var.a("epona", str2) || nu0Var.a("epona", str3);
        boolean z2 = nu0Var.a("tingle", str2) || nu0Var.a("tingle", str3);
        if (!z && z2) {
            v1e.b("Action : [" + str2 + "/" + str3 + "] is re-wrapped form Tingle, Caller : [" + str + "]");
        }
        return z || z2;
    }
}
