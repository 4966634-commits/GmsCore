package com.oplus.aiunit.vision;

import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class ip5 {
    public static final int[] a = {0, 4, 1, 5};
    public static final int[] b = {6, 2, 7, 3};
    public static final int[] c = {8, 1, 1, 1, 1, 1, 1, 3};
    public static final int[] d = {7, 1, 1, 3, 1, 1, 1, 2, 1};
    public static final int[] e = {0, 180, 270, 90};

    public static xl1 a(xl1 xl1Var, int i) {
        if (i % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE == 0) {
            return xl1Var;
        }
        xl1 xl1VarClone = xl1Var.clone();
        xl1VarClone.m(i);
        return xl1VarClone;
    }

    public static void b(v2h[] v2hVarArr, v2h[] v2hVarArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            v2hVarArr[iArr[i]] = v2hVarArr2[i];
        }
    }

    public static r1e c(xk1 xk1Var, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException {
        xl1 xl1VarA = xk1Var.a();
        for (int i : e) {
            xl1 xl1VarA2 = a(xl1VarA, i);
            List<v2h[]> listD = d(z, xl1VarA2);
            if (!listD.isEmpty()) {
                return new r1e(xl1VarA2, listD, i);
            }
        }
        return new r1e(xl1VarA, new ArrayList(), 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r4 != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        r3 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r3.hasNext() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        r4 = (com.oplus.aiunit.vision.v2h[]) r3.next();
        r7 = r4[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r7 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r2 = (int) java.lang.Math.max(r2, r7.d());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        r4 = r4[3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r4 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r2 = java.lang.Math.max(r2, (int) r4.d());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<v2h[]> d(boolean z, xl1 xl1Var) {
        int iC;
        float fD;
        ArrayList arrayList = new ArrayList();
        int iMax = 0;
        int i = 0;
        loop0: while (true) {
            int i2 = i;
            while (true) {
                if (iMax >= xl1Var.i()) {
                    break loop0;
                }
                v2h[] v2hVarArrG = g(xl1Var, iMax, i);
                if (v2hVarArrG[0] == null && v2hVarArrG[3] == null) {
                    break;
                }
                arrayList.add(v2hVarArrG);
                if (!z) {
                    break loop0;
                }
                v2h v2hVar = v2hVarArrG[2];
                if (v2hVar != null) {
                    iC = (int) v2hVar.c();
                    fD = v2hVarArrG[2].d();
                } else {
                    iC = (int) v2hVarArrG[4].c();
                    fD = v2hVarArrG[4].d();
                }
                iMax = (int) fD;
                i = iC;
                i2 = 1;
            }
            iMax += 5;
            i = 0;
        }
        return arrayList;
    }

    public static int[] e(xl1 xl1Var, int i, int i2, int i3, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (xl1Var.e(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int length = iArr.length;
        int i6 = i;
        int i7 = 0;
        boolean z = false;
        while (i < i3) {
            if (xl1Var.e(i, i2) != z) {
                iArr2[i7] = iArr2[i7] + 1;
            } else {
                if (i7 != length - 1) {
                    i7++;
                } else {
                    if (h(iArr2, iArr) < 0.42f) {
                        return new int[]{i6, i};
                    }
                    i6 += iArr2[0] + iArr2[1];
                    int i8 = i7 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i8);
                    iArr2[i8] = 0;
                    iArr2[i7] = 0;
                    i7--;
                }
                iArr2[i7] = 1;
                z = !z;
            }
            i++;
        }
        if (i7 != length - 1 || h(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i6, i - 1};
    }

    public static v2h[] f(xl1 xl1Var, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        int i6;
        boolean z;
        int[] iArrE;
        v2h[] v2hVarArr = new v2h[4];
        int[] iArr2 = iArr;
        int[] iArr3 = new int[iArr2.length];
        int i7 = i3;
        while (true) {
            if (i7 >= i) {
                i6 = i7;
                z = false;
                break;
            }
            int[] iArrE2 = e(xl1Var, i4, i7, i2, iArr2, iArr3);
            if (iArrE2 != null) {
                int[] iArr4 = iArrE2;
                while (true) {
                    i6 = i7;
                    if (i6 <= 0 || (iArrE = e(xl1Var, i4, i6 - 1, i2, iArr, iArr3)) == null) {
                        break;
                    }
                    iArr4 = iArrE;
                }
                float f = i6;
                v2hVarArr[0] = new v2h(iArr4[0], f);
                v2hVarArr[1] = new v2h(iArr4[1], f);
                z = true;
            } else {
                i7 += 5;
                iArr2 = iArr;
            }
        }
        int i8 = i6 + 1;
        if (z) {
            int[] iArr5 = {(int) v2hVarArr[0].c(), (int) v2hVarArr[1].c()};
            int i9 = i8;
            int i10 = 0;
            while (i9 < i) {
                int[] iArrE3 = e(xl1Var, iArr5[0], i9, i2, iArr, iArr3);
                if (iArrE3 != null && Math.abs(iArr5[0] - iArrE3[0]) < 5 && Math.abs(iArr5[1] - iArrE3[1]) < 5) {
                    iArr5 = iArrE3;
                    i10 = 0;
                } else {
                    if (i10 > 25) {
                        break;
                    }
                    i10++;
                }
                i9++;
            }
            i8 = i9 - (i10 + 1);
            float f2 = i8;
            v2hVarArr[2] = new v2h(iArr5[0], f2);
            v2hVarArr[3] = new v2h(iArr5[1], f2);
        }
        if (i8 - i6 < i5) {
            Arrays.fill(v2hVarArr, (Object) null);
        }
        return v2hVarArr;
    }

    public static v2h[] g(xl1 xl1Var, int i, int i2) {
        int i3 = xl1Var.i();
        int iL = xl1Var.l();
        v2h[] v2hVarArr = new v2h[8];
        int i4 = i;
        int i5 = i2;
        b(v2hVarArr, f(xl1Var, i3, iL, i4, i5, 10, c), a);
        v2h v2hVar = v2hVarArr[4];
        if (v2hVar != null) {
            int iC = (int) v2hVar.c();
            int iD = (int) v2hVarArr[4].d();
            iMax = v2hVarArr[5] != null ? (int) Math.max((((int) r8.d()) - iD) * 0.5f, 10.0f) : 10;
            i4 = iD;
            i5 = iC;
        }
        b(v2hVarArr, f(xl1Var, i3, iL, i4, i5, iMax, d), b);
        return v2hVarArr;
    }

    public static float h(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f = i;
        float f2 = f / i2;
        float f3 = 0.8f * f2;
        float f4 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f5 = iArr2[i4] * f2;
            float f6 = iArr[i4];
            float f7 = f6 > f5 ? f6 - f5 : f5 - f6;
            if (f7 > f3) {
                return Float.POSITIVE_INFINITY;
            }
            f4 += f7;
        }
        return f4 / f;
    }
}
