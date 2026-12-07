package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.apache.commons.codec.CharEncoding;

/* loaded from: classes3.dex */
public final class xsr {
    public static final Charset a = Charset.forName("UTF-8");
    public static final Charset b = Charset.forName(CharEncoding.ISO_8859_1);
    public static final byte[] c;
    public static final ByteBuffer d;
    public static final hor e;

    static {
        byte[] bArr = new byte[0];
        c = bArr;
        d = ByteBuffer.wrap(bArr);
        e = hor.a(bArr, 0, bArr.length, false);
    }

    public static <T> T a(T t) {
        t.getClass();
        return t;
    }

    public static int b(byte[] bArr) {
        int length = bArr.length;
        int iC = c(length, bArr, 0, length);
        if (iC == 0) {
            return 1;
        }
        return iC;
    }

    public static int c(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }
}
