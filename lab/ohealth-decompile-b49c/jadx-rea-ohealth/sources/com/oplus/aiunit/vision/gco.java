package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.BufferUtils;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* loaded from: classes9.dex */
public class gco implements hco {
    public static final IntBuffer t = BufferUtils.f(1);
    public final dco i;
    public final FloatBuffer j;
    public final ByteBuffer k;
    public final boolean l;
    public int m;
    public final boolean n;
    public final int o;
    public boolean p = false;
    public boolean q = false;
    public int r = -1;
    public gda s = new gda();

    public gco(boolean z, int i, dco dcoVar) {
        this.n = z;
        this.i = dcoVar;
        ByteBuffer byteBufferG = BufferUtils.g(dcoVar.j * i);
        this.k = byteBufferG;
        FloatBuffer floatBufferAsFloatBuffer = byteBufferG.asFloatBuffer();
        this.j = floatBufferAsFloatBuffer;
        this.l = true;
        floatBufferAsFloatBuffer.flip();
        byteBufferG.flip();
        this.m = ec8.h.p();
        this.o = z ? 35044 : 35048;
        n();
    }

    private void m() {
        if (this.q) {
            ec8.h.K(34962, this.m);
            ec8.h.y(34962, this.k.limit(), this.k, this.o);
            this.p = false;
        }
    }

    @Override // com.oplus.aiunit.vision.hco
    public FloatBuffer a(boolean z) {
        this.p = z | this.p;
        return this.j;
    }

    public final void b(m8i m8iVar, int[] iArr) {
        m8i m8iVar2;
        int i = 0;
        boolean z = this.s.b != 0;
        int size = this.i.size();
        if (z) {
            if (iArr == null) {
                for (int i2 = 0; z && i2 < size; i2++) {
                    z = m8iVar.x(this.i.f(i2).f) == this.s.f(i2);
                }
            } else {
                z = iArr.length == this.s.b;
                for (int i3 = 0; z && i3 < size; i3++) {
                    z = iArr[i3] == this.s.f(i3);
                }
            }
        }
        if (z) {
            return;
        }
        ec8.g.K(34962, this.m);
        p(m8iVar);
        this.s.d();
        while (i < size) {
            cco ccoVarF = this.i.f(i);
            if (iArr == null) {
                this.s.a(m8iVar.x(ccoVarF.f));
            } else {
                this.s.a(iArr[i]);
            }
            int iF = this.s.f(i);
            if (iF < 0) {
                m8iVar2 = m8iVar;
            } else {
                m8iVar.r(iF);
                m8iVar2 = m8iVar;
                m8iVar2.I(iF, ccoVarF.b, ccoVarF.d, ccoVarF.c, this.i.j, ccoVarF.e);
            }
            i++;
            m8iVar = m8iVar2;
        }
    }

    @Override // com.oplus.aiunit.vision.hco
    public int c() {
        return (this.j.limit() * 4) / this.i.j;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void d(m8i m8iVar, int[] iArr) {
        cb8 cb8Var = ec8.i;
        cb8Var.e(this.r);
        b(m8iVar, iArr);
        h(cb8Var);
        this.q = true;
    }

    @Override // com.oplus.aiunit.vision.hco, com.oplus.aiunit.vision.dc6
    public void dispose() {
        cb8 cb8Var = ec8.i;
        cb8Var.K(34962, 0);
        cb8Var.c(this.m);
        this.m = 0;
        if (this.l) {
            BufferUtils.b(this.k);
        }
        o();
    }

    @Override // com.oplus.aiunit.vision.hco
    public dco getAttributes() {
        return this.i;
    }

    public final void h(bb8 bb8Var) {
        if (this.p) {
            bb8Var.K(34962, this.m);
            this.k.limit(this.j.limit() * 4);
            bb8Var.y(34962, this.k.limit(), this.k, this.o);
            this.p = false;
        }
    }

    @Override // com.oplus.aiunit.vision.hco
    public void invalidate() {
        this.m = ec8.i.p();
        n();
        this.p = true;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void k(m8i m8iVar, int[] iArr) {
        ec8.i.e(0);
        this.q = false;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void l(float[] fArr, int i, int i2) {
        this.p = true;
        BufferUtils.a(fArr, this.k, i2, i);
        this.j.position(0);
        this.j.limit(i2);
        m();
    }

    public final void n() {
        IntBuffer intBuffer = t;
        intBuffer.clear();
        ec8.i.x(1, intBuffer);
        this.r = intBuffer.get();
    }

    public final void o() {
        if (this.r != -1) {
            IntBuffer intBuffer = t;
            intBuffer.clear();
            intBuffer.put(this.r);
            intBuffer.flip();
            ec8.i.F(1, intBuffer);
            this.r = -1;
        }
    }

    public final void p(m8i m8iVar) {
        if (this.s.b == 0) {
            return;
        }
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            int iF = this.s.f(i);
            if (iF >= 0) {
                m8iVar.p(iF);
            }
        }
    }
}
