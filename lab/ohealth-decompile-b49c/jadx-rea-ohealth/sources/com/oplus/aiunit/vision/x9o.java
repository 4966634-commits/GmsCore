package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class x9o {
    public static final byte[] a = new byte[1024];
    public static final int[] b = new int[1024];

    public static void a(byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int iMin = Math.min(i3 + 1024, i2) - i3;
            System.arraycopy(a, 0, bArr, i + i3, iMin);
            i3 += iMin;
        }
    }

    public static void b(int[] iArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int iMin = Math.min(i3 + 1024, i2) - i3;
            System.arraycopy(b, 0, iArr, i + i3, iMin);
            i3 += iMin;
        }
    }
}
