package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;

/* loaded from: classes9.dex */
public final class xxn extends byn {
    public final byn i = new en6();

    public static m2h s(m2h m2hVar) throws FormatException {
        String strF = m2hVar.f();
        if (strF.charAt(0) != '0') {
            throw FormatException.getFormatInstance();
        }
        m2h m2hVar2 = new m2h(strF.substring(1), null, m2hVar.e(), BarcodeFormat.UPC_A);
        if (m2hVar.d() != null) {
            m2hVar2.g(m2hVar.d());
        }
        return m2hVar2;
    }

    @Override // com.oplus.aiunit.vision.zgd, com.oplus.aiunit.vision.ylf
    public m2h a(xk1 xk1Var, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        return s(this.i.a(xk1Var, map));
    }

    @Override // com.oplus.aiunit.vision.zgd, com.oplus.aiunit.vision.ylf
    public m2h b(xk1 xk1Var) throws NotFoundException, FormatException {
        return s(this.i.b(xk1Var));
    }

    @Override // com.oplus.aiunit.vision.byn, com.oplus.aiunit.vision.zgd
    public m2h c(int i, ul1 ul1Var, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return s(this.i.c(i, ul1Var, map));
    }

    @Override // com.oplus.aiunit.vision.byn
    public int l(ul1 ul1Var, int[] iArr, StringBuilder sb) throws NotFoundException {
        return this.i.l(ul1Var, iArr, sb);
    }

    @Override // com.oplus.aiunit.vision.byn
    public m2h m(int i, ul1 ul1Var, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return s(this.i.m(i, ul1Var, iArr, map));
    }

    @Override // com.oplus.aiunit.vision.byn
    public BarcodeFormat q() {
        return BarcodeFormat.UPC_A;
    }
}
