package com.oplus.aiunit.vision;

import com.google.zxing.NotFoundException;

/* loaded from: classes.dex */
public final class xk1 {
    public final wk1 a;
    public xl1 b;

    public xk1(wk1 wk1Var) {
        if (wk1Var == null) {
            throw new IllegalArgumentException("Binarizer must be non-null.");
        }
        this.a = wk1Var;
    }

    public xl1 a() throws NotFoundException {
        if (this.b == null) {
            this.b = this.a.b();
        }
        return this.b;
    }

    public ul1 b(int i, ul1 ul1Var) throws NotFoundException {
        return this.a.c(i, ul1Var);
    }

    public int c() {
        return this.a.d();
    }

    public int d() {
        return this.a.f();
    }

    public boolean e() {
        return this.a.e().f();
    }

    public xk1 f() {
        return new xk1(this.a.a(this.a.e().g()));
    }

    public String toString() {
        try {
            return a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
