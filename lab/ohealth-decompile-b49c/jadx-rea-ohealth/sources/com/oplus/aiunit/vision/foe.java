package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class foe {
    public static short a(byte[] bArr, byte[] bArr2, int i) {
        int i2 = i % 8;
        short s = (short) (bArr2[i] & 255);
        return (bArr[i / 8] & joe.a[i2]) != 0 ? (short) (s | 256) : s;
    }

    public static int b(char c) {
        int i = c - 19968;
        return (i < 0 || i >= 7000) ? (7000 > i || i >= 14000) ? a(ioe.a, ioe.b, c - 33968) : a(hoe.a, hoe.b, c - 26968) : a(goe.a, goe.b, i);
    }

    public static boolean c(char c) {
        return (19968 <= c && c <= 40869 && b(c) > 0) || 12295 == c;
    }

    public static String d(char c) {
        return c(c) ? c == 12295 ? "LING" : joe.b[b(c)] : String.valueOf(c);
    }
}
