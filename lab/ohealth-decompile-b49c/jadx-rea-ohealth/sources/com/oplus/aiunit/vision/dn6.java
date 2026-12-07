package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.Variant;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public class dn6 {
    public final int a;
    public final dp8 b;
    public final Variant c;
    public final boolean d;
    public final double e;
    public final min f;
    public final min g;
    public final min h;
    public final min i;
    public final min j;
    public final min k = min.c(25.0d, 84.0d);

    public dn6(dp8 dp8Var, Variant variant, boolean z, double d, min minVar, min minVar2, min minVar3, min minVar4, min minVar5) {
        this.a = dp8Var.h();
        this.b = dp8Var;
        this.c = variant;
        this.d = z;
        this.e = d;
        this.f = minVar;
        this.g = minVar2;
        this.h = minVar3;
        this.i = minVar4;
        this.j = minVar5;
    }

    public static double a(dp8 dp8Var, double[] dArr, double[] dArr2) {
        double d = dp8Var.d();
        int i = 0;
        if (dArr2.length == 1) {
            return pib.f(d + dArr2[0]);
        }
        int length = dArr.length;
        while (i <= length - 2) {
            double d2 = dArr[i];
            int i2 = i + 1;
            double d3 = dArr[i2];
            if (d2 < d && d < d3) {
                return pib.f(d + dArr2[i]);
            }
            i = i2;
        }
        return d;
    }
}
