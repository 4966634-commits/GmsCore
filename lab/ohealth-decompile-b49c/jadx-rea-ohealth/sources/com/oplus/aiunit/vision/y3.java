package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class y3 extends k2 {
    public boolean b;
    public boolean c;
    public String d;
    public String e;

    public y3(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.a = 19;
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            int iC = o3q.c(byteBufferOrder.get());
            this.b = (iC & 1) == 1;
            this.c = (iC & 2) == 2;
            this.d = String.format("%02d:%02d", Integer.valueOf(o3q.c(byteBufferOrder.get())), Integer.valueOf(o3q.c(byteBufferOrder.get())));
            this.e = String.format("%02d:%02d", Integer.valueOf(o3q.c(byteBufferOrder.get())), Integer.valueOf(o3q.c(byteBufferOrder.get())));
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(20).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put((byte) this.a);
        byteBufferOrder.put((byte) 5);
        boolean z = this.b;
        int i = z;
        if (this.c) {
            i = (z ? 1 : 0) | 2;
        }
        byteBufferOrder.put((byte) i);
        int iB = x6q.b(this.d);
        int iG = x6q.g(this.d);
        byteBufferOrder.put((byte) iB);
        byteBufferOrder.put((byte) iG);
        int iB2 = x6q.b(this.e);
        int iG2 = x6q.g(this.e);
        byteBufferOrder.put((byte) iB2);
        byteBufferOrder.put((byte) iG2);
        return Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position());
    }

    @Override // com.oplus.aiunit.vision.k2
    public int b() {
        return 1;
    }

    public String toString() {
        return "ATNightMode{enable=" + this.b + ", autoState=" + this.c + ", startTime='" + this.d + "', endTime='" + this.e + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
