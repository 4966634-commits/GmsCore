package com.oplus.aiunit.vision;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* loaded from: classes9.dex */
public final class vqg {
    public final xc8 a;

    public vqg(xc8 xc8Var) {
        this.a = xc8Var;
    }

    public int a(int[] iArr, int i) throws ReedSolomonException {
        yc8 yc8Var = new yc8(this.a, iArr);
        int[] iArr2 = new int[i];
        boolean z = true;
        for (int i2 = 0; i2 < i; i2++) {
            xc8 xc8Var = this.a;
            int iC = yc8Var.c(xc8Var.c(xc8Var.d() + i2));
            iArr2[(i - 1) - i2] = iC;
            if (iC != 0) {
                z = false;
            }
        }
        if (z) {
            return 0;
        }
        yc8[] yc8VarArrD = d(this.a.b(i, 1), new yc8(this.a, iArr2), i);
        yc8 yc8Var2 = yc8VarArrD[0];
        yc8 yc8Var3 = yc8VarArrD[1];
        int[] iArrB = b(yc8Var2);
        int[] iArrC = c(yc8Var3, iArrB);
        for (int i3 = 0; i3 < iArrB.length; i3++) {
            int length = (iArr.length - 1) - this.a.i(iArrB[i3]);
            if (length < 0) {
                throw new ReedSolomonException("Bad error location");
            }
            iArr[length] = xc8.a(iArr[length], iArrC[i3]);
        }
        return iArrB.length;
    }

    public final int[] b(yc8 yc8Var) throws ReedSolomonException {
        int iF = yc8Var.f();
        if (iF == 1) {
            return new int[]{yc8Var.d(1)};
        }
        int[] iArr = new int[iF];
        int i = 0;
        for (int i2 = 1; i2 < this.a.f() && i < iF; i2++) {
            if (yc8Var.c(i2) == 0) {
                iArr[i] = this.a.h(i2);
                i++;
            }
        }
        if (i == iF) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    public final int[] c(yc8 yc8Var, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            int iH = this.a.h(iArr[i]);
            int iJ = 1;
            for (int i2 = 0; i2 < length; i2++) {
                if (i != i2) {
                    int iJ2 = this.a.j(iArr[i2], iH);
                    iJ = this.a.j(iJ, (iJ2 & 1) == 0 ? iJ2 | 1 : iJ2 & (-2));
                }
            }
            iArr2[i] = this.a.j(yc8Var.c(iH), this.a.h(iJ));
            if (this.a.d() != 0) {
                iArr2[i] = this.a.j(iArr2[i], iH);
            }
        }
        return iArr2;
    }

    public final yc8[] d(yc8 yc8Var, yc8 yc8Var2, int i) throws ReedSolomonException {
        if (yc8Var.f() < yc8Var2.f()) {
            yc8Var2 = yc8Var;
            yc8Var = yc8Var2;
        }
        yc8 yc8VarG = this.a.g();
        yc8 yc8VarE = this.a.e();
        do {
            yc8 yc8Var3 = yc8Var2;
            yc8Var2 = yc8Var;
            yc8Var = yc8Var3;
            yc8 yc8Var4 = yc8VarE;
            yc8 yc8Var5 = yc8VarG;
            yc8VarG = yc8Var4;
            if (yc8Var.f() * 2 < i) {
                int iD = yc8VarG.d(0);
                if (iD == 0) {
                    throw new ReedSolomonException("sigmaTilde(0) was zero");
                }
                int iH = this.a.h(iD);
                return new yc8[]{yc8VarG.h(iH), yc8Var.h(iH)};
            }
            if (yc8Var.g()) {
                throw new ReedSolomonException("r_{i-1} was zero");
            }
            yc8 yc8VarG2 = this.a.g();
            int iH2 = this.a.h(yc8Var.d(yc8Var.f()));
            while (yc8Var2.f() >= yc8Var.f() && !yc8Var2.g()) {
                int iF = yc8Var2.f() - yc8Var.f();
                int iJ = this.a.j(yc8Var2.d(yc8Var2.f()), iH2);
                yc8VarG2 = yc8VarG2.a(this.a.b(iF, iJ));
                yc8Var2 = yc8Var2.a(yc8Var.j(iF, iJ));
            }
            yc8VarE = yc8VarG2.i(yc8VarG).a(yc8Var5);
        } while (yc8Var2.f() < yc8Var.f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + yc8Var2 + ", rLast: " + yc8Var);
    }
}
