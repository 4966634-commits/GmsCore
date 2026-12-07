package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;

/* loaded from: classes9.dex */
public abstract class y5l extends Drawable implements bl6, yw9 {
    public final al6 i;

    public y5l(String str) {
        this.i = new al6(str, this);
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void a() {
        this.i.a();
    }

    @Override // com.oplus.aiunit.vision.bl6
    public final void b() {
        this.i.b();
    }

    @Override // com.oplus.aiunit.vision.bl6
    public final void c() {
        this.i.c();
    }

    public void d(int i, boolean z, boolean z2, boolean z3) {
        this.i.d(i, z, z2, z3);
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void f() {
        this.i.f();
    }

    @Override // com.oplus.aiunit.vision.bl6
    public final void h() {
        this.i.h();
    }

    @Override // com.oplus.aiunit.vision.bl6
    public final void i() {
        this.i.i();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.i.u();
    }

    public final int j() {
        return this.i.k();
    }

    public boolean k() {
        return this.i.m();
    }

    public final boolean l() {
        return this.i.n();
    }

    public final boolean m() {
        return this.i.o();
    }

    public final boolean n() {
        return this.i.p();
    }

    public final boolean o() {
        return this.i.s();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        this.i.x(iArr);
        return super.onStateChange(iArr);
    }

    public boolean p(int i) {
        return this.i.t(i);
    }

    public final boolean q() {
        return this.i.v();
    }

    public void r(boolean z) {
        this.i.y(z);
    }

    public void s() {
        this.i.z();
    }

    public void t() {
        this.i.A();
    }
}
