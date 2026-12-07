package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Texture;

/* loaded from: classes9.dex */
public class e9n {
    public Texture a;
    public float b;
    public float c;
    public float d;
    public float e;
    public int f;
    public int g;

    public e9n() {
    }

    public void a(boolean z, boolean z2) {
        if (z) {
            float f = this.b;
            this.b = this.d;
            this.d = f;
        }
        if (z2) {
            float f2 = this.c;
            this.c = this.e;
            this.e = f2;
        }
    }

    public int b() {
        return this.g;
    }

    public int c() {
        return this.f;
    }

    public int d() {
        return Math.round(this.b * this.a.D());
    }

    public int e() {
        return Math.round(this.c * this.a.A());
    }

    public Texture f() {
        return this.a;
    }

    public void g(float f, float f2, float f3, float f4) {
        int iD = this.a.D();
        int iA = this.a.A();
        float f5 = iD;
        this.f = Math.round(Math.abs(f3 - f) * f5);
        float f6 = iA;
        int iRound = Math.round(Math.abs(f4 - f2) * f6);
        this.g = iRound;
        if (this.f == 1 && iRound == 1) {
            float f7 = 0.25f / f5;
            f += f7;
            f3 -= f7;
            float f8 = 0.25f / f6;
            f2 += f8;
            f4 -= f8;
        }
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    public void h(int i, int i2, int i3, int i4) {
        float fD = 1.0f / this.a.D();
        float fA = 1.0f / this.a.A();
        g(i * fD, i2 * fA, (i + i3) * fD, (i2 + i4) * fA);
        this.f = Math.abs(i3);
        this.g = Math.abs(i4);
    }

    public void i(e9n e9nVar) {
        this.a = e9nVar.a;
        g(e9nVar.b, e9nVar.c, e9nVar.d, e9nVar.e);
    }

    public void j(e9n e9nVar, int i, int i2, int i3, int i4) {
        this.a = e9nVar.a;
        h(e9nVar.d() + i, e9nVar.e() + i2, i3, i4);
    }

    public e9n(Texture texture) {
        if (texture == null) {
            throw new IllegalArgumentException("texture cannot be null.");
        }
        this.a = texture;
        h(0, 0, texture.D(), texture.A());
    }

    public e9n(Texture texture, int i, int i2, int i3, int i4) {
        this.a = texture;
        h(i, i2, i3, i4);
    }

    public e9n(e9n e9nVar, int i, int i2, int i3, int i4) {
        j(e9nVar, i, i2, i3, i4);
    }
}
