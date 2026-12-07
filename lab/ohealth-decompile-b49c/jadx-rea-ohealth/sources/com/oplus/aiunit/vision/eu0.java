package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;

/* loaded from: classes12.dex */
public class eu0 {
    public final LruCache<String, mu0> a = new LruCache<>(lz3.b);
    public final Context b;
    public String c;

    public eu0(Context context) {
        this.b = context;
    }

    public mu0 a(String str) {
        return this.a.get(str);
    }

    public boolean b(String str, String str2) {
        String strB = f70.e.b(this.b, str);
        mu0 mu0Var = this.a.get(str);
        if (mu0Var == null || mu0Var.f() || !TextUtils.equals(str2, mu0Var.d())) {
            return false;
        }
        return TextUtils.equals(strB, mu0Var.b());
    }

    public boolean c() {
        if (TextUtils.isEmpty(this.c)) {
            this.c = v13.f(this.b, "android");
        }
        return TextUtils.equals(this.c, "72:8E:6B:5E:6D:3F:AA:00:E2:DE:12:CC:46:4D:02:7B:FF:E2:DD:87:32:99:67:F7:20:28:F2:FD:13:C1:22:E9");
    }

    public boolean d(String str) {
        if (TextUtils.isEmpty(this.c)) {
            this.c = v13.f(this.b, "android");
        }
        return TextUtils.equals(this.c, str);
    }

    public void e(String str, mu0 mu0Var, String str2) {
        mu0Var.e();
        mu0Var.h();
        mu0Var.g(str2);
        this.a.put(str, mu0Var);
    }
}
