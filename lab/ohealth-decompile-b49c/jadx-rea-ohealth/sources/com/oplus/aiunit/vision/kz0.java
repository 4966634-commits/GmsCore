package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public class kz0 {
    public byte[] a;
    public boolean b = false;
    public boolean c;
    public int d;
    public wo2<Void> e;

    public kz0(byte[] bArr) {
        this.a = bArr;
    }

    public void a(Throwable th, int i, String str) {
        r6p.k("BTCommand", "failed: errorCode=" + i + " msg=" + str);
        wo2<Void> wo2Var = this.e;
        if (wo2Var != null) {
            wo2Var.a(th, i);
        }
    }

    public wo2<Void> b() {
        return this.e;
    }

    public byte[] c() {
        return this.a;
    }

    public int d() {
        return this.d;
    }

    public boolean e() {
        return this.b;
    }

    public boolean f() {
        return this.c;
    }

    public void g(wo2<Void> wo2Var) {
        this.e = wo2Var;
    }

    public void h(boolean z) {
        this.c = z;
    }

    public void i(int i) {
        this.d = i;
    }
}
