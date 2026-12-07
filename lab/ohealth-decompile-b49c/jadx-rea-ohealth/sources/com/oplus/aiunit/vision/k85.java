package com.oplus.aiunit.vision;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.Map;

/* loaded from: classes9.dex */
public final class k85 {
    public final vqg a = new vqg(xc8.l);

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

    public final o85 b(com.google.zxing.qrcode.decoder.a aVar, Map<DecodeHintType, ?> map) throws ChecksumException, FormatException {
        tbo tboVarE = aVar.e();
        ErrorCorrectionLevel errorCorrectionLevelD = aVar.d().d();
        nv4[] nv4VarArrB = nv4.b(aVar.c(), tboVarE, errorCorrectionLevelD);
        int iC = 0;
        for (nv4 nv4Var : nv4VarArrB) {
            iC += nv4Var.c();
        }
        byte[] bArr = new byte[iC];
        int iA = 0;
        int i = 0;
        for (nv4 nv4Var2 : nv4VarArrB) {
            byte[] bArrA = nv4Var2.a();
            int iC2 = nv4Var2.c();
            iA += a(bArrA, iC2);
            int i2 = 0;
            while (i2 < iC2) {
                bArr[i] = bArrA[i2];
                i2++;
                i++;
            }
        }
        o85 o85VarA = d85.a(bArr, tboVarE, errorCorrectionLevelD, map);
        o85VarA.n(Integer.valueOf(iA));
        return o85VarA;
    }

    public o85 c(xl1 xl1Var, Map<DecodeHintType, ?> map) throws ChecksumException, FormatException {
        ChecksumException e;
        com.google.zxing.qrcode.decoder.a aVar = new com.google.zxing.qrcode.decoder.a(xl1Var);
        FormatException formatException = null;
        try {
            return b(aVar, map);
        } catch (ChecksumException e2) {
            e = e2;
            try {
                aVar.f();
                aVar.g(true);
                aVar.e();
                aVar.d();
                aVar.b();
                o85 o85VarB = this.b(aVar, map);
                o85VarB.p(new x4f(true));
                return o85VarB;
            } catch (ChecksumException | FormatException unused) {
                if (formatException != null) {
                    throw formatException;
                }
                throw e;
            }
        } catch (FormatException e3) {
            e = null;
            formatException = e3;
            aVar.f();
            aVar.g(true);
            aVar.e();
            aVar.d();
            aVar.b();
            o85 o85VarB2 = this.b(aVar, map);
            o85VarB2.p(new x4f(true));
            return o85VarB2;
        }
    }
}
