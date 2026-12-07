package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public class u8e {
    public static byte[] a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[(bArr.length - i) - 9];
        wim.a(bArr, 1, bArr2, 0, (bArr.length - i) - 9);
        return bArr2;
    }

    public static byte[] b(byte[] bArr, int i) {
        byte[] bArr2 = new byte[4];
        wim.a(bArr, (bArr.length - i) - 8, bArr2, 0, 4);
        return bArr2;
    }

    public static byte[] c(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        wim.a(bArr, (bArr.length - i) - 4, bArr2, 0, i);
        return bArr2;
    }

    public static byte[] d(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        wim.a(bArr, bArr.length - 4, bArr2, 0, 4);
        return bArr2;
    }

    public static byte[] e(byte[] bArr) {
        return new byte[]{bArr[0]};
    }
}
