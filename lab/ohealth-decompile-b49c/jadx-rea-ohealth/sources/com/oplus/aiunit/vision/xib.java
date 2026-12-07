package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Map;

/* loaded from: classes9.dex */
public final class xib implements ylf {
    public static final v2h[] b = new v2h[0];
    public final j85 a = new j85();

    private static xl1 c(xl1 xl1Var) throws NotFoundException {
        int[] iArrG = xl1Var.g();
        if (iArrG == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i = iArrG[0];
        int i2 = iArrG[1];
        int i3 = iArrG[2];
        int i4 = iArrG[3];
        xl1 xl1Var2 = new xl1(30, 33);
        for (int i5 = 0; i5 < 33; i5++) {
            int iMin = Math.min(((i5 * i4) + (i4 / 2)) / 33, i4 - 1) + i2;
            for (int i6 = 0; i6 < 30; i6++) {
                if (xl1Var.e(Math.min((((i6 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30, i3 - 1) + i, iMin)) {
                    xl1Var2.p(i6, i5);
                }
            }
        }
        return xl1Var2;
    }

    @Override // com.oplus.aiunit.vision.ylf
    public m2h a(xk1 xk1Var, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        o85 o85VarB = this.a.b(c(xk1Var.a()), map);
        m2h m2hVar = new m2h(o85VarB.k(), o85VarB.g(), b, BarcodeFormat.MAXICODE);
        m2hVar.h(ResultMetadataType.ERRORS_CORRECTED, o85VarB.d());
        String strB = o85VarB.b();
        if (strB != null) {
            m2hVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
        }
        return m2hVar;
    }

    @Override // com.oplus.aiunit.vision.ylf
    public m2h b(xk1 xk1Var) throws NotFoundException, ChecksumException, FormatException {
        return a(xk1Var, null);
    }

    @Override // com.oplus.aiunit.vision.ylf
    public void reset() {
    }
}
