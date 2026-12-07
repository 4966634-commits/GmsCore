package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes10.dex */
public abstract class nd1 {
    public String a;
    public String b;
    public boolean c;
    public nd1 d;

    public nd1(String str, String str2) {
        this.b = str;
        this.a = str2;
        this.c = hnh.l().u(str2, "").contains(this.b);
    }

    public boolean a(String str) {
        if (TextUtils.equals(this.a, str)) {
            return this.c;
        }
        nd1 nd1Var = this.d;
        if (nd1Var != null) {
            return nd1Var.a(str);
        }
        return false;
    }

    public abstract void b();

    public abstract boolean c(boolean z);

    public boolean d(String str, boolean z) {
        if (TextUtils.equals(this.a, str)) {
            return c(z);
        }
        nd1 nd1Var = this.d;
        if (nd1Var != null) {
            return nd1Var.d(str, z);
        }
        f2b.c("RedDotInterceptor", "updateShow with empty tag: " + str);
        return false;
    }
}
