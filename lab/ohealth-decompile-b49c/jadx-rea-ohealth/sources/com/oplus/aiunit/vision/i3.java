package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class i3 extends zpa {
    public h3 b;

    public i3(byte[] bArr) {
        this.b = new h3(bArr);
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        h3 h3Var = this.b;
        if (h3Var == null || h3Var.m() <= 0 || this.b.l() <= 0) {
            return null;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(9).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put((byte) this.b.n());
        byteBufferOrder.putInt(this.b.m());
        byteBufferOrder.putInt(this.b.l());
        return Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position());
    }

    @Override // com.oplus.aiunit.vision.nu9
    public int getCmd() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.mr9
    public String toString() {
        return "ATFlashSetting{flash=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
