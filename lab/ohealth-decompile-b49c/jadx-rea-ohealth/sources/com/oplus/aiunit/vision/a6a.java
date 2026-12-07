package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.BufferUtils;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/* loaded from: classes9.dex */
public class a6a implements d6a {
    public final ShortBuffer i;
    public final ByteBuffer j;
    public final boolean k;

    public a6a(int i) {
        boolean z = i == 0;
        this.k = z;
        ByteBuffer byteBufferG = BufferUtils.g((z ? 1 : i) * 2);
        this.j = byteBufferG;
        ShortBuffer shortBufferAsShortBuffer = byteBufferG.asShortBuffer();
        this.i = shortBufferAsShortBuffer;
        shortBufferAsShortBuffer.flip();
        byteBufferG.flip();
    }

    @Override // com.oplus.aiunit.vision.d6a
    public ShortBuffer a(boolean z) {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void bind() {
    }

    @Override // com.oplus.aiunit.vision.d6a, com.oplus.aiunit.vision.dc6
    public void dispose() {
        BufferUtils.b(this.j);
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void e(short[] sArr, int i, int i2) {
        this.i.clear();
        this.i.put(sArr, i, i2);
        this.i.flip();
        this.j.position(0);
        this.j.limit(i2 << 1);
    }

    @Override // com.oplus.aiunit.vision.d6a
    public int f() {
        if (this.k) {
            return 0;
        }
        return this.i.capacity();
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void invalidate() {
    }

    @Override // com.oplus.aiunit.vision.d6a
    public int j() {
        if (this.k) {
            return 0;
        }
        return this.i.limit();
    }

    @Override // com.oplus.aiunit.vision.d6a
    public void unbind() {
    }
}
