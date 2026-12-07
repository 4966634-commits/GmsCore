package com.oplus.aiunit.vision;

import java.util.Formatter;

/* loaded from: classes9.dex */
public class ep5 {
    public final iz1 a;
    public final rc3[] b;

    public ep5(iz1 iz1Var) {
        this.a = new iz1(iz1Var);
        this.b = new rc3[(iz1Var.e() - iz1Var.g()) + 1];
    }

    public final iz1 a() {
        return this.a;
    }

    public final rc3 b(int i) {
        return this.b[e(i)];
    }

    public final rc3 c(int i) {
        rc3 rc3Var;
        rc3 rc3Var2;
        rc3 rc3VarB = b(i);
        if (rc3VarB != null) {
            return rc3VarB;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int iE = e(i) - i2;
            if (iE >= 0 && (rc3Var2 = this.b[iE]) != null) {
                return rc3Var2;
            }
            int iE2 = e(i) + i2;
            rc3[] rc3VarArr = this.b;
            if (iE2 < rc3VarArr.length && (rc3Var = rc3VarArr[iE2]) != null) {
                return rc3Var;
            }
        }
        return null;
    }

    public final rc3[] d() {
        return this.b;
    }

    public final int e(int i) {
        return i - this.a.g();
    }

    public final void f(int i, rc3 rc3Var) {
        this.b[e(i)] = rc3Var;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (rc3 rc3Var : this.b) {
                if (rc3Var == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                    i++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(rc3Var.c()), Integer.valueOf(rc3Var.e()));
                    i++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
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
}
