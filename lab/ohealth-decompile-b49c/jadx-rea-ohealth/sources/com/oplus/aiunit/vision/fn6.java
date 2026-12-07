package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;

/* loaded from: classes9.dex */
public final class fn6 extends byn {
    public final int[] i = new int[4];

    @Override // com.oplus.aiunit.vision.byn
    public int l(ul1 ul1Var, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iL = ul1Var.l();
        int i = iArr[1];
        for (int i2 = 0; i2 < 4 && i < iL; i2++) {
            sb.append((char) (byn.j(ul1Var, iArr2, i, byn.g) + 48));
            for (int i3 : iArr2) {
                i += i3;
            }
        }
        int i4 = byn.n(ul1Var, i, true, byn.e)[1];
        for (int i5 = 0; i5 < 4 && i4 < iL; i5++) {
            sb.append((char) (byn.j(ul1Var, iArr2, i4, byn.g) + 48));
            for (int i6 : iArr2) {
                i4 += i6;
            }
        }
        return i4;
    }

    @Override // com.oplus.aiunit.vision.byn
    public BarcodeFormat q() {
        return BarcodeFormat.EAN_8;
    }
}
