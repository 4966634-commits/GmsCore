package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Map;

/* loaded from: classes9.dex */
public final class hx9 extends zgd {
    public static final int[] b = {6, 8, 10, 12, 14};
    public static final int[] c = {1, 1, 1, 1};
    public static final int[][] d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};
    public static final int[][] e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};
    public int a = -1;

    public static int h(int[] iArr) throws NotFoundException {
        int length = e.length;
        float f = 0.38f;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            float fE = zgd.e(iArr, e[i2], 0.5f);
            if (fE < f) {
                i = i2;
                f = fE;
            } else if (fE == f) {
                i = -1;
            }
        }
        if (i >= 0) {
            return i % 10;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static void j(ul1 ul1Var, int i, int i2, StringBuilder sb) throws NotFoundException {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i < i2) {
            zgd.f(ul1Var, i, iArr);
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = i3 * 2;
                iArr2[i3] = iArr[i4];
                iArr3[i3] = iArr[i4 + 1];
            }
            sb.append((char) (h(iArr2) + 48));
            sb.append((char) (h(iArr3) + 48));
            for (int i5 = 0; i5 < 10; i5++) {
                i += iArr[i5];
            }
        }
    }

    public static int[] l(ul1 ul1Var, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iL = ul1Var.l();
        int i2 = i;
        boolean z = false;
        int i3 = 0;
        while (i < iL) {
            if (ul1Var.g(i) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 != length - 1) {
                    i3++;
                } else {
                    if (zgd.e(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i2, i};
                    }
                    i2 += iArr2[0] + iArr2[1];
                    int i4 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i3] = 0;
                    i3--;
                }
                iArr2[i3] = 1;
                z = !z;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int m(ul1 ul1Var) throws NotFoundException {
        int iL = ul1Var.l();
        int iJ = ul1Var.j(0);
        if (iJ != iL) {
            return iJ;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.oplus.aiunit.vision.zgd
    public m2h c(int i, ul1 ul1Var, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        boolean z;
        int[] iArrK = k(ul1Var);
        int[] iArrI = i(ul1Var);
        StringBuilder sb = new StringBuilder(20);
        j(ul1Var, iArrK[1], iArrI[0], sb);
        String string = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = b;
        }
        int length = string.length();
        int length2 = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length2) {
                z = false;
                break;
            }
            int i4 = iArr[i2];
            if (length == i4) {
                z = true;
                break;
            }
            if (i4 > i3) {
                i3 = i4;
            }
            i2++;
        }
        if (!z && length > i3) {
            z = true;
        }
        if (!z) {
            throw FormatException.getFormatInstance();
        }
        float f = i;
        m2h m2hVar = new m2h(string, null, new v2h[]{new v2h(iArrK[1], f), new v2h(iArrI[0], f)}, BarcodeFormat.ITF);
        m2hVar.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]I0");
        return m2hVar;
    }

    public final int[] i(ul1 ul1Var) throws NotFoundException {
        int[] iArrL;
        ul1Var.p();
        try {
            int iM = m(ul1Var);
            try {
                iArrL = l(ul1Var, iM, d[0]);
            } catch (NotFoundException unused) {
                iArrL = l(ul1Var, iM, d[1]);
            }
            n(ul1Var, iArrL[0]);
            int i = iArrL[0];
            iArrL[0] = ul1Var.l() - iArrL[1];
            iArrL[1] = ul1Var.l() - i;
            return iArrL;
        } finally {
            ul1Var.p();
        }
    }

    public final int[] k(ul1 ul1Var) throws NotFoundException {
        int[] iArrL = l(ul1Var, m(ul1Var), c);
        int i = iArrL[1];
        int i2 = iArrL[0];
        this.a = (i - i2) / 4;
        n(ul1Var, i2);
        return iArrL;
    }

    public final void n(ul1 ul1Var, int i) throws NotFoundException {
        int iMin = Math.min(this.a * 10, i);
        for (int i2 = i - 1; iMin > 0 && i2 >= 0 && !ul1Var.g(i2); i2--) {
            iMin--;
        }
        if (iMin != 0) {
            throw NotFoundException.getNotFoundInstance();
        }
    }
}
