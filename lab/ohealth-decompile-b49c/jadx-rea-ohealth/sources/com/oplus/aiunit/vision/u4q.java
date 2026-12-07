package com.oplus.aiunit.vision;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class u4q extends ic0.c {
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;

    public u4q(byte[] bArr, boolean z) {
        this.a = bArr;
        if (z) {
            u(bArr);
        } else {
            w(bArr);
        }
    }

    public String A() {
        return o3q.y(this.a);
    }

    public boolean B() {
        int i = this.c;
        return (i & 128) == 128 || (i & NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE) == 144 || (i & Opcodes.IF_ICMPNE) == 160 || (i & 176) == 176 || (i & 192) == 192;
    }

    public int q() {
        return this.c;
    }

    public int r() {
        return this.f;
    }

    public int s() {
        return this.g;
    }

    public int t() {
        return this.h;
    }

    public String toString() {
        return "AncsPacket{lenOfPacket=" + this.b + ", cmd=" + this.c + ", titleCmd=" + this.d + ", titleLength=" + this.e + ", contentCmd=" + this.f + ", contentLength=" + this.g + ", type=" + this.h + ", category=" + this.i + ", msgId=" + this.j + ", msgStatus=" + this.k + ", controlCmd=" + this.l + ", imageContent=" + this.m + AbstractJsonLexerKt.END_OBJ;
    }

    public final void u(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            a(byteBufferOrder.get());
            this.b = j(byteBufferOrder.getShort());
            this.c = a(byteBufferOrder.get());
            this.m = a(byteBufferOrder.get());
            this.k = a(byteBufferOrder.get());
        } catch (Exception unused) {
        }
    }

    public int v() {
        return this.i;
    }

    public final void w(byte[] bArr) {
        byte b;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        try {
            a(bArr[0]);
            int iA = a(bArr[1]);
            int iA2 = a(bArr[2]);
            if (iA2 == 1) {
                this.h = iA2;
                this.c = iA2;
                this.i = a(bArr[3]);
                b = bArr[4];
            } else {
                if (iA2 == 160) {
                    this.h = iA2;
                    this.c = iA2;
                    this.i = a(bArr[3]);
                    this.l = a(bArr[4]);
                    return;
                }
                if (iA2 != 4) {
                    if (iA2 == 161) {
                        this.c = 161;
                        this.h = a(bArr[3]);
                        byte[] bArr2 = new byte[4];
                        System.arraycopy(bArr, 4, bArr2, 0, 4);
                        this.j = c(bArr2);
                        int length = bArr.length - 8;
                        byte[] bArr3 = new byte[length];
                        System.arraycopy(bArr, 8, bArr3, 0, length);
                        int i = 0;
                        while (i < length) {
                            byte b2 = bArr3[i];
                            byte[] bArr4 = new byte[2];
                            System.arraycopy(bArr3, i + 1, bArr4, 0, 2);
                            int iK = k(bArr4);
                            i += 2;
                            if (b2 == 2) {
                                this.d = 2;
                                this.e = iK;
                            } else if (b2 == 3) {
                                this.f = 3;
                                this.g = iK;
                            } else {
                                i = length;
                            }
                        }
                        return;
                    }
                    return;
                }
                this.h = iA2;
                this.c = iA2;
                this.i = a(bArr[3]);
                if (iA - 3 >= 4) {
                    byte[] bArr5 = new byte[4];
                    System.arraycopy(bArr, 4, bArr5, 0, 4);
                    this.j = c(bArr5);
                    this.k = a(bArr[8]);
                    return;
                }
                b = bArr[4];
            }
            this.k = a(b);
        } catch (Exception unused) {
        }
    }

    public int x() {
        return this.j;
    }

    public int y() {
        return this.k;
    }

    public int z() {
        return this.l;
    }
}
