package com.oplus.aiunit.vision;

import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class xl1 implements Cloneable {
    public int i;
    public int j;
    public int k;
    public int[] l;

    public xl1(int i) {
        this(i, i);
    }

    public final String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.j * (this.i + 1));
        for (int i = 0; i < this.j; i++) {
            for (int i2 = 0; i2 < this.i; i2++) {
                sb.append(e(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xl1 clone() {
        return new xl1(this.i, this.j, this.k, (int[]) this.l.clone());
    }

    public void c() {
        int length = this.l.length;
        for (int i = 0; i < length; i++) {
            int[] iArr = this.l;
            iArr[i] = ~iArr[i];
        }
    }

    public void d(int i, int i2) {
        int i3 = (i2 * this.k) + (i / 32);
        int[] iArr = this.l;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    public boolean e(int i, int i2) {
        return ((this.l[(i2 * this.k) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof xl1)) {
            return false;
        }
        xl1 xl1Var = (xl1) obj;
        return this.i == xl1Var.i && this.j == xl1Var.j && this.k == xl1Var.k && Arrays.equals(this.l, xl1Var.l);
    }

    public int[] f() {
        int length = this.l.length - 1;
        while (length >= 0 && this.l[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i = this.k;
        int i2 = length / i;
        int i3 = (length % i) * 32;
        int i4 = this.l[length];
        int i5 = 31;
        while ((i4 >>> i5) == 0) {
            i5--;
        }
        return new int[]{i3 + i5, i2};
    }

    public int[] g() {
        int i = this.i;
        int i2 = this.j;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < this.j; i5++) {
            int i6 = 0;
            while (true) {
                int i7 = this.k;
                if (i6 < i7) {
                    int i8 = this.l[(i7 * i5) + i6];
                    if (i8 != 0) {
                        if (i5 < i2) {
                            i2 = i5;
                        }
                        if (i5 > i4) {
                            i4 = i5;
                        }
                        int i9 = i6 * 32;
                        if (i9 < i) {
                            int i10 = 0;
                            while ((i8 << (31 - i10)) == 0) {
                                i10++;
                            }
                            int i11 = i10 + i9;
                            if (i11 < i) {
                                i = i11;
                            }
                        }
                        if (i9 + 31 > i3) {
                            int i12 = 31;
                            while ((i8 >>> i12) == 0) {
                                i12--;
                            }
                            int i13 = i9 + i12;
                            if (i13 > i3) {
                                i3 = i13;
                            }
                        }
                    }
                    i6++;
                }
            }
        }
        if (i3 < i || i4 < i2) {
            return null;
        }
        return new int[]{i, i2, (i3 - i) + 1, (i4 - i2) + 1};
    }

    public int hashCode() {
        int i = this.i;
        return (((((((i * 31) + i) * 31) + this.j) * 31) + this.k) * 31) + Arrays.hashCode(this.l);
    }

    public int i() {
        return this.j;
    }

    public ul1 j(int i, ul1 ul1Var) {
        if (ul1Var == null || ul1Var.l() < this.i) {
            ul1Var = new ul1(this.i);
        } else {
            ul1Var.d();
        }
        int i2 = i * this.k;
        for (int i3 = 0; i3 < this.k; i3++) {
            ul1Var.r(i3 * 32, this.l[i2 + i3]);
        }
        return ul1Var;
    }

    public int[] k() {
        int[] iArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            iArr = this.l;
            if (i2 >= iArr.length || iArr[i2] != 0) {
                break;
            }
            i2++;
        }
        if (i2 == iArr.length) {
            return null;
        }
        int i3 = this.k;
        int i4 = i2 / i3;
        int i5 = (i2 % i3) * 32;
        while ((iArr[i2] << (31 - i)) == 0) {
            i++;
        }
        return new int[]{i5 + i, i4};
    }

    public int l() {
        return this.i;
    }

    public void m(int i) {
        int i2 = i % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        if (i2 != 0) {
            if (i2 == 90) {
                o();
                return;
            }
            if (i2 == 180) {
                n();
            } else {
                if (i2 != 270) {
                    throw new IllegalArgumentException("degrees must be a multiple of 0, 90, 180, or 270");
                }
                o();
                n();
            }
        }
    }

    public void n() {
        ul1 ul1Var = new ul1(this.i);
        ul1 ul1Var2 = new ul1(this.i);
        int i = (this.j + 1) / 2;
        for (int i2 = 0; i2 < i; i2++) {
            ul1Var = j(i2, ul1Var);
            int i3 = (this.j - 1) - i2;
            ul1Var2 = j(i3, ul1Var2);
            ul1Var.p();
            ul1Var2.p();
            r(i2, ul1Var2);
            r(i3, ul1Var);
        }
    }

    public void o() {
        int i = this.j;
        int i2 = this.i;
        int i3 = (i + 31) / 32;
        int[] iArr = new int[i3 * i2];
        for (int i4 = 0; i4 < this.j; i4++) {
            for (int i5 = 0; i5 < this.i; i5++) {
                if (((this.l[(this.k * i4) + (i5 / 32)] >>> (i5 & 31)) & 1) != 0) {
                    int i6 = (((i2 - 1) - i5) * i3) + (i4 / 32);
                    iArr[i6] = (1 << (i4 & 31)) | iArr[i6];
                }
            }
        }
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.l = iArr;
    }

    public void p(int i, int i2) {
        int i3 = (i2 * this.k) + (i / 32);
        int[] iArr = this.l;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public void q(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i4 < 1 || i3 < 1) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.j || i5 > this.i) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i2 < i6) {
            int i7 = this.k * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.l;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    public void r(int i, ul1 ul1Var) {
        int[] iArrI = ul1Var.i();
        int[] iArr = this.l;
        int i2 = this.k;
        System.arraycopy(iArrI, 0, iArr, i * i2, i2);
    }

    public String s(String str, String str2) {
        return a(str, str2, "\n");
    }

    public String toString() {
        return s("X ", "  ");
    }

    public xl1(int i, int i2) {
        if (i < 1 || i2 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.i = i;
        this.j = i2;
        int i3 = (i + 31) / 32;
        this.k = i3;
        this.l = new int[i3 * i2];
    }

    public xl1(int i, int i2, int i3, int[] iArr) {
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.l = iArr;
    }
}
