package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class byn extends zgd {
    public static final int[] d = {1, 1, 1};
    public static final int[] e = {1, 1, 1, 1, 1};
    public static final int[] f = {1, 1, 1, 1, 1, 1};
    public static final int[][] g;
    public static final int[][] h;
    public final StringBuilder a = new StringBuilder(20);
    public final ayn b = new ayn();
    public final gn6 c = new gn6();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        g = iArr;
        int[][] iArr2 = new int[20][];
        h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = g[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            h[i] = iArr4;
        }
    }

    public static boolean i(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return r(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    public static int j(ul1 ul1Var, int[] iArr, int i, int[][] iArr2) throws NotFoundException {
        zgd.f(ul1Var, i, iArr);
        int length = iArr2.length;
        float f2 = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float fE = zgd.e(iArr, iArr2[i3], 0.7f);
            if (fE < f2) {
                i2 = i3;
                f2 = fE;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] n(ul1 ul1Var, int i, boolean z, int[] iArr) throws NotFoundException {
        return o(ul1Var, i, z, iArr, new int[iArr.length]);
    }

    public static int[] o(ul1 ul1Var, int i, boolean z, int[] iArr, int[] iArr2) throws NotFoundException {
        int iL = ul1Var.l();
        int iK = z ? ul1Var.k(i) : ul1Var.j(i);
        int length = iArr.length;
        boolean z2 = z;
        int i2 = 0;
        int i3 = iK;
        while (iK < iL) {
            if (ul1Var.g(iK) != z2) {
                iArr2[i2] = iArr2[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else {
                    if (zgd.e(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i3, iK};
                    }
                    i3 += iArr2[0] + iArr2[1];
                    int i4 = i2 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i2] = 0;
                    i2--;
                }
                iArr2[i2] = 1;
                z2 = !z2;
            }
            iK++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] p(ul1 ul1Var) throws NotFoundException {
        int[] iArr = new int[d.length];
        int[] iArrO = null;
        boolean zN = false;
        int i = 0;
        while (!zN) {
            int[] iArr2 = d;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrO = o(ul1Var, i, false, iArr2, iArr);
            int i2 = iArrO[0];
            int i3 = iArrO[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                zN = ul1Var.n(i4, i2, false);
            }
            i = i3;
        }
        return iArrO;
    }

    public static int r(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int iCharAt = charSequence.charAt(i2) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i += iCharAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int iCharAt2 = charSequence.charAt(i4) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i3 += iCharAt2;
        }
        return (1000 - i3) % 10;
    }

    @Override // com.oplus.aiunit.vision.zgd
    public m2h c(int i, ul1 ul1Var, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return m(i, ul1Var, p(ul1Var), map);
    }

    public boolean h(String str) throws FormatException {
        return i(str);
    }

    public int[] k(ul1 ul1Var, int i) throws NotFoundException {
        return n(ul1Var, i, false, d);
    }

    public abstract int l(ul1 ul1Var, int[] iArr, StringBuilder sb) throws NotFoundException;

    public m2h m(int i, ul1 ul1Var, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int length;
        String strC;
        w2h w2hVar = map == null ? null : (w2h) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        if (w2hVar != null) {
            w2hVar.a(new v2h((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.a;
        sb.setLength(0);
        int iL = l(ul1Var, iArr, sb);
        if (w2hVar != null) {
            w2hVar.a(new v2h(iL, i));
        }
        int[] iArrK = k(ul1Var, iL);
        if (w2hVar != null) {
            w2hVar.a(new v2h((iArrK[0] + iArrK[1]) / 2.0f, i));
        }
        int i2 = iArrK[1];
        int i3 = (i2 - iArrK[0]) + i2;
        if (i3 >= ul1Var.l() || !ul1Var.n(i2, i3, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String string = sb.toString();
        if (string.length() < 8) {
            throw FormatException.getFormatInstance();
        }
        if (!h(string)) {
            throw ChecksumException.getChecksumInstance();
        }
        BarcodeFormat barcodeFormatQ = q();
        float f2 = i;
        m2h m2hVar = new m2h(string, null, new v2h[]{new v2h((iArr[1] + iArr[0]) / 2.0f, f2), new v2h((iArrK[1] + iArrK[0]) / 2.0f, f2)}, barcodeFormatQ);
        try {
            m2h m2hVarA = this.b.a(i, ul1Var, iArrK[1]);
            m2hVar.h(ResultMetadataType.UPC_EAN_EXTENSION, m2hVarA.f());
            m2hVar.g(m2hVarA.d());
            m2hVar.a(m2hVarA.e());
            length = m2hVarA.f().length();
        } catch (ReaderException unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            for (int i4 : iArr2) {
                if (length != i4) {
                }
            }
            throw NotFoundException.getNotFoundInstance();
        }
        if ((barcodeFormatQ == BarcodeFormat.EAN_13 || barcodeFormatQ == BarcodeFormat.UPC_A) && (strC = this.c.c(string)) != null) {
            m2hVar.h(ResultMetadataType.POSSIBLE_COUNTRY, strC);
        }
        m2hVar.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]E" + (barcodeFormatQ == BarcodeFormat.EAN_8 ? 4 : 0));
        return m2hVar;
    }

    public abstract BarcodeFormat q();
}
