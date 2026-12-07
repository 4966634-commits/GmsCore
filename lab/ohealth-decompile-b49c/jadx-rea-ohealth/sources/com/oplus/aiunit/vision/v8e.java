package com.oplus.aiunit.vision;

/* loaded from: classes8.dex */
public class v8e {
    public static byte[] a(byte[] bArr, int i) {
        byte[] bArr2 = new byte[(bArr.length - i) - 9];
        vim.a(bArr, 1, bArr2, 0, (bArr.length - i) - 9);
        return bArr2;
    }

    public static byte[] b(byte[] bArr, int i) {
        byte[] bArr2 = new byte[4];
        vim.a(bArr, (bArr.length - i) - 8, bArr2, 0, 4);
        return bArr2;
    }

    public static byte[] c(byte[] bArr, int i) {
        byte[] bArr2 = new byte[i];
        vim.a(bArr, (bArr.length - i) - 4, bArr2, 0, i);
        return bArr2;
    }

    public static byte[] d(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        vim.a(bArr, bArr.length - 4, bArr2, 0, 4);
        return bArr2;
    }

    public static byte[] e(byte[] bArr) {
        return new byte[]{bArr[0]};
    }
}
