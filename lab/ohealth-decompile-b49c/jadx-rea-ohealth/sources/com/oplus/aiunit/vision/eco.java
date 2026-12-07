package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* loaded from: classes9.dex */
public class eco implements hco {
    public dco i;
    public FloatBuffer j;
    public ByteBuffer k;
    public boolean l;
    public int n;
    public boolean o = false;
    public boolean p = false;
    public int m = ec8.h.p();

    public eco(boolean z, int i, dco dcoVar) {
        ByteBuffer byteBufferG = BufferUtils.g(dcoVar.j * i);
        byteBufferG.limit(0);
        h(byteBufferG, true, dcoVar);
        m(z ? 35044 : 35048);
    }

    @Override // com.oplus.aiunit.vision.hco
    public FloatBuffer a(boolean z) {
        this.o = z | this.o;
        return this.j;
    }

    public final void b() {
        if (this.p) {
            ec8.h.y(34962, this.k.limit(), this.k, this.n);
            this.o = false;
        }
    }

    @Override // com.oplus.aiunit.vision.hco
    public int c() {
        return (this.j.limit() * 4) / this.i.j;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void d(m8i m8iVar, int[] iArr) {
        bb8 bb8Var = ec8.h;
        bb8Var.K(34962, this.m);
        if (this.o) {
            this.k.limit(this.j.limit() * 4);
            bb8Var.y(34962, this.k.limit(), this.k, this.n);
            this.o = false;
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
        this.p = true;
    }

    @Override // com.oplus.aiunit.vision.hco, com.oplus.aiunit.vision.dc6
    public void dispose() {
        bb8 bb8Var = ec8.h;
        bb8Var.K(34962, 0);
        bb8Var.c(this.m);
        this.m = 0;
        if (this.l) {
            BufferUtils.b(this.k);
        }
    }

    @Override // com.oplus.aiunit.vision.hco
    public dco getAttributes() {
        return this.i;
    }

    public void h(Buffer buffer, boolean z, dco dcoVar) {
        ByteBuffer byteBuffer;
        if (this.p) {
            throw new GdxRuntimeException("Cannot change attributes while VBO is bound");
        }
        if (this.l && (byteBuffer = this.k) != null) {
            BufferUtils.b(byteBuffer);
        }
        this.i = dcoVar;
        if (!(buffer instanceof ByteBuffer)) {
            throw new GdxRuntimeException("Only ByteBuffer is currently supported");
        }
        ByteBuffer byteBuffer2 = (ByteBuffer) buffer;
        this.k = byteBuffer2;
        this.l = z;
        int iLimit = byteBuffer2.limit();
        ByteBuffer byteBuffer3 = this.k;
        byteBuffer3.limit(byteBuffer3.capacity());
        this.j = this.k.asFloatBuffer();
        this.k.limit(iLimit);
        this.j.limit(iLimit / 4);
    }

    @Override // com.oplus.aiunit.vision.hco
    public void invalidate() {
        this.m = ec8.h.p();
        this.o = true;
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
        this.p = false;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void l(float[] fArr, int i, int i2) {
        this.o = true;
        BufferUtils.a(fArr, this.k, i2, i);
        this.j.position(0);
        this.j.limit(i2);
        b();
    }

    public void m(int i) {
        if (this.p) {
            throw new GdxRuntimeException("Cannot change usage while VBO is bound");
        }
        this.n = i;
    }
}
