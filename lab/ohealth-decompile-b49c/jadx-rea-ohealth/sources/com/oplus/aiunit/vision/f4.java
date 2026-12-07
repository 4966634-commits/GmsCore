package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class f4 extends p2 {
    public long e;
    public int f;
    public int g;
    public int h;
    public List i;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        byte[] bArr2 = this.b;
        if (bArr2 == null || bArr2.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            long j = byteBufferOrder.getInt();
            this.e = j;
            this.c = e(j);
            this.f = j(byteBufferOrder.get()) * 5;
            this.g = k(byteBufferOrder.getShort());
            this.h = k(byteBufferOrder.getShort());
            int iPosition = byteBufferOrder.position();
            byte[] bArr3 = this.b;
            int length = bArr3.length - iPosition;
            byte[] bArr4 = new byte[length];
            int i = 0;
            System.arraycopy(bArr3, iPosition, bArr4, 0, length);
            this.i = new ArrayList();
            while (i < length) {
                byte b = bArr4[i];
                int i2 = b & 127;
                if (((b & ByteCompanionObject.MIN_VALUE) >> 7) == 1) {
                    i++;
                    for (int iJ = j(bArr4[i]); iJ > 0; iJ--) {
                        this.i.add(Integer.valueOf(i2));
                    }
                } else {
                    this.i.add(Integer.valueOf(i2));
                }
                i++;
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATSleepData{, utc=" + this.e + ", offset=" + this.f + ", remainCount=" + this.g + ", dataSize=" + this.h + ", sleepStatus=" + g(this.i) + ", cmd=" + this.a + ", measureTime=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
