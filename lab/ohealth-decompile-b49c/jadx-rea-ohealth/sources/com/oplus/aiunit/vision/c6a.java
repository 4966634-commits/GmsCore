package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/* loaded from: classes9.dex */
public class c6a implements d6a {
    public final ShortBuffer i;
    public final ByteBuffer j;
    public int k;
    public final boolean l;
    public boolean m = true;
    public boolean n = false;
    public final int o;

    public c6a(boolean z, int i) {
        ByteBuffer byteBufferD = BufferUtils.d(i * 2);
        this.j = byteBufferD;
        this.l = true;
        this.o = z ? 35044 : 35048;
        ShortBuffer shortBufferAsShortBuffer = byteBufferD.asShortBuffer();
        this.i = shortBufferAsShortBuffer;
        shortBufferAsShortBuffer.flip();
        byteBufferD.flip();
        this.k = b();
    }

    @Override // com.oplus.aiunit.vision.d6a
    public ShortBuffer a(boolean z) {
        this.m = z | this.m;
        return this.i;
    }

    public final int b() {
        int iP = ec8.h.p();
        ec8.h.K(34963, iP);
        ec8.h.y(34963, this.j.capacity(), null, this.o);
        ec8.h.K(34963, 0);
        return iP;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void bind() {
        int i = this.k;
        if (i == 0) {
            throw new GdxRuntimeException("IndexBufferObject cannot be used after it has been disposed.");
        }
        ec8.h.K(34963, i);
        if (this.m) {
            this.j.limit(this.i.limit() * 2);
            ec8.h.s(34963, 0, this.j.limit(), this.j);
            this.m = false;
        }
        this.n = true;
    }

    @Override // com.oplus.aiunit.vision.d6a, com.oplus.aiunit.vision.dc6
    public void dispose() {
        bb8 bb8Var = ec8.h;
        bb8Var.K(34963, 0);
        bb8Var.c(this.k);
        this.k = 0;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void e(short[] sArr, int i, int i2) {
        this.m = true;
        this.i.clear();
        this.i.put(sArr, i, i2);
        this.i.flip();
        this.j.position(0);
        this.j.limit(i2 << 1);
        if (this.n) {
            ec8.h.s(34963, 0, this.j.limit(), this.j);
            this.m = false;
        }
    }

    @Override // com.oplus.aiunit.vision.d6a
    public int f() {
        return this.i.capacity();
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void invalidate() {
        this.k = b();
        this.m = true;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public int j() {
        return this.i.limit();
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void unbind() {
        ec8.h.K(34963, 0);
        this.n = false;
    }
}
