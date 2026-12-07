package com.oplus.aiunit.vision;

import java.util.Comparator;

/* loaded from: classes9.dex */
public class bdn<T> {
    public T[] a;
    public Comparator<? super T> b;
    public int e;
    public int c = 7;
    public int f = 0;
    public T[] d = (T[]) new Object[256];
    public final int[] g = new int[40];
    public final int[] h = new int[40];

    public static <T> void a(T[] tArr, int i, int i2, int i3, Comparator<? super T> comparator) {
        if (i3 == i) {
            i3++;
        }
        while (i3 < i2) {
            T t = tArr[i3];
            int i4 = i;
            int i5 = i3;
            while (i4 < i5) {
                int i6 = (i4 + i5) >>> 1;
                if (comparator.compare(t, tArr[i6]) < 0) {
                    i5 = i6;
                } else {
                    i4 = i6 + 1;
                }
            }
            int i7 = i3 - i4;
            if (i7 == 1) {
                tArr[i4 + 1] = tArr[i4];
            } else if (i7 != 2) {
                System.arraycopy(tArr, i4, tArr, i4 + 1, i7);
            } else {
                tArr[i4 + 2] = tArr[i4 + 1];
                tArr[i4 + 1] = tArr[i4];
            }
            tArr[i4] = t;
            i3++;
        }
    }

    public static <T> int b(T[] tArr, int i, int i2, Comparator<? super T> comparator) {
        int i3 = i + 1;
        if (i3 == i2) {
            return 1;
        }
        int i4 = i + 2;
        if (comparator.compare(tArr[i3], tArr[i]) < 0) {
            while (i4 < i2 && comparator.compare(tArr[i4], tArr[i4 - 1]) < 0) {
                i4++;
            }
            o(tArr, i, i4);
        } else {
            while (i4 < i2 && comparator.compare(tArr[i4], tArr[i4 - 1]) >= 0) {
                i4++;
            }
        }
        return i4 - i;
    }

