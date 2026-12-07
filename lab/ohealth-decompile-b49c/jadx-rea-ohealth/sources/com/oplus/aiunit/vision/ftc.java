package com.oplus.aiunit.vision;

/* loaded from: classes8.dex */
public class ftc {
    public boolean a;
    public int b;
    public int c;

    public static ftc a() {
        ftc ftcVar = new ftc();
        ftcVar.a = false;
        ftcVar.b = rdn.f(22, 0);
        ftcVar.c = rdn.f(6, 0);
        return ftcVar;
    }

    public ftc b() {
        ftc ftcVar = new ftc();
        ftcVar.a = this.a;
        ftcVar.b = this.b;
        ftcVar.c = this.c;
        return ftcVar;
    }

    public int c() {
        return this.c;
    }

    public String d() {
        return nk8.g(this);
    }

    public int e() {
        return this.b;
    }

    public boolean f() {
        return this.a;
    }

    public void g(ftc ftcVar) {
        this.c = ftcVar.c;
        this.b = ftcVar.b;
        this.a = ftcVar.a;
    }

    public void h(int i) {
        this.c = i;
    }

    public void i(boolean z) {
        this.a = z;
    }

    public void j(int i) {
        this.b = i;
    }
}
