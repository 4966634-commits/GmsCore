package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class min {
    public Map<Integer, Integer> a = new HashMap();
    public dp8 b;
    public double c;
    public double d;

    public min(double d, double d2, dp8 dp8Var) {
        this.c = d;
        this.d = d2;
        this.b = dp8Var;
    }

    public static dp8 a(double d, double d2) {
        dp8 dp8VarA = dp8.a(d, d2, 50.0d);
        double dAbs = Math.abs(dp8VarA.c() - d2);
        for (double d3 = 1.0d; d3 < 50.0d && Math.round(d2) != Math.round(dp8VarA.c()); d3 += 1.0d) {
            dp8 dp8VarA2 = dp8.a(d, d2, 50.0d + d3);
            double dAbs2 = Math.abs(dp8VarA2.c() - d2);
            if (dAbs2 < dAbs) {
                dAbs = dAbs2;
                dp8VarA = dp8VarA2;
            }
            dp8 dp8VarA3 = dp8.a(d, d2, 50.0d - d3);
            double dAbs3 = Math.abs(dp8VarA3.c() - d2);
            if (dAbs3 < dAbs) {
                dAbs = dAbs3;
                dp8VarA = dp8VarA3;
            }
        }
        return dp8VarA;
    }

    public static min b(dp8 dp8Var) {
        return new min(dp8Var.d(), dp8Var.c(), dp8Var);
    }

    public static min c(double d, double d2) {
        return new min(d, d2, a(d, d2));
    }

    public double d() {
        return this.d;
    }

    public dp8 e(double d) {
        return dp8.a(this.c, this.d, d);
    }

    public double f() {
        return this.c;
    }
}
