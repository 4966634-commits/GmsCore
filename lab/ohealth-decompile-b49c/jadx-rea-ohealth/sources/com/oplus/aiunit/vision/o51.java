package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.io.encoding.Base64;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.EncoderException;

/* loaded from: classes10.dex */
public abstract class o51 implements BinaryEncoder, BinaryDecoder {

    @Deprecated
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final int e;

    public static class a {
        public int a;
        public long b;
        public byte[] c;
        public int d;
        public int e;
        public boolean f;
        public int g;
        public int h;

        public String toString() {
            return "[buffer=" + Arrays.toString(this.c) + " currentLinePos=" + this.g + " eof=" + this.f + " ibitWorkArea=" + this.a + " lbitWorkArea=" + this.b + " modulus=" + this.h + " pos=" + this.d + " readPos=" + this.e + "]";
        }
    }

    public o51(int i, int i2, int i3, int i4) {
        this(i, i2, i3, i4, Base64.padSymbol);
    }

    public int a(a aVar) {
        if (aVar.c != null) {
            return aVar.d - aVar.e;
        }
        return 0;
    }

    public boolean b(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b : bArr) {
            if (this.a == b || h(b)) {
                return true;
            }
        }
        return false;
    }

    public abstract void c(byte[] bArr, int i, int i2, a aVar);

    public abstract void d(byte[] bArr, int i, int i2, a aVar);

    @Override // org.apache.commons.codec.BinaryDecoder
    public byte[] decode(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = new a();
        c(bArr, 0, bArr.length, aVar);
        c(bArr, 0, -1, aVar);
        int i = aVar.d;
        byte[] bArr2 = new byte[i];
        i(bArr2, 0, i, aVar);
        return bArr2;
    }

    public byte[] e(int i, a aVar) {
        byte[] bArr = aVar.c;
        return (bArr == null || bArr.length < aVar.d + i) ? j(aVar) : bArr;
    }

    @Override // org.apache.commons.codec.BinaryEncoder
    public byte[] encode(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = new a();
        d(bArr, 0, bArr.length, aVar);
        d(bArr, 0, -1, aVar);
        int i = aVar.d - aVar.e;
        byte[] bArr2 = new byte[i];
        i(bArr2, 0, i, aVar);
        return bArr2;
    }

    public int f() {
        return 8192;
    }

    public long g(byte[] bArr) {
        long length = bArr.length;
        long j = this.c;
        long j2 = (((length + j) - 1) / j) * this.d;
        int i = this.b;
        return i > 0 ? j2 + ((((i + j2) - 1) / i) * this.e) : j2;
    }

    public abstract boolean h(byte b);

    public int i(byte[] bArr, int i, int i2, a aVar) {
        if (aVar.c == null) {
            return aVar.f ? -1 : 0;
        }
        int iMin = Math.min(a(aVar), i2);
        System.arraycopy(aVar.c, aVar.e, bArr, i, iMin);
        int i3 = aVar.e + iMin;
        aVar.e = i3;
        if (i3 >= aVar.d) {
            aVar.c = null;
        }
        return iMin;
    }

    public final byte[] j(a aVar) {
        byte[] bArr = aVar.c;
        if (bArr == null) {
            aVar.c = new byte[f()];
            aVar.d = 0;
            aVar.e = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            aVar.c = bArr2;
        }
        return aVar.c;
    }

    public o51(int i, int i2, int i3, int i4, byte b) {
        this.c = i;
        this.d = i2;
        this.b = (i3 <= 0 || i4 <= 0) ? 0 : (i3 / i2) * i2;
        this.e = i4;
        this.a = b;
    }

    @Override // org.apache.commons.codec.Decoder
    public Object decode(Object obj) {
        return null;
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        return null;
    }
}
