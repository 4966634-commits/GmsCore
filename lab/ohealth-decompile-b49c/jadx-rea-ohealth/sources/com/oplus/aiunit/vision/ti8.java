package com.oplus.aiunit.vision;

import java.util.Arrays;

/* loaded from: classes7.dex */
public class ti8 {
    public final float[] a;
    public final int[] b;

    public ti8(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public ti8 a(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            iArr[i] = b(fArr[i]);
        }
        return new ti8(fArr, iArr);
    }

    public final int b(float f) {
        int iBinarySearch = Arrays.binarySearch(this.a, f);
        if (iBinarySearch >= 0) {
            return this.b[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        if (i == 0) {
            return this.b[0];
        }
        int[] iArr = this.b;
        if (i == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.a;
        int i2 = i - 1;
        float f2 = fArr[i2];
        return vb8.c((f - f2) / (fArr[i] - f2), iArr[i2], iArr[i]);
    }

    public int[] c() {
        return this.b;
    }

    public float[] d() {
        return this.a;
    }

    public int e() {
        return this.b.length;
    }

    public void f(ti8 ti8Var, ti8 ti8Var2, float f) {
        if (ti8Var.b.length == ti8Var2.b.length) {
            for (int i = 0; i < ti8Var.b.length; i++) {
                this.a[i] = eac.i(ti8Var.a[i], ti8Var2.a[i], f);
                this.b[i] = vb8.c(f, ti8Var.b[i], ti8Var2.b[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + ti8Var.b.length + " vs " + ti8Var2.b.length + ")");
    }
}
