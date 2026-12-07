package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class t2 extends zpa {
    public int b;

    public t2(int i) {
        this.b = i;
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(10).order(ByteOrder.BIG_ENDIAN);
            byteBufferOrder.put((byte) getCmd());
            byteBufferOrder.put((byte) this.b);
            return Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.nu9
    public int getCmd() {
        this.a = 250;
        return 250;
    }

    @Override // com.oplus.aiunit.vision.mr9
    public String toString() {
        return "ATDialStatusSetting{status=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
