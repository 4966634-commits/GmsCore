package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class k3 extends k2 {
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;

    public k3(byte[] bArr) {
        this.a = 21;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            int iC = o3q.c(byteBufferOrder.get());
            if ((iC & 3) != 3) {
                if ((iC & 1) == 1) {
                    this.b = false;
                    this.d = true;
                    this.c = false;
                } else if ((iC & 2) == 2) {
                    this.b = false;
                    this.d = false;
                }
                this.f = o3q.c(byteBufferOrder.get());
                this.e = o3q.c(byteBufferOrder.get());
            }
            this.b = true;
            this.d = true;
            this.c = true;
            this.f = o3q.c(byteBufferOrder.get());
            this.e = o3q.c(byteBufferOrder.get());
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.k2
    public int b() {
        return 1;
    }

    public String toString() {
        return "ATHeartRateAlert{enableAll=" + this.b + ", enableMinAlert=" + this.c + ", enableMaxAlert=" + this.d + ", minHeartRate=" + this.e + ", maxHeartRate=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
