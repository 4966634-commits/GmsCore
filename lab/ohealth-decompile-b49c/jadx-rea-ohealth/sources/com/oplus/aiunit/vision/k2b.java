package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class k2b {
    public final String a;
    public int b;

    public k2b(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public void a(String str) {
        if (this.b >= 3) {
            ec8.a.debug(this.a, str);
        }
    }

    public void b(String str) {
        if (this.b >= 1) {
            ec8.a.error(this.a, str);
        }
    }

    public void c(String str, Throwable th) {
        if (this.b >= 1) {
            ec8.a.error(this.a, str, th);
        }
    }

    public int d() {
        return this.b;
    }

    public void e(String str) {
        if (this.b >= 2) {
            ec8.a.c(this.a, str);
        }
    }
}