    public static <T> int e(T t, T[] tArr, int i, int i2, int i3, Comparator<? super T> comparator) {
        int i4;
        int i5;
        int i6 = i + i3;
        if (comparator.compare(t, tArr[i6]) > 0) {
            int i7 = i2 - i3;
            int i8 = 0;
            int i9 = 1;
            while (i9 < i7 && comparator.compare(t, tArr[i6 + i9]) > 0) {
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
            while (i14 < i12 && comparator.compare(t, tArr[i6 - i14]) <= 0) {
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
            if (comparator.compare(t, tArr[i + i20]) > 0) {
                i19 = i20 + 1;
            } else {
                i5 = i20;
            }
        }
        return i5;
    }

    public static <T> int f(T t, T[] tArr, int i, int i2, int i3, Comparator<? super T> comparator) {
        int i4;
        int i5;
        int i6 = i + i3;
        if (comparator.compare(t, tArr[i6]) < 0) {
            int i7 = i3 + 1;
            int i8 = 0;
            int i9 = 1;
            while (i9 < i7 && comparator.compare(t, tArr[i6 - i9]) < 0) {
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
            while (i14 < i12 && comparator.compare(t, tArr[i6 + i14]) >= 0) {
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
            if (comparator.compare(t, tArr[i + i19]) < 0) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public void c(T[] tArr, Comparator<T> comparator, int i, int i2) {
        this.f = 0;
        n(tArr.length, i, i2);
        int i3 = i2 - i;
        if (i3 < 2) {
            return;
        }
        if (i3 < 32) {
            a(tArr, i, i2, b(tArr, i, i2, comparator) + i, comparator);
            return;
        }
        this.a = tArr;
        this.b = comparator;
        this.e = 0;
        int iL = l(i3);
        do {
            int iB = b(tArr, i, i2, comparator);
            if (iB < iL) {
                int i4 = i3 <= iL ? i3 : iL;
                a(tArr, i, i + i4, iB + i, comparator);
                iB = i4;
            }
            m(i, iB);
            h();
            i += iB;
            i3 -= iB;
        } while (i3 != 0);
        i();
        this.a = null;
        this.b = null;
        T[] tArr2 = this.d;
        int i5 = this.e;
        for (int i6 = 0; i6 < i5; i6++) {
            tArr2[i6] = null;
        }
    }

    public final T[] d(int i) {
        this.e = Math.max(this.e, i);
        if (this.d.length < i) {
            int i2 = (i >> 1) | i;
            int i3 = i2 | (i2 >> 2);
            int i4 = i3 | (i3 >> 4);
            int i5 = i4 | (i4 >> 8);
            int i6 = (i5 | (i5 >> 16)) + 1;
            if (i6 >= 0) {
                i = Math.min(i6, this.a.length >>> 1);
            }
            this.d = (T[]) new Object[i];
        }
        return this.d;
    }

    public final void g(int i) {
        int[] iArr = this.g;
        int i2 = iArr[i];
        int[] iArr2 = this.h;
        int i3 = iArr2[i];
        int i4 = i + 1;
        int i5 = iArr[i4];
        int i6 = iArr2[i4];
        iArr2[i] = i3 + i6;
        int i7 = this.f;
        if (i == i7 - 3) {
            int i8 = i + 2;
            iArr[i4] = iArr[i8];
            iArr2[i4] = iArr2[i8];
        }
        this.f = i7 - 1;
        T[] tArr = this.a;
        int iF = f(tArr[i5], tArr, i2, i3, 0, this.b);
        int i9 = i2 + iF;
        int i10 = i3 - iF;
        if (i10 == 0) {
            return;
        }
        T[] tArr2 = this.a;
        int iE = e(tArr2[(i9 + i10) - 1], tArr2, i5, i6, i6 - 1, this.b);
        if (iE == 0) {
            return;
        }
        if (i10 <= iE) {
            k(i9, i10, i5, iE);
        } else {
            j(i9, i10, i5, iE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        while (true) {
            int i = this.f;
            if (i <= 1) {
                return;
            }
            int i2 = i - 2;
            if (i2 >= 1) {
                int[] iArr = this.h;
                if (iArr[i - 3] > iArr[i2] + iArr[i - 1]) {
                    if (i2 >= 2) {
                        int[] iArr2 = this.h;
                        if (iArr2[i - 4] <= iArr2[i2] + iArr2[i - 3]) {
                            int[] iArr3 = this.h;
                            if (iArr3[i - 3] < iArr3[i - 1]) {
                                i2 = i - 3;
                            }
                        }
                    }
                    int[] iArr4 = this.h;
                    if (iArr4[i2] > iArr4[i - 1]) {
                        return;
                    }
                }
            }
            g(i2);
        }
    }

    public final void i() {
        while (true) {
            int i = this.f;
            if (i <= 1) {
                return;
            }
            int i2 = i - 2;
            if (i2 > 0) {
                int[] iArr = this.h;
                if (iArr[i - 3] < iArr[i - 1]) {
                    i2 = i - 3;
                }
            }
            g(i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        r12 = r2;
        r13 = r4;
        r4 = r5;
        r14 = r6;
        r15 = r8;
        r8 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        r2 = r3;
        r6 = r9;
        r3 = r2;
        r1 = r4 - f(r7[r14], r2, r19, r4, r4 - 1, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
    
        if (r1 == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
    
        r2 = r8 - r1;
        r5 = r13 - r1;
        r4 = r4 - r1;
        java.lang.System.arraycopy(r3, r5 + 1, r3, r2 + 1, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0099, code lost:
    
        if (r4 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009b, code lost:
    
        r6 = r12;
        r12 = r2;
        r2 = r6;
        r5 = r4;
        r4 = r5;
        r6 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a5, code lost:
    
        r8 = r2;
        r13 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a7, code lost:
    
        r2 = r4;
        r16 = r8 - 1;
        r17 = r14 - 1;
        r3[r8] = r7[r14];
        r5 = r7;
        r7 = r12 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
    
        if (r7 != 1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b5, code lost:
    
        r5 = r2;
        r2 = r7;
        r7 = r5;
        r4 = r13;
        r8 = r15;
        r12 = r16;
        r6 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c0, code lost:
    
        r9 = r6;
        r4 = e(r3[r13], r5, 0, r7, r12 - 2, r9);
        r12 = r7;
        r7 = r5;
        r4 = r12 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ce, code lost:
    
        if (r4 == 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d0, code lost:
    
        r5 = r16 - r4;
        r6 = r17 - r4;
        r8 = r12 - r4;
        java.lang.System.arraycopy(r7, r6 + 1, r3, r5 + 1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00dd, code lost:
    
        if (r8 > 1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00df, code lost:
    
        r12 = r5;
        r4 = r13;
        r5 = r2;
        r2 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e4, code lost:
    
        r16 = r5;
        r14 = r6;
        r12 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e9, code lost:
    
        r14 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00eb, code lost:
    
        r8 = r16 - 1;
        r5 = r13 - 1;
        r3[r16] = r3[r13];
        r2 = r2 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f5, code lost:
    
        if (r2 != 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f7, code lost:
    
        r4 = r5;
        r6 = r14;
        r5 = r2;
        r2 = r12;
        r12 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0122, code lost:
    
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0125, code lost:
    
        if (r1 < 7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0127, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0129, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012a, code lost:
    
        if (r4 < 7) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x012c, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012e, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0130, code lost:
    
        if ((r1 | r4) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0132, code lost:
    
        if (r15 >= 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0134, code lost:
    
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0140, code lost:
    
        r4 = r2;
        r13 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0076 A[EDGE_INSN: B:77:0x0076->B:24:0x0076 BREAK  A[LOOP:1: B:12:0x0040->B:78:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[LOOP:1: B:12:0x0040->B:78:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12 = i4;
        T[] tArr = this.a;
        T[] tArrD = d(i12);
        System.arraycopy(tArr, i3, tArrD, 0, i12);
        int i13 = i + i2;
        int i14 = i13 - 1;
        int i15 = i12 - 1;
        int i16 = i3 + i12;
        int i17 = i16 - 1;
        int i18 = i16 - 2;
        int i19 = i13 - 2;
        tArr[i17] = tArr[i14];
        int i20 = i2 - 1;
        if (i20 == 0) {
            System.arraycopy(tArrD, 0, tArr, i18 - i15, i12);
            return;
        }
        if (i12 == 1) {
            int i21 = i18 - i20;
            System.arraycopy(tArr, (i19 - i20) + 1, tArr, i21 + 1, i20);
            tArr[i21] = tArrD[i15];
            return;
        }
        Comparator<? super T> comparator = this.b;
        int i22 = this.c;
        loop0: while (true) {
            int i23 = 0;
            int i24 = 0;
            while (true) {
                if (comparator.compare(tArrD[i15], tArr[i19]) < 0) {
                    i5 = i18 - 1;
                    int i25 = i19 - 1;
                    tArr[i18] = tArr[i19];
                    i24++;
                    i20--;
                    if (i20 == 0) {
                        i19 = i25;
                        break loop0;
                    }
                    i18 = i5;
                    i19 = i25;
                    i23 = 0;
                    if ((i24 | i23) < i22) {
                        break;
                    }
                } else {
                    int i26 = i18 - 1;
                    int i27 = i15 - 1;
                    tArr[i18] = tArrD[i15];
                    i23++;
                    i12--;
                    if (i12 == 1) {
                        i5 = i26;
                        i15 = i27;
                        break loop0;
                    } else {
                        i18 = i26;
                        i15 = i27;
                        i24 = 0;
                        if ((i24 | i23) < i22) {
                        }
                    }
                }
            }
            i22 = i8 + 2;
            i18 = i9;
            i19 = i10;
            i15 = i7;
            i20 = i11;
            i12 = i6;
        }
        i22 = i8;
        if (i22 < 1) {
            i22 = 1;
        }
        this.c = i22;
        if (i12 == 1) {
            int i28 = i5 - i20;
            System.arraycopy(tArr, (i19 - i20) + 1, tArr, i28 + 1, i20);
            tArr[i28] = tArrD[i15];
        } else {
            if (i12 == 0) {
                throw new IllegalArgumentException("Comparison method violates its general contract!");
            }
            System.arraycopy(tArrD, 0, tArr, i5 - (i12 - 1), i12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        r8 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        r12 = r6;
        r13 = r7;
        r6 = r8;
        r7 = r2;
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        r8 = f(r3[r12], r5, r6, r7, 0, r9);
        r4 = r6;
        r6 = r9;
        r9 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
    
        if (r8 == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        java.lang.System.arraycopy(r9, r4, r3, r2, r8);
        r2 = r2 + r8;
        r4 = r4 + r8;
        r5 = r7 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        if (r5 > 1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0085, code lost:
    
        r8 = r4;
        r6 = r12;
        r7 = r13;
        r12 = r2;
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008c, code lost:
    
        r7 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:
    
        r14 = r4;
        r15 = r2 + 1;
        r4 = r2;
        r2 = r3;
        r3 = r12 + 1;
        r2[r4] = r2[r12];
        r4 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009a, code lost:
    
        if (r4 != 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
    
        r6 = r3;
        r1 = r4;
        r8 = r14;
        r12 = r15;
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a4, code lost:
    
        r1 = e(r9[r14], r2, r3, r4, 0, r6);
        r12 = r3;
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ae, code lost:
    
        if (r1 == 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b0, code lost:
    
        java.lang.System.arraycopy(r3, r12, r3, r15, r1);
        r2 = r15 + r1;
        r6 = r12 + r1;
        r4 = r4 - r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b8, code lost:
    
        if (r4 != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ba, code lost:
    
        r12 = r2;
        r1 = r4;
        r2 = r7;
        r7 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bf, code lost:
    
        r15 = r2;
        r12 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c1, code lost:
    
        r2 = r15 + 1;
        r6 = r14 + 1;
        r3[r15] = r9[r14];
        r7 = r7 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cb, code lost:
    
        if (r7 != 1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cd, code lost:
    
        r1 = r4;
        r8 = r6;
        r6 = r12;
        r12 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f0, code lost:
    
        r13 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f3, code lost:
    
        if (r8 < 7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f5, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f7, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f8, code lost:
    
        if (r1 < 7) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00fa, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00fc, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00fe, code lost:
    
        if ((r1 | r8) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0100, code lost:
    
        if (r13 >= 0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0102, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0111, code lost:
    
        r9 = r6;
        r5 = r9;
        r1 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(int i, int i2, int i3, int i4) {
        T[] tArr;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Comparator<? super T> comparator;
        int i11;
        int i12 = i2;
        T[] tArr2 = this.a;
        T[] tArrD = d(i12);
        System.arraycopy(tArr2, i, tArrD, 0, i12);
        int i13 = i + 1;
        int i14 = i3 + 1;
        tArr2[i] = tArr2[i3];
        int i15 = i4 - 1;
        if (i15 == 0) {
            System.arraycopy(tArrD, 0, tArr2, i13, i12);
            return;
        }
        if (i12 == 1) {
            System.arraycopy(tArr2, i14, tArr2, i13, i15);
            tArr2[i13 + i15] = tArrD[0];
            return;
        }
        Comparator<? super T> comparator2 = this.b;
        int i16 = this.c;
        int i17 = 0;
        loop0: while (true) {
            int i18 = 0;
            int i19 = 0;
            while (true) {
                if (comparator2.compare(tArr2[i14], tArrD[i17]) < 0) {
                    i5 = i13 + 1;
                    int i20 = i14 + 1;
                    tArr2[i13] = tArr2[i14];
                    i19++;
                    i15--;
                    if (i15 == 0) {
                        tArr = tArrD;
                        i14 = i20;
                        break loop0;
                    } else {
                        i13 = i5;
                        i14 = i20;
                        i18 = 0;
                    }
                } else {
                    int i21 = i13 + 1;
                    int i22 = i17 + 1;
                    tArr2[i13] = tArrD[i17];
                    i18++;
                    i12--;
                    if (i12 == 1) {
                        tArr = tArrD;
                        i5 = i21;
                        break loop0;
                    } else {
                        i13 = i21;
                        i17 = i22;
                        i19 = 0;
                    }
                }
                if ((i18 | i19) >= i16) {
                    break;
                }
                comparator2 = comparator2;
                tArrD = tArrD;
            }
            i16 = i7 + 2;
            i15 = i11;
            i13 = i10;
            i12 = i9;
            comparator2 = comparator;
            tArrD = tArr;
            i17 = i8;
            i14 = i6;
        }
        i12 = i9;
        i16 = i7;
        if (i16 < 1) {
            i16 = 1;
        }
        this.c = i16;
        if (i12 == 1) {
            System.arraycopy(tArr2, i14, tArr2, i5, i15);
            tArr2[i5 + i15] = tArr[i17];
        } else {
            if (i12 == 0) {
                throw new IllegalArgumentException("Comparison method violates its general contract!");
            }
            System.arraycopy(tArr, i17, tArr2, i5, i12);
        }
    }

    public final void m(int i, int i2) {
        int[] iArr = this.g;
        int i3 = this.f;
        iArr[i3] = i;
        this.h[i3] = i2;
        this.f = i3 + 1;
    }
}
