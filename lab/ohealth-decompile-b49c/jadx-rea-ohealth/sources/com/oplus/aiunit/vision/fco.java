package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.BufferUtils;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* loaded from: classes9.dex */
public class fco implements hco {
    public final dco i;
    public final FloatBuffer j;
    public final ByteBuffer k;
    public int l;
    public final boolean m;
    public final boolean n;
    public final int o;
    public boolean p = false;
    public boolean q = false;

    public fco(boolean z, int i, dco dcoVar) {
        this.n = z;
        this.i = dcoVar;
        ByteBuffer byteBufferD = BufferUtils.d(dcoVar.j * i);
        this.k = byteBufferD;
        this.m = true;
        this.o = z ? 35044 : 35048;
        FloatBuffer floatBufferAsFloatBuffer = byteBufferD.asFloatBuffer();
        this.j = floatBufferAsFloatBuffer;
        this.l = h();
        floatBufferAsFloatBuffer.flip();
        byteBufferD.flip();
    }

    private void b() {
        if (this.q) {
            ec8.h.s(34962, 0, this.k.limit(), this.k);
            this.p = false;
        }
    }

    private int h() {
        int iP = ec8.h.p();
        ec8.h.K(34962, iP);
        ec8.h.y(34962, this.k.capacity(), null, this.o);
        ec8.h.K(34962, 0);
        return iP;
    }

    @Override // com.oplus.aiunit.vision.hco
    public FloatBuffer a(boolean z) {
        this.p = z | this.p;
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.hco
    public int c() {
        return (this.j.limit() * 4) / this.i.j;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void d(m8i m8iVar, int[] iArr) {
        bb8 bb8Var = ec8.h;
        bb8Var.K(34962, this.l);
        if (this.p) {
            this.k.limit(this.j.limit() * 4);
            bb8Var.y(34962, this.k.limit(), this.k, this.o);
            this.p = false;
        }
        int size = this.i.size();
        if (iArr == null) {
            for (int i = 0; i < size; i++) {
                cco ccoVarF = this.i.f(i);
                int iX = m8iVar.x(ccoVarF.f);
                if (iX >= 0) {
                    m8iVar.r(iX);
                    m8iVar.I(iX, ccoVarF.b, ccoVarF.d, ccoVarF.c, this.i.j, ccoVarF.e);
                }
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                cco ccoVarF2 = this.i.f(i2);
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    m8iVar.r(i3);
                    m8iVar.I(i3, ccoVarF2.b, ccoVarF2.d, ccoVarF2.c, this.i.j, ccoVarF2.e);
                }
            }
        }
        this.q = true;
    }

    @Override // com.oplus.aiunit.vision.hco, com.oplus.aiunit.vision.dc6
    public void dispose() {
        bb8 bb8Var = ec8.h;
        bb8Var.K(34962, 0);
        bb8Var.c(this.l);
        this.l = 0;
    }

    @Override // com.oplus.aiunit.vision.hco
    public dco getAttributes() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void invalidate() {
        this.l = h();
        this.p = true;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void k(m8i m8iVar, int[] iArr) {
        bb8 bb8Var = ec8.h;
        int size = this.i.size();
        if (iArr == null) {
            for (int i = 0; i < size; i++) {
                m8iVar.q(this.i.f(i).f);
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    m8iVar.p(i3);
                }
            }
        }
        bb8Var.K(34962, 0);
        this.q = false;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void l(float[] fArr, int i, int i2) {
        this.p = true;
        if (this.m) {
            BufferUtils.a(fArr, this.k, i2, i);
            this.j.position(0);
            this.j.limit(i2);
        } else {
            this.j.clear();
            this.j.put(fArr, i, i2);
            this.j.flip();
            this.k.position(0);
            this.k.limit(this.j.limit() << 2);
        }
        b();
    }
}
