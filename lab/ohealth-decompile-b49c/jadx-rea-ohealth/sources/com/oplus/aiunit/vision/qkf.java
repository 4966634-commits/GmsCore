package com.oplus.aiunit.vision;

/* loaded from: classes8.dex */
public class qkf {
    public boolean a;
    public boolean b;
    public int c = rdn.f(6, 0);
    public int d = rdn.f(23, 0);

    public static qkf a() {
        qkf qkfVar = new qkf();
        qkfVar.a = true;
        qkfVar.b = false;
        qkfVar.c = rdn.f(6, 0);
        qkfVar.d = rdn.f(23, 0);
        return qkfVar;
    }

    public qkf b() {
        qkf qkfVar = new qkf();
        qkfVar.a = this.a;
        qkfVar.b = this.b;
        qkfVar.c = this.c;
        qkfVar.d = this.d;
        return qkfVar;
    }

    public int c() {
        return this.d;
    }

    public String d() {
        return nk8.g(this);
    }

    public int e() {
        return this.c;
    }

    public boolean f() {
        return this.b;
    }

    public boolean g() {
        return this.a;
    }

    public void h(qkf qkfVar) {
        this.a = qkfVar.a;
        this.b = qkfVar.b;
        this.c = qkfVar.c;
        this.d = qkfVar.d;
    }

    public void i(boolean z) {
        this.b = z;
        if (z) {
            this.c = rdn.f(0, 0);
            this.d = rdn.f(23, 59);
        } else {
            this.c = rdn.f(6, 0);
            this.d = rdn.f(23, 0);
        }
    }

    public void j(int i) {
        this.d = i;
    }

    public void k(boolean z) {
        this.a = z;
    }

    public void l(int i) {
        this.c = i;
    }
}
