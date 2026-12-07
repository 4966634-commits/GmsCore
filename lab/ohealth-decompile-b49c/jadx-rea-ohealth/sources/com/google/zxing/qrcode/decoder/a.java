package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.oplus.aiunit.vision.q48;
import com.oplus.aiunit.vision.tbo;
import com.oplus.aiunit.vision.xl1;

/* loaded from: classes9.dex */
public final class a {
    public final xl1 a;
    public tbo b;
    public q48 c;
    public boolean d;

    public a(xl1 xl1Var) throws FormatException {
        int i = xl1Var.i();
        if (i < 21 || (i & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.a = xl1Var;
    }

    public final int a(int i, int i2, int i3) {
        boolean z = this.d;
        xl1 xl1Var = this.a;
        return z ? xl1Var.e(i2, i) : xl1Var.e(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    public void b() {
        int i = 0;
        while (i < this.a.l()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.a.i(); i3++) {
                if (this.a.e(i, i3) != this.a.e(i3, i)) {
                    this.a.d(i3, i);
                    this.a.d(i, i3);
                }
            }
            i = i2;
        }
    }

    public byte[] c() throws FormatException {
        q48 q48VarD = d();
        tbo tboVarE = e();
        DataMask dataMask = DataMask.values()[q48VarD.c()];
        int i = this.a.i();
        dataMask.unmaskBitMatrix(this.a, i);
        xl1 xl1VarA = tboVarE.a();
        byte[] bArr = new byte[tboVarE.h()];
        int i2 = i - 1;
        boolean z = true;
        int i3 = i2;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i3 > 0) {
            if (i3 == 6) {
                i3--;
            }
            for (int i7 = 0; i7 < i; i7++) {
                int i8 = z ? i2 - i7 : i7;
                for (int i9 = 0; i9 < 2; i9++) {
                    int i10 = i3 - i9;
                    if (!xl1VarA.e(i10, i8)) {
                        i5++;
                        i6 <<= 1;
                        if (this.a.e(i10, i8)) {
                            i6 |= 1;
                        }
                        if (i5 == 8) {
                            bArr[i4] = (byte) i6;
                            i4++;
                            i5 = 0;
                            i6 = 0;
                        }
                    }
                }
            }
            z = !z;
            i3 -= 2;
        }
        if (i4 == tboVarE.h()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    public q48 d() throws FormatException {
        q48 q48Var = this.c;
        if (q48Var != null) {
            return q48Var;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i = 0; i < 6; i++) {
            iA2 = a(i, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i2 = 5; i2 >= 0; i2--) {
            iA3 = a(8, i2, iA3);
        }
        int i3 = this.a.i();
        int i4 = i3 - 7;
        for (int i5 = i3 - 1; i5 >= i4; i5--) {
            iA = a(8, i5, iA);
        }
        for (int i6 = i3 - 8; i6 < i3; i6++) {
            iA = a(i6, 8, iA);
        }
        q48 q48VarA = q48.a(iA3, iA);
        this.c = q48VarA;
        if (q48VarA != null) {
            return q48VarA;
        }
        throw FormatException.getFormatInstance();
    }

    public tbo e() throws FormatException {
        tbo tboVar = this.b;
        if (tboVar != null) {
            return tboVar;
        }
        int i = this.a.i();
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return tbo.i(i2);
        }
        int i3 = i - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i4 = 5; i4 >= 0; i4--) {
            for (int i5 = i - 9; i5 >= i3; i5--) {
                iA2 = a(i5, i4, iA2);
            }
        }
        tbo tboVarC = tbo.c(iA2);
        if (tboVarC != null && tboVarC.e() == i) {
            this.b = tboVarC;
            return tboVarC;
        }
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                iA = a(i6, i7, iA);
            }
        }
        tbo tboVarC2 = tbo.c(iA);
        if (tboVarC2 == null || tboVarC2.e() != i) {
            throw FormatException.getFormatInstance();
        }
        this.b = tboVarC2;
        return tboVarC2;
    }

    public void f() {
        if (this.c == null) {
            return;
        }
        DataMask.values()[this.c.c()].unmaskBitMatrix(this.a, this.a.i());
    }

    public void g(boolean z) {
        this.b = null;
        this.c = null;
        this.d = z;
    }
}
