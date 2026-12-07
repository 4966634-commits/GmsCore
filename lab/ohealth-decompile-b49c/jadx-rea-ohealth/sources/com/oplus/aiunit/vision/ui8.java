package com.oplus.aiunit.vision;

import java.util.Arrays;

/* loaded from: classes9.dex */
public class ui8 {
    public final float[] a;
    public final int[] b;

    public ui8(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public final void a(ui8 ui8Var) {
        int i = 0;
        while (true) {
            int[] iArr = ui8Var.b;
            if (i >= iArr.length) {
                return;
            }
            this.a[i] = ui8Var.a[i];
            this.b[i] = iArr[i];
            i++;
        }
    }

    public ui8 b(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            iArr[i] = c(fArr[i]);
        }
        return new ui8(fArr, iArr);
    }

    public final int c(float f) {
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
        return wb8.c((f - f2) / (fArr[i] - f2), iArr[i2], iArr[i]);
    }

    public int[] d() {
        return this.b;
    }

    public float[] e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ui8 ui8Var = (ui8) obj;
            if (Arrays.equals(this.a, ui8Var.a) && Arrays.equals(this.b, ui8Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int f() {
        return this.b.length;
    }

    public void g(ui8 ui8Var, ui8 ui8Var2, float f) {
        int[] iArr;
        if (ui8Var.equals(ui8Var2)) {
            a(ui8Var);
            return;
        }
        if (f <= 0.0f) {
            a(ui8Var);
            return;
        }
        if (f >= 1.0f) {
            a(ui8Var2);
            return;
        }
        if (ui8Var.b.length != ui8Var2.b.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + ui8Var.b.length + " vs " + ui8Var2.b.length + ")");
        }
        int i = 0;
        while (true) {
            iArr = ui8Var.b;
            if (i >= iArr.length) {
                break;
            }
            this.a[i] = fac.i(ui8Var.a[i], ui8Var2.a[i], f);
            this.b[i] = wb8.c(f, ui8Var.b[i], ui8Var2.b[i]);
            i++;
        }
        int length = iArr.length;
        while (true) {
            float[] fArr = this.a;
            if (length >= fArr.length) {
                return;
            }
            int[] iArr2 = ui8Var.b;
            fArr[length] = fArr[iArr2.length - 1];
            int[] iArr3 = this.b;
            iArr3[length] = iArr3[iArr2.length - 1];
            length++;
        }
    }

    public int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + Arrays.hashCode(this.b);
    }
}
