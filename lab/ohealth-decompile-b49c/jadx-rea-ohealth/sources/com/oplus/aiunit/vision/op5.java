package com.oplus.aiunit.vision;

import com.garmin.fit.Fit;
import java.io.OutputStream;

/* loaded from: classes9.dex */
public class op5 extends fl7 {
    public int a;
    public int b;
    public short c;

    public op5() {
        this.b = 2;
    }

    @Override // com.oplus.aiunit.vision.fl7
    public int a() {
        return this.a;
    }

    public np5 b() {
        return new np5(this);
    }

    public short c() {
        if (i()) {
            throw null;
        }
        return Fit.m.shortValue();
    }

    public String d() {
        if (i()) {
            throw null;
        }
        return null;
    }

    public short e() {
        return this.c;
    }

    public short f() {
        if (i()) {
            throw null;
        }
        return (short) 0;
    }

    public short g() {
        if (i()) {
            throw null;
        }
        return (short) 1;
    }

    public int h() {
        return this.b;
    }

    public boolean i() {
        return false;
    }

    public void j(gl7 gl7Var) {
        throw null;
    }

    public void k(OutputStream outputStream) {
        throw null;
    }

    public op5(np5 np5Var) {
        this(np5Var.x());
        this.a = np5Var.k();
    }

    public op5(op5 op5Var) {
        op5Var.getClass();
        j(null);
        this.a = op5Var.a();
    }
}
