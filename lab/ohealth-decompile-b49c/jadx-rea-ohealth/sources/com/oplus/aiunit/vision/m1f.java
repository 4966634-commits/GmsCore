package com.oplus.aiunit.vision;

import com.adobe.xmp.XMPException;

/* loaded from: classes9.dex */
public final class m1f extends ppd {
    public m1f() {
    }

    public m1f A(boolean z) {
        f(Integer.MIN_VALUE, z);
        return this;
    }

    public m1f B(boolean z) {
        f(256, z);
        return this;
    }

    public m1f C(boolean z) {
        f(2, z);
        return this;
    }

    @Override // com.oplus.aiunit.vision.ppd
    public void a(int i) throws XMPException {
        if ((i & 256) > 0 && (i & 512) > 0) {
            throw new XMPException("IsStruct and IsArray options are mutually exclusive", 103);
        }
        if ((i & 2) > 0 && (i & 768) > 0) {
            throw new XMPException("Structs and arrays can't have \"value\" options", 103);
        }
    }

    @Override // com.oplus.aiunit.vision.ppd
    public int e() {
        return -2147475470;
    }

    public boolean h() {
        return c(64);
    }

    public boolean i() {
        return c(512);
    }

    public boolean j() {
        return c(4096);
    }

    public boolean k() {
        return c(2048);
    }

    public boolean l() {
        return c(1024);
    }

    public boolean m() {
        return (d() & 768) > 0;
    }

    public boolean n() {
        return c(32);
    }

    public boolean o() {
        return c(Integer.MIN_VALUE);
    }

    public boolean p() {
        return (d() & 768) == 0;
    }

    public boolean q() {
        return c(256);
    }

    public void r(m1f m1fVar) throws XMPException {
        if (m1fVar != null) {
            g(m1fVar.d() | d());
        }
    }

    public m1f s(boolean z) {
        f(512, z);
        return this;
    }

    public m1f t(boolean z) {
        f(4096, z);
        return this;
    }

    public m1f u(boolean z) {
        f(2048, z);
        return this;
    }

    public m1f v(boolean z) {
        f(1024, z);
        return this;
    }

    public m1f w(boolean z) {
        f(64, z);
        return this;
    }

    public m1f x(boolean z) {
        f(16, z);
        return this;
    }

    public m1f y(boolean z) {
        f(128, z);
        return this;
    }

    public m1f z(boolean z) {
        f(32, z);
        return this;
    }

    public m1f(int i) throws XMPException {
        super(i);
    }
}
