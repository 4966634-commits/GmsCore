package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/* loaded from: classes9.dex */
public class b6a implements d6a {
    public final ShortBuffer i;
    public final ByteBuffer j;
    public final boolean k;
    public int l;
    public final boolean m;
    public boolean n = true;
    public boolean o = false;
    public final int p;
    public final boolean q;

    public b6a(boolean z, int i) {
        boolean z2 = i == 0;
        this.q = z2;
        ByteBuffer byteBufferG = BufferUtils.g((z2 ? 1 : i) * 2);
        this.j = byteBufferG;
        this.m = true;
        ShortBuffer shortBufferAsShortBuffer = byteBufferG.asShortBuffer();
        this.i = shortBufferAsShortBuffer;
        this.k = true;
        shortBufferAsShortBuffer.flip();
        byteBufferG.flip();
        this.l = ec8.h.p();
        this.p = z ? 35044 : 35048;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public ShortBuffer a(boolean z) {
        this.n = z | this.n;
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void bind() {
        int i = this.l;
        if (i == 0) {
            throw new GdxRuntimeException("No buffer allocated!");
        }
        ec8.h.K(34963, i);
        if (this.n) {
            this.j.limit(this.i.limit() * 2);
            ec8.h.y(34963, this.j.limit(), this.j, this.p);
            this.n = false;
        }
        this.o = true;
    }

    @Override // com.oplus.aiunit.vision.d6a, com.oplus.aiunit.vision.dc6
    public void dispose() {
        ec8.h.K(34963, 0);
        ec8.h.c(this.l);
        this.l = 0;
        if (this.k) {
            BufferUtils.b(this.j);
        }
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void e(short[] sArr, int i, int i2) {
        this.n = true;
        this.i.clear();
        this.i.put(sArr, i, i2);
        this.i.flip();
        this.j.position(0);
        this.j.limit(i2 << 1);
        if (this.o) {
            ec8.h.y(34963, this.j.limit(), this.j, this.p);
            this.n = false;
        }
    }

    @Override // com.oplus.aiunit.vision.d6a
    public int f() {
        if (this.q) {
            return 0;
        }
        return this.i.capacity();
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void invalidate() {
        this.l = ec8.h.p();
        this.n = true;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public int j() {
        if (this.q) {
            return 0;
        }
        return this.i.limit();
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void unbind() {
        ec8.h.K(34963, 0);
        this.o = false;
    }
}
