package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class u7s {
    public static final v6s a;

    static {
        a = (m6s.c() && m6s.d() && !ikr.a()) ? new n8s() : new d8s();
    }

    public static int a(int i) {
        if (i > -12) {
            return -1;
        }
        return i;
    }

    public static boolean c(byte[] bArr, int i, int i2) {
        return a.b(bArr, i, i2);
    }

    public static int d(int i, int i2, int i3) {
        if (i > -12 || i2 > -65 || i3 > -65) {
            return -1;
        }
        return (i ^ (i2 << 8)) ^ (i3 << 16);
    }

    public static int e(byte[] bArr, int i, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            return a(b);
        }
        if (i3 == 1) {
            return h(b, bArr[i]);
        }
        if (i3 == 2) {
            return d(b, bArr[i], bArr[i + 1]);
        }
        throw new AssertionError();
    }

    public static int h(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }
}
