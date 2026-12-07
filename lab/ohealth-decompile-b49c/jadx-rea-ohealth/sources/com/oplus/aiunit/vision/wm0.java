package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class wm0 {
    public static final int[] a = {121, 101, 101, 97, 98, 43, 62, 62};
    public static final int[] b = {124, 117, 97};
    public static final int[] c = {60, 100, 98, 116, 99, 101, 99, 112, 114, 116};
    public static final int[] d = {60, 98, 118};
    public static final int[] e = {60, 120, 127};
    public static final int[] f = {63, 121, 116, 104, 101, 112, 97, 124, 126, 115, 120, 125, 116};
    public static final int[] g = {63, 114, 126, 124};

    public static String a() {
        return c(a, b, c, e, f, g);
    }

    public static String b() {
        return c(a, b, c, d, f, g);
    }

    public static String c(int[]... iArr) {
        int length = iArr.length;
        int length2 = 0;
        for (int[] iArr2 : iArr) {
            length2 += iArr2.length;
        }
        byte[] bArr = new byte[length2];
        int length3 = 0;
        for (int i = 0; i < length; i++) {
            System.arraycopy(d(iArr[i]), 0, bArr, length3, iArr[i].length);
            length3 += iArr[i].length;
        }
        return new String(bArr);
    }

    public static byte[] d(int[] iArr) {
        int length = iArr.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (iArr[i] ^ 17);
        }
        return bArr;
    }
}
