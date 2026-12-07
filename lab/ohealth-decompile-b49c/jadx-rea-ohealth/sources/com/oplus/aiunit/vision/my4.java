package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class my4 implements ylf {
    public static final v2h[] b = new v2h[0];
    public final m85 a = new m85();

    public static xl1 c(xl1 xl1Var) throws NotFoundException {
        int[] iArrK = xl1Var.k();
        int[] iArrF = xl1Var.f();
        if (iArrK == null || iArrF == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iD = d(iArrK, xl1Var);
        int i = iArrK[1];
        int i2 = iArrF[1];
        int i3 = iArrK[0];
        int i4 = ((iArrF[0] - i3) + 1) / iD;
        int i5 = ((i2 - i) + 1) / iD;
        if (i4 <= 0 || i5 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i6 = iD / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        xl1 xl1Var2 = new xl1(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * iD) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (xl1Var.e((i11 * iD) + i8, i10)) {
                    xl1Var2.p(i11, i9);
                }
            }
        }
        return xl1Var2;
    }

    public static int d(int[] iArr, xl1 xl1Var) throws NotFoundException {
        int iL = xl1Var.l();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < iL && xl1Var.e(i, i2)) {
            i++;
        }
        if (i == iL) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i3 = i - iArr[0];
        if (i3 != 0) {
            return i3;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.oplus.aiunit.vision.ylf
    public m2h a(xk1 xk1Var, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        o85 o85VarB;
        v2h[] v2hVarArrB;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            kp5 kp5VarB = new hp5(xk1Var.a()).b();
            o85VarB = this.a.b(kp5VarB.a());
            v2hVarArrB = kp5VarB.b();
        } else {
            o85VarB = this.a.b(c(xk1Var.a()));
            v2hVarArrB = b;
        }
        m2h m2hVar = new m2h(o85VarB.k(), o85VarB.g(), v2hVarArrB, BarcodeFormat.DATA_MATRIX);
        List<byte[]> listA = o85VarB.a();
        if (listA != null) {
            m2hVar.h(ResultMetadataType.BYTE_SEGMENTS, listA);
        }
        String strB = o85VarB.b();
        if (strB != null) {
            m2hVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
        }
        m2hVar.h(ResultMetadataType.ERRORS_CORRECTED, o85VarB.d());
        m2hVar.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]d" + o85VarB.j());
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
