package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class ek3 {
    public Object[] a;
    public int d;
    public int b = 7;
    public int e = 0;
    public Object[] c = new Object[256];
    public final int[] f = new int[40];
    public final int[] g = new int[40];

    public static void a(Object[] objArr, int i, int i2, int i3) {
        if (i3 == i) {
            i3++;
        }
        while (i3 < i2) {
            Comparable comparable = (Comparable) objArr[i3];
            int i4 = i;
            int i5 = i3;
            while (i4 < i5) {
                int i6 = (i4 + i5) >>> 1;
                if (comparable.compareTo(objArr[i6]) < 0) {
                    i5 = i6;
                } else {
                    i4 = i6 + 1;
                }
            }
            int i7 = i3 - i4;
            if (i7 == 1) {
                objArr[i4 + 1] = objArr[i4];
            } else if (i7 != 2) {
                System.arraycopy(objArr, i4, objArr, i4 + 1, i7);
            } else {
                objArr[i4 + 2] = objArr[i4 + 1];
                objArr[i4 + 1] = objArr[i4];
            }
            objArr[i4] = comparable;
            i3++;
        }
    }

    public static int b(Object[] objArr, int i, int i2) {
        int i3 = i + 1;
        if (i3 == i2) {
            return 1;
        }
        int i4 = i + 2;
        if (((Comparable) objArr[i3]).compareTo(objArr[i]) < 0) {
            while (i4 < i2 && ((Comparable) objArr[i4]).compareTo(objArr[i4 - 1]) < 0) {
                i4++;
            }
            o(objArr, i, i4);
        } else {
            while (i4 < i2 && ((Comparable) objArr[i4]).compareTo(objArr[i4 - 1]) >= 0) {
                i4++;
            }
        }
        return i4 - i;
    }

    public static int e(Comparable<Object> comparable, Object[] objArr, int i, int i2, int i3) {
        int i4;
        int i5;
        int i6 = i + i3;
        if (comparable.compareTo(objArr[i6]) > 0) {
            int i7 = i2 - i3;
            int i8 = 0;
            int i9 = 1;
            while (i9 < i7 && comparable.compareTo(objArr[i6 + i9]) > 0) {
                int i10 = (i9 << 1) + 1;
                if (i10 <= 0) {
                    i8 = i9;
                    i9 = i7;
                } else {
                    int i11 = i9;
                    i9 = i10;
                    i8 = i11;
                }
            }
            if (i9 <= i7) {
                i7 = i9;
            }
            i4 = i8 + i3;
            i5 = i7 + i3;
        } else {
            int i12 = i3 + 1;
            int i13 = 0;
            int i14 = 1;
            while (i14 < i12 && comparable.compareTo(objArr[i6 - i14]) <= 0) {
                int i15 = (i14 << 1) + 1;
                if (i15 <= 0) {
                    i13 = i14;
                    i14 = i12;
                } else {
                    int i16 = i14;
                    i14 = i15;
                    i13 = i16;
                }
            }
            if (i14 <= i12) {
                i12 = i14;
            }
            int i17 = i3 - i12;
            int i18 = i3 - i13;
            i4 = i17;
            i5 = i18;
        }
        int i19 = i4 + 1;
        while (i19 < i5) {
            int i20 = ((i5 - i19) >>> 1) + i19;
            if (comparable.compareTo(objArr[i + i20]) > 0) {
                i19 = i20 + 1;
            } else {
                i5 = i20;
            }
        }
        return i5;
    }

    public static int f(Comparable<Object> comparable, Object[] objArr, int i, int i2, int i3) {
        int i4;
        int i5;
        int i6 = i + i3;
        if (comparable.compareTo(objArr[i6]) < 0) {
            int i7 = i3 + 1;
            int i8 = 0;
            int i9 = 1;
            while (i9 < i7 && comparable.compareTo(objArr[i6 - i9]) < 0) {
                int i10 = (i9 << 1) + 1;
                if (i10 <= 0) {
                    i8 = i9;
                    i9 = i7;
                } else {
                    int i11 = i9;
                    i9 = i10;
                    i8 = i11;
                }
            }
            if (i9 <= i7) {
                i7 = i9;
            }
            i5 = i3 - i7;
            i4 = i3 - i8;
        } else {
            int i12 = i2 - i3;
            int i13 = 0;
            int i14 = 1;
            while (i14 < i12 && comparable.compareTo(objArr[i6 + i14]) >= 0) {
                int i15 = (i14 << 1) + 1;
                if (i15 <= 0) {
                    i13 = i14;
                    i14 = i12;
                } else {
                    int i16 = i14;
                    i14 = i15;
                    i13 = i16;
                }
            }
            if (i14 <= i12) {
                i12 = i14;
            }
            int i17 = i13 + i3;
            i4 = i3 + i12;
            i5 = i17;
        }
        int i18 = i5 + 1;
        while (i18 < i4) {
            int i19 = ((i4 - i18) >>> 1) + i18;
            if (comparable.compareTo(objArr[i + i19]) < 0) {
                i4 = i19;
            } else {
                i18 = i19 + 1;
            }
        }
        return i4;
    }

    public static int l(int i) {
        int i2 = 0;
        while (i >= 32) {
            i2 |= i & 1;
            i >>= 1;
        }
        return i + i2;
    }

    public static void n(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i2 < 0) {
                throw new ArrayIndexOutOfBoundsException(i2);
            }
            if (i3 > i) {
                throw new ArrayIndexOutOfBoundsException(i3);
            }
            return;
        }
        throw new IllegalArgumentException("fromIndex(" + i2 + ") > toIndex(" + i3 + ")");
    }

    public static void o(Object[] objArr, int i, int i2) {
        int i3 = i2 - 1;
        while (i < i3) {
            Object obj = objArr[i];
            objArr[i] = objArr[i3];
            objArr[i3] = obj;
            i3--;
            i++;
        }
    }

    public void c(Object[] objArr, int i, int i2) {
        this.e = 0;
        n(objArr.length, i, i2);
        int i3 = i2 - i;
        if (i3 < 2) {
            return;
        }
        if (i3 < 32) {
            a(objArr, i, i2, b(objArr, i, i2) + i);
            return;
        }
        this.a = objArr;
        this.d = 0;
        int iL = l(i3);
        do {
            int iB = b(objArr, i, i2);
            if (iB < iL) {
                int i4 = i3 <= iL ? i3 : iL;
                a(objArr, i, i + i4, iB + i);
                iB = i4;
            }
            m(i, iB);
            h();
            i += iB;
            i3 -= iB;
        } while (i3 != 0);
        i();
        this.a = null;
        Object[] objArr2 = this.c;
        int i5 = this.d;
        for (int i6 = 0; i6 < i5; i6++) {
            objArr2[i6] = null;
        }
    }

    public final Object[] d(int i) {
        this.d = Math.max(this.d, i);
        if (this.c.length < i) {
            int i2 = (i >> 1) | i;
            int i3 = i2 | (i2 >> 2);
            int i4 = i3 | (i3 >> 4);
            int i5 = i4 | (i4 >> 8);
            int i6 = (i5 | (i5 >> 16)) + 1;
            if (i6 >= 0) {
                i = Math.min(i6, this.a.length >>> 1);
            }
            this.c = new Object[i];
        }
        return this.c;
    }

    public final void g(int i) {
        int[] iArr = this.f;
        int i2 = iArr[i];
        int[] iArr2 = this.g;
        int i3 = iArr2[i];
        int i4 = i + 1;
        int i5 = iArr[i4];
        int i6 = iArr2[i4];
        iArr2[i] = i3 + i6;
        int i7 = this.e;
        if (i == i7 - 3) {
            int i8 = i + 2;
            iArr[i4] = iArr[i8];
            iArr2[i4] = iArr2[i8];
        }
        this.e = i7 - 1;
        Object[] objArr = this.a;
        int iF = f((Comparable) objArr[i5], objArr, i2, i3, 0);
        int i9 = i2 + iF;
        int i10 = i3 - iF;
        if (i10 == 0) {
            return;
        }
        Object[] objArr2 = this.a;
        int iE = e((Comparable) objArr2[(i9 + i10) - 1], objArr2, i5, i6, i6 - 1);
        if (iE == 0) {
            return;
        }
        if (i10 <= iE) {
            k(i9, i10, i5, iE);
        } else {
            j(i9, i10, i5, iE);
        }
    }

    public final void h() {
        while (true) {
            int i = this.e;
            if (i <= 1) {
                return;
            }
            int i2 = i - 2;
            if (i2 > 0) {
                int[] iArr = this.g;
                int i3 = iArr[i - 3];
                int i4 = iArr[i2];
                int i5 = iArr[i - 1];
                if (i3 <= i4 + i5) {
                    if (i3 < i5) {
                        i2 = i - 3;
                    }
                    g(i2);
                }
            }
            int[] iArr2 = this.g;
            if (iArr2[i2] > iArr2[i - 1]) {
                return;
            } else {
                g(i2);
            }
        }
    }

    public final void i() {
        while (true) {
            int i = this.e;
            if (i <= 1) {
                return;
            }
            int i2 = i - 2;
            if (i2 > 0) {
                int[] iArr = this.g;
                if (iArr[i - 3] < iArr[i - 1]) {
                    i2 = i - 3;
                }
            }
            g(i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        r12 = r13;
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        r12 = r8 - f((java.lang.Comparable) r5[r9], r4, r18, r8, r8 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0084, code lost:
    
        if (r12 == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0086, code lost:
    
        r2 = r2 - r12;
        r7 = r7 - r12;
        r8 = r8 - r12;
        java.lang.System.arraycopy(r4, r7 + 1, r4, r2 + 1, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0090, code lost:
    
        if (r8 != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
    
        r12 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0094, code lost:
    
        r13 = r2 - 1;
        r14 = r9 - 1;
        r4[r2] = r5[r9];
        r2 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        if (r2 != 1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a0, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
    
        r3 = r2 - e((java.lang.Comparable) r4[r7], r5, 0, r2, r3 - 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ae, code lost:
    
        if (r3 == 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b0, code lost:
    
        r9 = r13 - r3;
        r13 = r14 - r3;
        r2 = r2 - r3;
        java.lang.System.arraycopy(r5, r13 + 1, r4, r9 + 1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bc, code lost:
    
        if (r2 > 1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00be, code lost:
    
        r3 = r2;
        r12 = r9;
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c2, code lost:
    
        r13 = r9;
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c8, code lost:
    
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c9, code lost:
    
        r14 = r13 - 1;
        r15 = r7 - 1;
        r4[r13] = r4[r7];
        r8 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d3, code lost:
    
        if (r8 != 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d5, code lost:
    
        r3 = r2;
        r12 = r14;
        r7 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fd, code lost:
    
        r11 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0100, code lost:
    
        if (r12 < 7) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0102, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0104, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0105, code lost:
    
        if (r3 < 7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0107, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0109, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010b, code lost:
    
        if ((r3 | r12) != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010d, code lost:
    
        if (r11 >= 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x010f, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0117, code lost:
    
        r3 = r2;
        r2 = r14;
        r7 = r15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = i4;
        Object[] objArr = this.a;
        Object[] objArrD = d(i9);
        System.arraycopy(objArr, i3, objArrD, 0, i9);
        int i10 = i + i2;
        int i11 = i10 - 1;
        int i12 = i9 - 1;
        int i13 = i3 + i9;
        int i14 = i13 - 1;
        int i15 = i13 - 2;
        int i16 = i10 - 2;
        objArr[i14] = objArr[i11];
        int i17 = i2 - 1;
        if (i17 == 0) {
            System.arraycopy(objArrD, 0, objArr, i15 - i12, i9);
            return;
        }
        if (i9 == 1) {
            int i18 = i15 - i17;
            System.arraycopy(objArr, (i16 - i17) + 1, objArr, i18 + 1, i17);
            objArr[i18] = objArrD[i12];
            return;
        }
        int i19 = this.b;
        loop0: while (true) {
            int i20 = 0;
            int i21 = 0;
            while (true) {
                if (((Comparable) objArrD[i12]).compareTo(objArr[i16]) < 0) {
                    i5 = i15 - 1;
                    int i22 = i16 - 1;
                    objArr[i15] = objArr[i16];
                    i21++;
                    i17--;
                    if (i17 == 0) {
                        i16 = i22;
                        break loop0;
                    } else {
                        i15 = i5;
                        i16 = i22;
                        i20 = 0;
                    }
                } else {
                    int i23 = i15 - 1;
                    int i24 = i12 - 1;
                    objArr[i15] = objArrD[i12];
                    i20++;
                    i9--;
                    if (i9 == 1) {
                        break loop0;
                    }
                    i15 = i23;
                    i12 = i24;
                    i21 = 0;
                }
                if ((i21 | i20) >= i19) {
                    break;
                }
            }
            i19 += 2;
            i9 = i6;
            i15 = i7;
            i16 = i8;
        }
        if (i19 < 1) {
            i19 = 1;
        }
        this.b = i19;
        if (i9 == 1) {
            int i25 = i5 - i17;
            System.arraycopy(objArr, (i16 - i17) + 1, objArr, i25 + 1, i17);
            objArr[i25] = objArrD[i12];
        } else {
            if (i9 == 0) {
                throw new IllegalArgumentException("Comparison method violates its general contract!");
            }
            System.arraycopy(objArrD, 0, objArr, i5 - (i9 - 1), i9);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        r4 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        r6 = f((java.lang.Comparable) r0[r4], r1, r5, r13, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (r6 == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        java.lang.System.arraycopy(r1, r5, r0, r3, r6);
        r3 = r3 + r6;
        r5 = r5 + r6;
        r13 = r13 - r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        if (r13 > 1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
    
        r6 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        r7 = r3 + 1;
        r8 = r4 + 1;
        r0[r3] = r0[r4];
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
    
        if (r15 != 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        r3 = e((java.lang.Comparable) r1[r5], r0, r8, r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        if (r3 == 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        java.lang.System.arraycopy(r0, r8, r0, r7, r3);
        r4 = r7 + r3;
        r7 = r8 + r3;
        r15 = r15 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        if (r15 != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
    
        r6 = r4;
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009b, code lost:
    
        r7 = r4;
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009f, code lost:
    
        r4 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a0, code lost:
    
        r8 = r7 + 1;
        r9 = r5 + 1;
        r0[r7] = r1[r5];
        r13 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00aa, code lost:
    
        if (r13 != 1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ac, code lost:
    
        r6 = r8;
        r5 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00cc, code lost:
    
        r14 = r14 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cf, code lost:
    
        if (r6 < 7) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d1, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d4, code lost:
    
        if (r3 < 7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d6, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d8, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00da, code lost:
    
        if ((r3 | r6) != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00dc, code lost:
    
        if (r14 >= 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00de, code lost:
    
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e5, code lost:
    
        r3 = r8;
        r5 = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        Object[] objArr = this.a;
        Object[] objArrD = d(i2);
        System.arraycopy(objArr, i, objArrD, 0, i2);
        int i8 = i + 1;
        int i9 = i3 + 1;
        objArr[i] = objArr[i3];
        int i10 = i4 - 1;
        if (i10 == 0) {
            System.arraycopy(objArrD, 0, objArr, i8, i2);
            return;
        }
        if (i2 == 1) {
            System.arraycopy(objArr, i9, objArr, i8, i10);
            objArr[i8 + i10] = objArrD[0];
            return;
        }
        int i11 = this.b;
        int i12 = 0;
        loop0: while (true) {
            int i13 = 0;
            int i14 = 0;
            while (true) {
                if (((Comparable) objArr[i9]).compareTo(objArrD[i12]) < 0) {
                    i5 = i8 + 1;
                    int i15 = i9 + 1;
                    objArr[i8] = objArr[i9];
                    i14++;
                    i10--;
                    if (i10 == 0) {
                        break loop0;
                    }
                    i8 = i5;
                    i9 = i15;
                    i13 = 0;
                } else {
                    int i16 = i8 + 1;
                    int i17 = i12 + 1;
                    objArr[i8] = objArrD[i12];
                    i13++;
                    i2--;
                    if (i2 == 1) {
                        i5 = i16;
                        i12 = i17;
                        break loop0;
                    } else {
                        i8 = i16;
                        i12 = i17;
                        i14 = 0;
                    }
                }
                if ((i13 | i14) >= i11) {
                    break;
                }
            }
            i11 += 2;
            i8 = i6;
            i12 = i7;
        }
        if (i11 < 1) {
            i11 = 1;
        }
        this.b = i11;
        if (i2 == 1) {
            System.arraycopy(objArr, i9, objArr, i5, i10);
            objArr[i5 + i10] = objArrD[i12];
        } else {
            if (i2 == 0) {
                throw new IllegalArgumentException("Comparison method violates its general contract!");
            }
            System.arraycopy(objArrD, i12, objArr, i5, i2);
        }
    }

    public final void m(int i, int i2) {
        int[] iArr = this.f;
        int i3 = this.e;
        iArr[i3] = i;
        this.g[i3] = i2;
        this.e = i3 + 1;
    }
}
