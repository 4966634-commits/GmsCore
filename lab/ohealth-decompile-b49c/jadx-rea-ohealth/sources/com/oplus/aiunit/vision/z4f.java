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
public class z4f implements ylf {
    public static final v2h[] b = new v2h[0];
    public final k85 a = new k85();

    private static xl1 c(xl1 xl1Var) throws NotFoundException {
        int[] iArrK = xl1Var.k();
        int[] iArrF = xl1Var.f();
        if (iArrK == null || iArrF == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float fD = d(iArrK, xl1Var);
        int i = iArrK[1];
        int i2 = iArrF[1];
        int i3 = iArrK[0];
        int i4 = iArrF[0];
        if (i3 >= i4 || i >= i2) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = i2 - i;
        if (i5 != i4 - i3 && (i4 = i3 + i5) >= xl1Var.l()) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iRound = Math.round(((i4 - i3) + 1) / fD);
        int iRound2 = Math.round((i5 + 1) / fD);
        if (iRound <= 0 || iRound2 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (iRound2 != iRound) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i6 = (int) (fD / 2.0f);
        int i7 = i + i6;
        int i8 = i3 + i6;
        int i9 = (((int) ((iRound - 1) * fD)) + i8) - i4;
        if (i9 > 0) {
            if (i9 > i6) {
                throw NotFoundException.getNotFoundInstance();
            }
            i8 -= i9;
        }
        int i10 = (((int) ((iRound2 - 1) * fD)) + i7) - i2;
        if (i10 > 0) {
            if (i10 > i6) {
                throw NotFoundException.getNotFoundInstance();
            }
            i7 -= i10;
        }
        xl1 xl1Var2 = new xl1(iRound, iRound2);
        for (int i11 = 0; i11 < iRound2; i11++) {
            int i12 = ((int) (i11 * fD)) + i7;
            for (int i13 = 0; i13 < iRound; i13++) {
                if (xl1Var.e(((int) (i13 * fD)) + i8, i12)) {
                    xl1Var2.p(i13, i11);
                }
            }
        }
        return xl1Var2;
    }

    public static float d(int[] iArr, xl1 xl1Var) throws NotFoundException {
        int i = xl1Var.i();
        int iL = xl1Var.l();
        int i2 = iArr[0];
        boolean z = true;
        int i3 = iArr[1];
        int i4 = 0;
        while (i2 < iL && i3 < i) {
            if (z != xl1Var.e(i2, i3)) {
                i4++;
                if (i4 == 5) {
                    break;
                }
                z = !z;
            }
            i2++;
            i3++;
        }
        if (i2 == iL || i3 == i) {
            throw NotFoundException.getNotFoundInstance();
        }
        return (i2 - iArr[0]) / 7.0f;
    }

    @Override // com.oplus.aiunit.vision.ylf
    public final m2h a(xk1 xk1Var, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        o85 o85VarC;
        v2h[] v2hVarArrB;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            kp5 kp5VarE = new jp5(xk1Var.a()).e(map);
            o85VarC = this.a.c(kp5VarE.a(), map);
            v2hVarArrB = kp5VarE.b();
        } else {
            o85VarC = this.a.c(c(xk1Var.a()), map);
            v2hVarArrB = b;
        }
        if (o85VarC.f() instanceof x4f) {
            ((x4f) o85VarC.f()).a(v2hVarArrB);
        }
        m2h m2hVar = new m2h(o85VarC.k(), o85VarC.g(), v2hVarArrB, BarcodeFormat.QR_CODE);
        List<byte[]> listA = o85VarC.a();
        if (listA != null) {
            m2hVar.h(ResultMetadataType.BYTE_SEGMENTS, listA);
        }
        String strB = o85VarC.b();
        if (strB != null) {
            m2hVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
        }
        if (o85VarC.l()) {
            m2hVar.h(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(o85VarC.i()));
            m2hVar.h(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(o85VarC.h()));
        }
        m2hVar.h(ResultMetadataType.ERRORS_CORRECTED, o85VarC.d());
        m2hVar.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]Q" + o85VarC.j());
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
