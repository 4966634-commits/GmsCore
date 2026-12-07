package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class yc8 {
    public final xc8 a;
    public final int[] b;

    public yc8(xc8 xc8Var, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.a = xc8Var;
        int length = iArr.length;
        int i = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.b = iArr;
            return;
        }
        while (i < length && iArr[i] == 0) {
            i++;
        }
        if (i == length) {
            this.b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i];
        this.b = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
    }

    public yc8 a(yc8 yc8Var) {
        if (!this.a.equals(yc8Var.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (g()) {
            return yc8Var;
        }
        if (yc8Var.g()) {
            return this;
        }
        int[] iArr = this.b;
        int[] iArr2 = yc8Var.b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = xc8.a(iArr2[i - length], iArr[i]);
        }
        return new yc8(this.a, iArr3);
    }

    public yc8[] b(yc8 yc8Var) {
        if (!this.a.equals(yc8Var.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (yc8Var.g()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        yc8 yc8VarG = this.a.g();
        int iH = this.a.h(yc8Var.d(yc8Var.f()));
        yc8 yc8VarA = this;
        while (yc8VarA.f() >= yc8Var.f() && !yc8VarA.g()) {
            int iF = yc8VarA.f() - yc8Var.f();
            int iJ = this.a.j(yc8VarA.d(yc8VarA.f()), iH);
            yc8 yc8VarJ = yc8Var.j(iF, iJ);
            yc8VarG = yc8VarG.a(this.a.b(iF, iJ));
            yc8VarA = yc8VarA.a(yc8VarJ);
        }
        return new yc8[]{yc8VarG, yc8VarA};
    }

    public int c(int i) {
        if (i == 0) {
            return d(0);
        }
        if (i == 1) {
            int iA = 0;
            for (int i2 : this.b) {
                iA = xc8.a(iA, i2);
            }
            return iA;
        }
        int[] iArr = this.b;
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i3 = 1; i3 < length; i3++) {
            iA2 = xc8.a(this.a.j(i, iA2), this.b[i3]);
        }
        return iA2;
    }

    public int d(int i) {
        return this.b[(r1.length - 1) - i];
    }

    public int[] e() {
        return this.b;
    }

    public int f() {
        return this.b.length - 1;
    }

    public boolean g() {
        return this.b[0] == 0;
    }

    public yc8 h(int i) {
        if (i == 0) {
            return this.a.g();
        }
        if (i == 1) {
            return this;
        }
        int length = this.b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.a.j(this.b[i2], i);
        }
        return new yc8(this.a, iArr);
    }

    public yc8 i(yc8 yc8Var) {
        if (!this.a.equals(yc8Var.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (g() || yc8Var.g()) {
            return this.a.g();
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = yc8Var.b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = xc8.a(iArr3[i4], this.a.j(i2, iArr2[i3]));
            }
        }
        return new yc8(this.a, iArr3);
    }

    public yc8 j(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.a.g();
        }
        int length = this.b.length;
        int[] iArr = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.a.j(this.b[i3], i2);
        }
        return new yc8(this.a, iArr);
    }

    public String toString() {
        if (g()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(f() * 8);
        for (int iF = f(); iF >= 0; iF--) {
            int iD = d(iF);
            if (iD != 0) {
                if (iD < 0) {
                    if (iF == f()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    iD = -iD;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iF == 0 || iD != 1) {
                    int i = this.a.i(iD);
                    if (i == 0) {
                        sb.append('1');
                    } else if (i == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(i);
                    }
                }
                if (iF != 0) {
                    if (iF == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iF);
                    }
                }
            }
        }
        return sb.toString();
    }
}
