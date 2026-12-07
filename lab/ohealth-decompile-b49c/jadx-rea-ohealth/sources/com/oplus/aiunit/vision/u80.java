package com.oplus.aiunit.vision;

import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class u80 {
    public final xl1 a;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final float g;
    public final w2h i;
    public final List<t80> b = new ArrayList(5);
    public final int[] h = new int[3];

    public u80(xl1 xl1Var, int i, int i2, int i3, int i4, float f, w2h w2hVar) {
        this.a = xl1Var;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = f;
        this.i = w2hVar;
    }

    public static float a(int[] iArr, int i) {
        return (i - iArr[2]) - (iArr[1] / 2.0f);
    }

    public final float b(int i, int i2, int i3, int i4) {
        xl1 xl1Var = this.a;
        int i5 = xl1Var.i();
        int[] iArr = this.h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i6 = i;
        while (i6 >= 0 && xl1Var.e(i2, i6)) {
            int i7 = iArr[1];
            if (i7 > i3) {
                break;
            }
            iArr[1] = i7 + 1;
            i6--;
        }
        if (i6 >= 0 && iArr[1] <= i3) {
            while (i6 >= 0 && !xl1Var.e(i2, i6)) {
                int i8 = iArr[0];
                if (i8 > i3) {
                    break;
                }
                iArr[0] = i8 + 1;
                i6--;
            }
            if (iArr[0] > i3) {
                return Float.NaN;
            }
            int i9 = i + 1;
            while (i9 < i5 && xl1Var.e(i2, i9)) {
                int i10 = iArr[1];
                if (i10 > i3) {
                    break;
                }
                iArr[1] = i10 + 1;
                i9++;
            }
            if (i9 != i5 && iArr[1] <= i3) {
                while (i9 < i5 && !xl1Var.e(i2, i9)) {
                    int i11 = iArr[2];
                    if (i11 > i3) {
                        break;
                    }
                    iArr[2] = i11 + 1;
                    i9++;
                }
                int i12 = iArr[2];
                if (i12 <= i3 && Math.abs(((iArr[0] + iArr[1]) + i12) - i4) * 5 < i4 * 2 && d(iArr)) {
                    return a(iArr, i9);
                }
            }
        }
        return Float.NaN;
    }

    public t80 c() throws NotFoundException {
        t80 t80VarE;
        t80 t80VarE2;
        int i = this.c;
        int i2 = this.f;
        int i3 = this.e + i;
        int i4 = this.d + (i2 / 2);
        int[] iArr = new int[3];
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = ((i5 & 1) == 0 ? (i5 + 1) / 2 : -((i5 + 1) / 2)) + i4;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i7 = i;
            while (i7 < i3 && !this.a.e(i7, i6)) {
                i7++;
            }
            int i8 = 0;
            while (i7 < i3) {
                if (!this.a.e(i7, i6)) {
                    if (i8 == 1) {
                        i8++;
                    }
                    iArr[i8] = iArr[i8] + 1;
                } else if (i8 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i8 != 2) {
                    i8++;
                    iArr[i8] = iArr[i8] + 1;
                } else {
                    if (d(iArr) && (t80VarE2 = e(iArr, i6, i7)) != null) {
                        return t80VarE2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i8 = 1;
                }
                i7++;
            }
            if (d(iArr) && (t80VarE = e(iArr, i6, i3)) != null) {
                return t80VarE;
            }
        }
        if (this.b.isEmpty()) {
            throw NotFoundException.getNotFoundInstance();
        }
        return this.b.get(0);
    }

    public final boolean d(int[] iArr) {
        float f = this.g;
        float f2 = f / 2.0f;
        for (int i = 0; i < 3; i++) {
            if (Math.abs(f - iArr[i]) >= f2) {
                return false;
            }
        }
        return true;
    }

    public final t80 e(int[] iArr, int i, int i2) {
        int i3 = iArr[0] + iArr[1] + iArr[2];
        float fA = a(iArr, i2);
        float fB = b(i, (int) fA, iArr[1] * 2, i3);
        if (Float.isNaN(fB)) {
            return null;
        }
        float f = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (t80 t80Var : this.b) {
            if (t80Var.f(f, fB, fA)) {
                return t80Var.g(fB, fA, f);
            }
        }
        t80 t80Var2 = new t80(fA, fB, f);
        this.b.add(t80Var2);
        w2h w2hVar = this.i;
        if (w2hVar == null) {
            return null;
        }
        w2hVar.a(t80Var2);
        return null;
    }
}
