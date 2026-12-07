package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class i4 extends k2 {
    public boolean b;
    public int c;

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(5).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put((byte) this.a);
        byteBufferOrder.put((byte) 3);
        byteBufferOrder.put(this.b ? (byte) 1 : (byte) 0);
        byteBufferOrder.putShort((short) this.c);
        return Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position());
    }

    @Override // com.oplus.aiunit.vision.k2
    public int b() {
        return 1;
    }

    public int c() {
        return this.c;
    }

    public boolean d() {
        return this.b;
    }

    public void e(boolean z) {
        this.b = z;
    }

    public void f(int i) {
        this.c = i;
    }

    public String toString() {
        return "ATSleepWakeup{enable=" + this.b + ", wakeupTime=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
