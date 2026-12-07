package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes12.dex */
public class fbo {
    public float a;
    public float b;

    public fbo() {
        this(0.0f, 0.0f);
    }

    public final fbo a(fbo fboVar) {
        this.a += fboVar.a;
        this.b += fboVar.b;
        return this;
    }

    public final fbo b(float f) {
        this.a *= f;
        this.b *= f;
        return this;
    }

    public final fbo c() {
        this.a = -this.a;
        this.b = -this.b;
        return this;
    }

    public final fbo d(float f, float f2) {
        this.a = f;
        this.b = f2;
        return this;
    }

    public final fbo e(fbo fboVar) {
        this.a = fboVar.a;
        this.b = fboVar.b;
        return this;
    }

    public final void f() {
        this.a = 0.0f;
        this.b = 0.0f;
    }

    public final fbo g(fbo fboVar) {
        this.a -= fboVar.a;
        this.b -= fboVar.b;
        return this;
    }

    public final String toString() {
        return "(" + this.a + Consistents.CONTACT_DOS + this.b + ")";
    }

    public fbo(float f, float f2) {
        this.a = f;
        this.b = f2;
    }
}
