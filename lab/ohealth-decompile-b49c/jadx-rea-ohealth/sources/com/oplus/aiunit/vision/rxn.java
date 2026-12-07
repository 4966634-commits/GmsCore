package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes12.dex */
public class rxn<K> {
    public float a;
    public float b;
    public K c;
    public final fbo d;
    public final fbo e;
    public final fbo f;
    public final fbo g;
    public final btn h;

    public rxn() {
        this(null);
    }

    public btn a() {
        return this.h;
    }

    public rxn b(float f, float f2) {
        this.a = f;
        this.b = f2;
        return this;
    }

    public rxn c(float f, float f2) {
        this.e.d(f, f2);
        return this;
    }

    public rxn d(float f, float f2) {
        this.f.d(f, f2);
        return this;
    }

    public void e(float f, float f2) {
        this.g.d(f, f2);
    }

    public void f(float f, float f2) {
        btn btnVar = this.h;
        btnVar.a = f;
        btnVar.b = f2;
    }

    public String toString() {
        return "UIItem{mTarget=" + this.c + ", size=( " + this.a + Consistents.CONTACT_DOS + this.b + "), startPos =:" + this.e + ", startVel =:" + this.g + ", mMoveTarget =:" + this.d + ", mStartScale =:" + this.f + ", mStartVelocity =:" + this.g + ", mTransform =:" + this.h + "}@" + hashCode();
    }

    public rxn(K k) {
        this.a = 0.0f;
        this.b = 0.0f;
        this.d = new fbo();
        this.e = new fbo();
        this.f = new fbo(1.0f, 1.0f);
        this.g = new fbo();
        this.h = new btn();
        this.c = k;
    }
}
