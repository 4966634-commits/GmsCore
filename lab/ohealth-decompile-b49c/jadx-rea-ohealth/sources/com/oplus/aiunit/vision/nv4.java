package com.oplus.aiunit.vision;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.oplus.aiunit.vision.tbo;

/* loaded from: classes9.dex */
public final class nv4 {
    public final int a;
    public final byte[] b;

    public nv4(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    public static nv4[] b(byte[] bArr, tbo tboVar, ErrorCorrectionLevel errorCorrectionLevel) {
        if (bArr.length != tboVar.h()) {
            throw new IllegalArgumentException();
        }
        tbo.b bVarF = tboVar.f(errorCorrectionLevel);
        tbo.a[] aVarArrA = bVarF.a();
        int iA = 0;
        for (tbo.a aVar : aVarArrA) {
            iA += aVar.a();
        }
        nv4[] nv4VarArr = new nv4[iA];
        int i = 0;
        for (tbo.a aVar2 : aVarArrA) {
            int i2 = 0;
            while (i2 < aVar2.a()) {
                int iB = aVar2.b();
                nv4VarArr[i] = new nv4(iB, new byte[bVarF.b() + iB]);
                i2++;
                i++;
            }
        }
        int length = nv4VarArr[0].b.length;
        int i3 = iA - 1;
        while (i3 >= 0 && nv4VarArr[i3].b.length != length) {
            i3--;
        }
        int i4 = i3 + 1;
        int iB2 = length - bVarF.b();
        int i5 = 0;
        for (int i6 = 0; i6 < iB2; i6++) {
            int i7 = 0;
            while (i7 < i) {
                nv4VarArr[i7].b[i6] = bArr[i5];
                i7++;
                i5++;
            }
        }
        int i8 = i4;
        while (i8 < i) {
            nv4VarArr[i8].b[iB2] = bArr[i5];
            i8++;
            i5++;
        }
        int length2 = nv4VarArr[0].b.length;
        while (iB2 < length2) {
            int i9 = 0;
            while (i9 < i) {
                nv4VarArr[i9].b[i9 < i4 ? iB2 : iB2 + 1] = bArr[i5];
                i9++;
                i5++;
            }
            iB2++;
        }
        return nv4VarArr;
    }

    public byte[] a() {
        return this.b;
    }

    public int c() {
        return this.a;
    }
}
