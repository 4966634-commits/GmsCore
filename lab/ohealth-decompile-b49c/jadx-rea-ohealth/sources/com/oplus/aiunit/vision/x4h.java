package com.oplus.aiunit.vision;

import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;

/* loaded from: classes9.dex */
public abstract class x4h extends RippleDrawable implements bl6, yw9 {
    public final al6 i;

    public x4h(String str) {
        super(ColorStateList.valueOf(0), null, null);
        this.i = new al6(str, this);
    }

    @Override // com.oplus.aiunit.vision.bl6
    public final void a() {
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
    public final void f() {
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

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.i.u();
    }

    public boolean j() {
        return this.i.m();
    }

    public final boolean k() {
        return this.i.n();
    }

    public final boolean l() {
        return this.i.o();
    }

    public final boolean m() {
        return this.i.p();
    }

    public final boolean n() {
        return this.i.r();
    }

    public boolean o(int i) {
        return this.i.t(i);
    }

    public void p(boolean z) {
        this.i.y(z);
    }
}
