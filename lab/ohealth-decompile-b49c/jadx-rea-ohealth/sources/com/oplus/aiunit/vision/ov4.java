package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sbo;

/* loaded from: classes9.dex */
public final class ov4 {
    public final int a;
    public final byte[] b;

    public ov4(int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
    }

    public static ov4[] b(byte[] bArr, sbo sboVar) {
        sbo.c cVarD = sboVar.d();
        sbo.b[] bVarArrA = cVarD.a();
        int iA = 0;
        for (sbo.b bVar : bVarArrA) {
            iA += bVar.a();
        }
        ov4[] ov4VarArr = new ov4[iA];
        int i = 0;
        for (sbo.b bVar2 : bVarArrA) {
            int i2 = 0;
            while (i2 < bVar2.a()) {
                int iB = bVar2.b();
                ov4VarArr[i] = new ov4(iB, new byte[cVarD.b() + iB]);
                i2++;
                i++;
            }
        }
        int length = ov4VarArr[0].b.length - cVarD.b();
        int i3 = length - 1;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = 0;
            while (i6 < i) {
                ov4VarArr[i6].b[i5] = bArr[i4];
                i6++;
                i4++;
            }
        }
        boolean z = sboVar.i() == 24;
        int i7 = z ? 8 : i;
        int i8 = 0;
        while (i8 < i7) {
            ov4VarArr[i8].b[i3] = bArr[i4];
            i8++;
            i4++;
        }
        int length2 = ov4VarArr[0].b.length;
        while (length < length2) {
            int i9 = 0;
            while (i9 < i) {
                int i10 = z ? (i9 + 8) % i : i9;
                ov4VarArr[i10].b[(!z || i10 <= 7) ? length : length - 1] = bArr[i4];
                i9++;
                i4++;
            }
            length++;
        }
        if (i4 == bArr.length) {
            return ov4VarArr;
        }
        throw new IllegalArgumentException();
    }

    public byte[] a() {
        return this.b;
    }

    public int c() {
        return this.a;
    }
}
