package com.oplus.aiunit.vision;

import java.util.Arrays;

/* loaded from: classes9.dex */
public final class ul1 implements Cloneable {
    public static final int[] k = new int[0];
    public int[] i;
    public int j;

    public ul1() {
        this.j = 0;
        this.i = k;
    }

    public static int[] o(int i) {
        return new int[(i + 31) / 32];
    }

    public void a(boolean z) {
        f(this.j + 1);
        if (z) {
            int[] iArr = this.i;
            int i = this.j;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.j++;
    }

    public void b(ul1 ul1Var) {
        int i = ul1Var.j;
        f(this.j + i);
        for (int i2 = 0; i2 < i; i2++) {
            a(ul1Var.g(i2));
        }
    }

    public void c(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        int i3 = this.j;
        f(i3 + i2);
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            if (((1 << i4) & i) != 0) {
                int[] iArr = this.i;
                int i5 = i3 / 32;
                iArr[i5] = iArr[i5] | (1 << (i3 & 31));
            }
            i3++;
        }
        this.j = i3;
    }

    public void d() {
        int length = this.i.length;
        for (int i = 0; i < length; i++) {
            this.i[i] = 0;
        }
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public ul1 clone() {
        return new ul1((int[]) this.i.clone(), this.j);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ul1)) {
            return false;
        }
        ul1 ul1Var = (ul1) obj;
        return this.j == ul1Var.j && Arrays.equals(this.i, ul1Var.i);
    }

    public final void f(int i) {
        if (i > this.i.length * 32) {
            int[] iArrO = o((int) Math.ceil(i / 0.75f));
            int[] iArr = this.i;
            System.arraycopy(iArr, 0, iArrO, 0, iArr.length);
            this.i = iArrO;
        }
    }

    public boolean g(int i) {
        return (this.i[i / 32] & (1 << (i & 31))) != 0;
    }

    public int hashCode() {
        return (this.j * 31) + Arrays.hashCode(this.i);
    }

    public int[] i() {
        return this.i;
    }

    public int j(int i) {
        int i2 = this.j;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & this.i[i3];
        while (i4 == 0) {
            i3++;
            int[] iArr = this.i;
            if (i3 == iArr.length) {
                return this.j;
            }
            i4 = iArr[i3];
        }
        return Math.min((i3 * 32) + Integer.numberOfTrailingZeros(i4), this.j);
    }

    public int k(int i) {
        int i2 = this.j;
        if (i >= i2) {
            return i2;
        }
        int i3 = i / 32;
        int i4 = (-(1 << (i & 31))) & (~this.i[i3]);
        while (i4 == 0) {
            i3++;
            int[] iArr = this.i;
            if (i3 == iArr.length) {
                return this.j;
            }
            i4 = ~iArr[i3];
        }
        return Math.min((i3 * 32) + Integer.numberOfTrailingZeros(i4), this.j);
    }

    public int l() {
        return this.j;
    }

    public int m() {
        return (this.j + 7) / 8;
    }

    public boolean n(int i, int i2, boolean z) {
        if (i2 < i || i < 0 || i2 > this.j) {
            throw new IllegalArgumentException();
        }
        if (i2 == i) {
            return true;
        }
        int i3 = i2 - 1;
        int i4 = i / 32;
        int i5 = i3 / 32;
        int i6 = i4;
        while (i6 <= i5) {
            int i7 = (2 << (i6 >= i5 ? 31 & i3 : 31)) - (1 << (i6 > i4 ? 0 : i & 31));
            int i8 = this.i[i6] & i7;
            if (!z) {
                i7 = 0;
            }
            if (i8 != i7) {
                return false;
            }
            i6++;
        }
        return true;
    }

    public void p() {
        int[] iArr = new int[this.i.length];
        int i = (this.j - 1) / 32;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i - i3] = Integer.reverse(this.i[i3]);
        }
        int i4 = this.j;
        int i5 = i2 * 32;
        if (i4 != i5) {
            int i6 = i5 - i4;
            int i7 = iArr[0] >>> i6;
            for (int i8 = 1; i8 < i2; i8++) {
                int i9 = iArr[i8];
                iArr[i8 - 1] = i7 | (i9 << (32 - i6));
                i7 = i9 >>> i6;
            }
            iArr[i] = i7;
        }
        this.i = iArr;
    }

    public void q(int i) {
        int[] iArr = this.i;
        int i2 = i / 32;
        iArr[i2] = (1 << (i & 31)) | iArr[i2];
    }

    public void r(int i, int i2) {
        this.i[i / 32] = i2;
    }

    public void s(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < 8; i6++) {
                if (g(i)) {
                    i5 |= 1 << (7 - i6);
                }
                i++;
            }
            bArr[i2 + i4] = (byte) i5;
        }
    }

    public void t(ul1 ul1Var) {
        if (this.j != ul1Var.j) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i = 0;
        while (true) {
            int[] iArr = this.i;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = iArr[i] ^ ul1Var.i[i];
            i++;
        }
    }

    public String toString() {
        int i = this.j;
        StringBuilder sb = new StringBuilder(i + (i / 8) + 1);
        for (int i2 = 0; i2 < this.j; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(g(i2) ? 'X' : '.');
        }
        return sb.toString();
    }

    public ul1(int i) {
        this.j = i;
        this.i = o(i);
    }

    public ul1(int[] iArr, int i) {
        this.i = iArr;
        this.j = i;
    }
}
