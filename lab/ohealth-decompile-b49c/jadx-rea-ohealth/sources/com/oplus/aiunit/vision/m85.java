package com.oplus.aiunit.vision;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.datamatrix.decoder.DecodedBitStreamParser;

/* loaded from: classes9.dex */
public final class m85 {
    public final vqg a = new vqg(xc8.m);

    public final int a(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            int iA = this.a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
            return iA;
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    public o85 b(xl1 xl1Var) throws ChecksumException, FormatException {
        zl1 zl1Var = new zl1(xl1Var);
        ov4[] ov4VarArrB = ov4.b(zl1Var.c(), zl1Var.b());
        int iC = 0;
        for (ov4 ov4Var : ov4VarArrB) {
            iC += ov4Var.c();
        }
        byte[] bArr = new byte[iC];
        int length = ov4VarArrB.length;
        int iA = 0;
        for (int i = 0; i < length; i++) {
            ov4 ov4Var2 = ov4VarArrB[i];
            byte[] bArrA = ov4Var2.a();
            int iC2 = ov4Var2.c();
            iA += a(bArrA, iC2);
            for (int i2 = 0; i2 < iC2; i2++) {
                bArr[(i2 * length) + i] = bArrA[i2];
            }
        }
        o85 o85VarA = DecodedBitStreamParser.a(bArr);
        o85VarA.n(Integer.valueOf(iA));
        return o85VarA;
    }
}
