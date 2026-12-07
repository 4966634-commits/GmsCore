package com.oplus.aiunit.vision;

import java.util.Formatter;

/* loaded from: classes9.dex */
public final class dp5 {
    public final z21 a;
    public final ep5[] b;
    public iz1 c;
    public final int d;

    public dp5(z21 z21Var, iz1 iz1Var) {
        this.a = z21Var;
        int iA = z21Var.a();
        this.d = iA;
        this.c = iz1Var;
        this.b = new ep5[iA + 2];
    }

    public static boolean b(rc3 rc3Var, rc3 rc3Var2) {
        if (rc3Var2 == null || !rc3Var2.g() || rc3Var2.a() != rc3Var.a()) {
            return false;
        }
        rc3Var.i(rc3Var2.c());
        return true;
    }

    public static int c(int i, int i2, rc3 rc3Var) {
        if (rc3Var == null || rc3Var.g()) {
            return i2;
        }
        if (!rc3Var.h(i)) {
            return i2 + 1;
        }
        rc3Var.i(i);
        return 0;
    }

    public final void a(ep5 ep5Var) {
        if (ep5Var != null) {
            ((fp5) ep5Var).g(this.a);
        }
    }

    public final int d() {
        int iF = f();
        if (iF == 0) {
            return 0;
        }
        for (int i = 1; i < this.d + 1; i++) {
            rc3[] rc3VarArrD = this.b[i].d();
            for (int i2 = 0; i2 < rc3VarArrD.length; i2++) {
                rc3 rc3Var = rc3VarArrD[i2];
                if (rc3Var != null && !rc3Var.g()) {
                    e(i, i2, rc3VarArrD);
                }
            }
        }
        return iF;
    }

    public final void e(int i, int i2, rc3[] rc3VarArr) {
        rc3 rc3Var = rc3VarArr[i2];
        rc3[] rc3VarArrD = this.b[i - 1].d();
        ep5 ep5Var = this.b[i + 1];
        rc3[] rc3VarArrD2 = ep5Var != null ? ep5Var.d() : rc3VarArrD;
        rc3[] rc3VarArr2 = new rc3[14];
        rc3VarArr2[2] = rc3VarArrD[i2];
        rc3VarArr2[3] = rc3VarArrD2[i2];
        if (i2 > 0) {
            int i3 = i2 - 1;
            rc3VarArr2[0] = rc3VarArr[i3];
            rc3VarArr2[4] = rc3VarArrD[i3];
            rc3VarArr2[5] = rc3VarArrD2[i3];
        }
        if (i2 > 1) {
            int i4 = i2 - 2;
            rc3VarArr2[8] = rc3VarArr[i4];
            rc3VarArr2[10] = rc3VarArrD[i4];
            rc3VarArr2[11] = rc3VarArrD2[i4];
        }
        if (i2 < rc3VarArr.length - 1) {
            int i5 = i2 + 1;
            rc3VarArr2[1] = rc3VarArr[i5];
            rc3VarArr2[6] = rc3VarArrD[i5];
            rc3VarArr2[7] = rc3VarArrD2[i5];
        }
        if (i2 < rc3VarArr.length - 2) {
            int i6 = i2 + 2;
            rc3VarArr2[9] = rc3VarArr[i6];
            rc3VarArr2[12] = rc3VarArrD[i6];
            rc3VarArr2[13] = rc3VarArrD2[i6];
        }
        for (int i7 = 0; i7 < 14 && !b(rc3Var, rc3VarArr2[i7]); i7++) {
        }
    }

    public final int f() {
        g();
        return h() + i();
    }

    public final void g() {
        ep5[] ep5VarArr = this.b;
        ep5 ep5Var = ep5VarArr[0];
        if (ep5Var == null || ep5VarArr[this.d + 1] == null) {
            return;
        }
        rc3[] rc3VarArrD = ep5Var.d();
        rc3[] rc3VarArrD2 = this.b[this.d + 1].d();
        for (int i = 0; i < rc3VarArrD.length; i++) {
            rc3 rc3Var = rc3VarArrD[i];
            if (rc3Var != null && rc3VarArrD2[i] != null && rc3Var.c() == rc3VarArrD2[i].c()) {
                for (int i2 = 1; i2 <= this.d; i2++) {
                    rc3 rc3Var2 = this.b[i2].d()[i];
                    if (rc3Var2 != null) {
                        rc3Var2.i(rc3VarArrD[i].c());
                        if (!rc3Var2.g()) {
                            this.b[i2].d()[i] = null;
                        }
                    }
                }
            }
        }
    }

    public final int h() {
        ep5 ep5Var = this.b[0];
        if (ep5Var == null) {
            return 0;
        }
        rc3[] rc3VarArrD = ep5Var.d();
        int i = 0;
        for (int i2 = 0; i2 < rc3VarArrD.length; i2++) {
            rc3 rc3Var = rc3VarArrD[i2];
            if (rc3Var != null) {
                int iC = rc3Var.c();
                int iC2 = 0;
                for (int i3 = 1; i3 < this.d + 1 && iC2 < 2; i3++) {
                    rc3 rc3Var2 = this.b[i3].d()[i2];
                    if (rc3Var2 != null) {
                        iC2 = c(iC, iC2, rc3Var2);
                        if (!rc3Var2.g()) {
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    public final int i() {
        ep5[] ep5VarArr = this.b;
        int i = this.d;
        if (ep5VarArr[i + 1] == null) {
            return 0;
        }
        rc3[] rc3VarArrD = ep5VarArr[i + 1].d();
        int i2 = 0;
        for (int i3 = 0; i3 < rc3VarArrD.length; i3++) {
            rc3 rc3Var = rc3VarArrD[i3];
            if (rc3Var != null) {
                int iC = rc3Var.c();
                int iC2 = 0;
                for (int i4 = this.d + 1; i4 > 0 && iC2 < 2; i4--) {
                    rc3 rc3Var2 = this.b[i4].d()[i3];
                    if (rc3Var2 != null) {
                        iC2 = c(iC, iC2, rc3Var2);
                        if (!rc3Var2.g()) {
                            i2++;
                        }
                    }
                }
            }
        }
        return i2;
    }

    public int j() {
        return this.d;
    }

    public int k() {
        return this.a.b();
    }

    public int l() {
        return this.a.c();
    }

    public iz1 m() {
        return this.c;
    }

    public ep5 n(int i) {
        return this.b[i];
    }

    public ep5[] o() {
        a(this.b[0]);
        a(this.b[this.d + 1]);
        int i = 928;
        while (true) {
            int iD = d();
            if (iD <= 0 || iD >= i) {
                break;
            }
            i = iD;
        }
        return this.b;
    }

    public void p(iz1 iz1Var) {
        this.c = iz1Var;
    }

    public void q(int i, ep5 ep5Var) {
        this.b[i] = ep5Var;
    }

    public String toString() {
        ep5[] ep5VarArr = this.b;
        ep5 ep5Var = ep5VarArr[0];
        if (ep5Var == null) {
            ep5Var = ep5VarArr[this.d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < ep5Var.d().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.d + 2; i2++) {
                    ep5 ep5Var2 = this.b[i2];
                    if (ep5Var2 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        rc3 rc3Var = ep5Var2.d()[i];
                        if (rc3Var == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(rc3Var.c()), Integer.valueOf(rc3Var.e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        formatter.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }
}
