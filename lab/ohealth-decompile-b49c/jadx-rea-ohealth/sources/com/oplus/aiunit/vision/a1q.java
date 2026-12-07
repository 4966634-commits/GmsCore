package com.oplus.aiunit.vision;

import android.util.Base64;
import java.io.UnsupportedEncodingException;

/* loaded from: classes12.dex */
public final class a1q {
    public static int a(int i, int i2, int i3, int i4, int i5, int[] iArr) {
        return ((i ^ i2) + (iArr[(i4 & 3) ^ i5] ^ i3)) ^ (((i3 >>> 5) ^ (i2 << 2)) + ((i2 >>> 3) ^ (i3 << 4)));
    }

    public static final byte[] b(byte[] bArr, String str) {
        try {
            return c(bArr, str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static final byte[] c(byte[] bArr, byte[] bArr2) {
        return bArr.length == 0 ? bArr : g(d(h(bArr, false), h(f(bArr2), false)), true);
    }

    public static int[] d(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i = length - 1;
        if (i >= 1) {
            int iA = iArr[0];
            int i2 = ((52 / length) + 6) * (-1640531527);
            while (i2 != 0) {
                int i3 = (i2 >>> 2) & 3;
                int i4 = i;
                int iA2 = iA;
                while (i4 > 0) {
                    int[] iArr3 = iArr2;
                    iA2 = iArr[i4] - a(i2, iA2, iArr[i4 - 1], i4, i3, iArr3);
                    iArr[i4] = iA2;
                    i4--;
                    iArr2 = iArr3;
                }
                int[] iArr4 = iArr2;
                iA = iArr[0] - a(i2, iA2, iArr[i], i4, i3, iArr4);
                iArr[0] = iA;
                i2 -= -1640531527;
                iArr2 = iArr4;
            }
        }
        return iArr;
    }

    public static final String e(String str, String str2) {
        try {
            byte[] bArrB = b(Base64.decode(str, 0), str2);
            if (bArrB == null) {
                return null;
            }
            return new String(bArrB, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static byte[] f(byte[] bArr) {
        if (bArr.length == 16) {
            return bArr;
        }
        byte[] bArr2 = new byte[16];
        if (bArr.length < 16) {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        return bArr2;
    }

    public static byte[] g(int[] iArr, boolean z) {
        int length = iArr.length << 2;
        if (z) {
            int i = iArr[iArr.length - 1];
            int i2 = length - 4;
            if (i < length - 7 || i > i2) {
                return null;
            }
            length = i;
        }
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            bArr[i3] = (byte) (iArr[i3 >>> 2] >>> ((i3 & 3) << 3));
        }
        return bArr;
    }

    public static int[] h(byte[] bArr, boolean z) {
        int[] iArr;
        int length = (bArr.length & 3) == 0 ? bArr.length >>> 2 : (bArr.length >>> 2) + 1;
        if (z) {
            iArr = new int[length + 1];
            iArr[length] = bArr.length;
        } else {
            iArr = new int[length];
        }
        int length2 = bArr.length;
        for (int i = 0; i < length2; i++) {
            int i2 = i >>> 2;
            iArr[i2] = iArr[i2] | ((bArr[i] & 255) << ((i & 3) << 3));
        }
        return iArr;
    }
}
