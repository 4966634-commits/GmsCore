package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.BufferUtils;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* loaded from: classes9.dex */
public class bco implements hco {
    public final dco i;
    public final FloatBuffer j;
    public final ByteBuffer k;
    public boolean l = false;

    public bco(int i, dco dcoVar) {
        this.i = dcoVar;
        ByteBuffer byteBufferG = BufferUtils.g(dcoVar.j * i);
        this.k = byteBufferG;
        FloatBuffer floatBufferAsFloatBuffer = byteBufferG.asFloatBuffer();
        this.j = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.flip();
        byteBufferG.flip();
    }

    @Override // com.oplus.aiunit.vision.hco
    public FloatBuffer a(boolean z) {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.hco
    public int c() {
        return (this.j.limit() * 4) / this.i.j;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void d(m8i m8iVar, int[] iArr) {
        int size = this.i.size();
        this.k.limit(this.j.limit() * 4);
        if (iArr == null) {
            for (int i = 0; i < size; i++) {
                cco ccoVarF = this.i.f(i);
                int iX = m8iVar.x(ccoVarF.f);
                if (iX >= 0) {
                    m8iVar.r(iX);
                    if (ccoVarF.d == 5126) {
                        this.j.position(ccoVarF.e / 4);
                        m8iVar.J(iX, ccoVarF.b, ccoVarF.d, ccoVarF.c, this.i.j, this.j);
                    } else {
                        this.k.position(ccoVarF.e);
                        m8iVar.J(iX, ccoVarF.b, ccoVarF.d, ccoVarF.c, this.i.j, this.k);
                    }
                }
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                cco ccoVarF2 = this.i.f(i2);
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    m8iVar.r(i3);
                    if (ccoVarF2.d == 5126) {
                        this.j.position(ccoVarF2.e / 4);
                        m8iVar.J(i3, ccoVarF2.b, ccoVarF2.d, ccoVarF2.c, this.i.j, this.j);
                    } else {
                        this.k.position(ccoVarF2.e);
                        m8iVar.J(i3, ccoVarF2.b, ccoVarF2.d, ccoVarF2.c, this.i.j, this.k);
                    }
                }
            }
        }
        this.l = true;
    }

    @Override // com.oplus.aiunit.vision.hco, com.oplus.aiunit.vision.dc6
    public void dispose() {
        BufferUtils.b(this.k);
    }

    @Override // com.oplus.aiunit.vision.hco
    public dco getAttributes() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void invalidate() {
    }

    @Override // com.oplus.aiunit.vision.hco
    public void k(m8i m8iVar, int[] iArr) {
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
        this.l = false;
    }

    @Override // com.oplus.aiunit.vision.hco
    public void l(float[] fArr, int i, int i2) {
        BufferUtils.a(fArr, this.k, i2, i);
        this.j.position(0);
        this.j.limit(i2);
    }
}
