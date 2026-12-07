package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class yxn {
    public final int[] a = new int[4];
    public final StringBuilder b = new StringBuilder();

    public static Map<ResultMetadataType, Object> c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put((EnumMap) ResultMetadataType.ISSUE_NUMBER, (ResultMetadataType) Integer.valueOf(str));
        return enumMap;
    }

    public final int a(ul1 ul1Var, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iL = ul1Var.l();
        int iK = iArr[1];
        int i = 0;
        for (int i2 = 0; i2 < 2 && iK < iL; i2++) {
            int iJ = byn.j(ul1Var, iArr2, iK, byn.h);
            sb.append((char) ((iJ % 10) + 48));
            for (int i3 : iArr2) {
                iK += i3;
            }
            if (iJ >= 10) {
                i |= 1 << (1 - i2);
            }
            if (i2 != 1) {
                iK = ul1Var.k(ul1Var.j(iK));
            }
        }
        if (sb.length() != 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (Integer.parseInt(sb.toString()) % 4 == i) {
            return iK;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public m2h b(int i, ul1 ul1Var, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.b;
        sb.setLength(0);
        int iA = a(ul1Var, iArr, sb);
        String string = sb.toString();
        Map<ResultMetadataType, Object> mapC = c(string);
        float f = i;
        m2h m2hVar = new m2h(string, null, new v2h[]{new v2h((iArr[0] + iArr[1]) / 2.0f, f), new v2h(iA, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (mapC != null) {
            m2hVar.g(mapC);
        }
        return m2hVar;
    }
}
