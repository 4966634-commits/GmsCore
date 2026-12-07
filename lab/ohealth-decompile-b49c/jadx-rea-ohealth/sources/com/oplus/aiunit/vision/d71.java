package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class d71 implements tk6 {
    public String a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;

    public d71() {
    }

    @Override // com.oplus.aiunit.vision.tk6
    public float a() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.tk6
    public void b(float f) {
        this.b = f;
    }

    @Override // com.oplus.aiunit.vision.tk6
    public void c(float f) {
        this.c = f;
    }

    @Override // com.oplus.aiunit.vision.tk6
    public void d(float f) {
        this.e = f;
    }

    @Override // com.oplus.aiunit.vision.tk6
    public float e() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.tk6
    public void f(float f) {
        this.d = f;
    }

    @Override // com.oplus.aiunit.vision.tk6
    public float g() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.tk6
    public void h(float f) {
        this.g = f;
    }

    @Override // com.oplus.aiunit.vision.tk6
    public float i() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.tk6
    public void j(float f) {
        this.f = f;
    }

    @Override // com.oplus.aiunit.vision.tk6
    public float k() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.tk6
    public float l() {
        return this.b;
    }

    public String m() {
        return this.a;
    }

    public void n(String str) {
        this.a = str;
    }

    public String toString() {
        String str = this.a;
        return str == null ? i73.d(getClass()) : str;
    }

    public d71(tk6 tk6Var) {
        if (tk6Var instanceof d71) {
            this.a = ((d71) tk6Var).m();
        }
        this.b = tk6Var.l();
        this.c = tk6Var.g();
        this.d = tk6Var.i();
        this.e = tk6Var.e();
        this.f = tk6Var.a();
        this.g = tk6Var.k();
    }
}
