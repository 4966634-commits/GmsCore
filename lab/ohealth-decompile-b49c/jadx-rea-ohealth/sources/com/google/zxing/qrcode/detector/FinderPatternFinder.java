package com.google.zxing.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.oplus.aiunit.vision.er7;
import com.oplus.aiunit.vision.gr7;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.w2h;
import com.oplus.aiunit.vision.xl1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class FinderPatternFinder {
    public static final EstimatedModuleComparator f = new EstimatedModuleComparator();
    public final xl1 a;
    public boolean c;
    public final w2h e;
    public final List<er7> b = new ArrayList();
    public final int[] d = new int[5];

    public static final class EstimatedModuleComparator implements Comparator<er7>, Serializable {
        private EstimatedModuleComparator() {
        }

        @Override // java.util.Comparator
        public int compare(er7 er7Var, er7 er7Var2) {
            return Float.compare(er7Var.i(), er7Var2.i());
        }
    }

    public FinderPatternFinder(xl1 xl1Var, w2h w2hVar) {
        this.a = xl1Var;
        this.e = w2hVar;
    }

    public static float a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static void e(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    public static void f(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    public static boolean i(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f2 = i / 7.0f;
        float f3 = f2 / 2.0f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    public static boolean j(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f2 = i / 7.0f;
        float f3 = f2 / 1.333f;
        return Math.abs(f2 - ((float) iArr[0])) < f3 && Math.abs(f2 - ((float) iArr[1])) < f3 && Math.abs((f2 * 3.0f) - ((float) iArr[2])) < 3.0f * f3 && Math.abs(f2 - ((float) iArr[3])) < f3 && Math.abs(f2 - ((float) iArr[4])) < f3;
    }

    public static double o(er7 er7Var, er7 er7Var2) {
        double dC = er7Var.c() - er7Var2.c();
        double d = er7Var.d() - er7Var2.d();
        return (dC * dC) + (d * d);
    }

    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int[] iArrK = k();
        int i6 = 0;
        while (i >= i6 && i2 >= i6 && this.a.e(i2 - i6, i - i6)) {
            iArrK[2] = iArrK[2] + 1;
            i6++;
        }
        if (iArrK[2] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && !this.a.e(i2 - i6, i - i6)) {
            iArrK[1] = iArrK[1] + 1;
            i6++;
        }
        if (iArrK[1] == 0) {
            return false;
        }
        while (i >= i6 && i2 >= i6 && this.a.e(i2 - i6, i - i6)) {
            iArrK[0] = iArrK[0] + 1;
            i6++;
        }
        if (iArrK[0] == 0) {
            return false;
        }
        int i7 = this.a.i();
        int iL = this.a.l();
        int i8 = 1;
        while (true) {
            int i9 = i + i8;
            if (i9 >= i7 || (i5 = i2 + i8) >= iL || !this.a.e(i5, i9)) {
                break;
            }
            iArrK[2] = iArrK[2] + 1;
            i8++;
        }
        while (true) {
            int i10 = i + i8;
            if (i10 >= i7 || (i4 = i2 + i8) >= iL || this.a.e(i4, i10)) {
                break;
            }
            iArrK[3] = iArrK[3] + 1;
            i8++;
        }
        if (iArrK[3] == 0) {
            return false;
        }
        while (true) {
            int i11 = i + i8;
            if (i11 >= i7 || (i3 = i2 + i8) >= iL || !this.a.e(i3, i11)) {
                break;
            }
            iArrK[4] = iArrK[4] + 1;
            i8++;
        }
        if (iArrK[4] == 0) {
            return false;
        }
        return j(iArrK);
    }

    public final float c(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        xl1 xl1Var = this.a;
        int iL = xl1Var.l();
        int[] iArrK = k();
        int i8 = i;
        while (i8 >= 0 && xl1Var.e(i8, i2)) {
            iArrK[2] = iArrK[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !xl1Var.e(i8, i2)) {
            int i9 = iArrK[1];
            if (i9 > i3) {
                break;
            }
            iArrK[1] = i9 + 1;
            i8--;
        }
        if (i8 >= 0 && iArrK[1] <= i3) {
            while (i8 >= 0 && xl1Var.e(i8, i2) && (i7 = iArrK[0]) <= i3) {
                iArrK[0] = i7 + 1;
                i8--;
            }
            if (iArrK[0] > i3) {
                return Float.NaN;
            }
            int i10 = i + 1;
            while (i10 < iL && xl1Var.e(i10, i2)) {
                iArrK[2] = iArrK[2] + 1;
                i10++;
            }
            if (i10 == iL) {
                return Float.NaN;
            }
            while (i10 < iL && !xl1Var.e(i10, i2) && (i6 = iArrK[3]) < i3) {
                iArrK[3] = i6 + 1;
                i10++;
            }
            if (i10 != iL && iArrK[3] < i3) {
                while (i10 < iL && xl1Var.e(i10, i2) && (i5 = iArrK[4]) < i3) {
                    iArrK[4] = i5 + 1;
                    i10++;
                }
                int i11 = iArrK[4];
                if (i11 < i3 && Math.abs(((((iArrK[0] + iArrK[1]) + iArrK[2]) + iArrK[3]) + i11) - i4) * 5 < i4 && i(iArrK)) {
                    return a(iArrK, i10);
                }
            }
        }
        return Float.NaN;
    }

    public final float d(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        xl1 xl1Var = this.a;
        int i8 = xl1Var.i();
        int[] iArrK = k();
        int i9 = i;
        while (i9 >= 0 && xl1Var.e(i2, i9)) {
            iArrK[2] = iArrK[2] + 1;
            i9--;
        }
        if (i9 < 0) {
            return Float.NaN;
        }
        while (i9 >= 0 && !xl1Var.e(i2, i9)) {
            int i10 = iArrK[1];
            if (i10 > i3) {
                break;
            }
            iArrK[1] = i10 + 1;
            i9--;
        }
        if (i9 >= 0 && iArrK[1] <= i3) {
            while (i9 >= 0 && xl1Var.e(i2, i9) && (i7 = iArrK[0]) <= i3) {
                iArrK[0] = i7 + 1;
                i9--;
            }
            if (iArrK[0] > i3) {
                return Float.NaN;
            }
            int i11 = i + 1;
            while (i11 < i8 && xl1Var.e(i2, i11)) {
                iArrK[2] = iArrK[2] + 1;
                i11++;
            }
            if (i11 == i8) {
                return Float.NaN;
            }
            while (i11 < i8 && !xl1Var.e(i2, i11) && (i6 = iArrK[3]) < i3) {
                iArrK[3] = i6 + 1;
                i11++;
            }
            if (i11 != i8 && iArrK[3] < i3) {
                while (i11 < i8 && xl1Var.e(i2, i11) && (i5 = iArrK[4]) < i3) {
                    iArrK[4] = i5 + 1;
                    i11++;
                }
                int i12 = iArrK[4];
                if (i12 < i3 && Math.abs(((((iArrK[0] + iArrK[1]) + iArrK[2]) + iArrK[3]) + i12) - i4) * 5 < i4 * 2 && i(iArrK)) {
                    return a(iArrK, i11);
                }
            }
        }
        return Float.NaN;
    }

    public final gr7 g(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        int i = this.a.i();
        int iL = this.a.l();
        int i2 = (i * 3) / 388;
        if (i2 < 3 || z) {
            i2 = 3;
        }
        int[] iArr = new int[5];
        int i3 = i2 - 1;
        boolean zM = false;
        while (i3 < i && !zM) {
            e(iArr);
            int i4 = 0;
            int i5 = 0;
            while (i4 < iL) {
                if (this.a.e(i4, i3)) {
                    if ((i5 & 1) == 1) {
                        i5++;
                    }
                    iArr[i5] = iArr[i5] + 1;
                } else if ((i5 & 1) != 0) {
                    iArr[i5] = iArr[i5] + 1;
                } else if (i5 != 4) {
                    i5++;
                    iArr[i5] = iArr[i5] + 1;
                } else if (i(iArr) && l(iArr, i3, i4)) {
                    if (this.c) {
                        zM = m();
                    } else {
                        int iH = h();
                        int i6 = iArr[2];
                        if (iH > i6) {
                            i3 += (iH - i6) - 2;
                            i4 = iL - 1;
                        }
                    }
                    e(iArr);
                    i2 = 2;
                    i5 = 0;
                } else {
                    f(iArr);
                    i5 = 3;
                }
                i4++;
            }
            if (i(iArr) && l(iArr, i3, iL)) {
                i2 = iArr[0];
                if (this.c) {
                    zM = m();
                }
            }
            i3 += i2;
        }
        er7[] er7VarArrN = n();
        v2h.e(er7VarArrN);
        return new gr7(er7VarArrN);
    }

    public final int h() {
        if (this.b.size() <= 1) {
            return 0;
        }
        er7 er7Var = null;
        for (er7 er7Var2 : this.b) {
            if (er7Var2.h() >= 2) {
                if (er7Var != null) {
                    this.c = true;
                    return ((int) (Math.abs(er7Var.c() - er7Var2.c()) - Math.abs(er7Var.d() - er7Var2.d()))) / 2;
                }
                er7Var = er7Var2;
            }
        }
        return 0;
    }

    public final int[] k() {
        e(this.d);
        return this.d;
    }

    public final boolean l(int[] iArr, int i, int i2) {
        int i3 = 0;
        int i4 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(iArr, i2);
        float fD = d(i, iA, iArr[2], i4);
        if (!Float.isNaN(fD)) {
            int i5 = (int) fD;
            float fC = c(iA, i5, iArr[2], i4);
            if (!Float.isNaN(fC) && b(i5, (int) fC)) {
                float f2 = i4 / 7.0f;
                while (true) {
                    if (i3 < this.b.size()) {
                        er7 er7Var = this.b.get(i3);
                        if (er7Var.f(f2, fD, fC)) {
                            this.b.set(i3, er7Var.g(fD, fC, f2));
                            break;
                        }
                        i3++;
                    } else {
                        er7 er7Var2 = new er7(fC, fD, f2);
                        this.b.add(er7Var2);
                        w2h w2hVar = this.e;
                        if (w2hVar != null) {
                            w2hVar.a(er7Var2);
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean m() {
        int size = this.b.size();
        float fAbs = 0.0f;
        int i = 0;
        float fI = 0.0f;
        for (er7 er7Var : this.b) {
            if (er7Var.h() >= 2) {
                i++;
                fI += er7Var.i();
            }
        }
        if (i < 3) {
            return false;
        }
        float f2 = fI / size;
        Iterator<er7> it = this.b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(it.next().i() - f2);
        }
        return fAbs <= fI * 0.05f;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final er7[] n() throws NotFoundException {
        int i;
        double d;
        double dAbs;
        if (this.b.size() < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        Iterator<er7> it = this.b.iterator();
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            if (it.next().h() < 2) {
                it.remove();
            }
        }
        Collections.sort(this.b, f);
        er7[] er7VarArr = new er7[3];
        double d2 = Double.MAX_VALUE;
        int i2 = 0;
        while (i2 < this.b.size() - i) {
            er7 er7Var = this.b.get(i2);
            float fI = er7Var.i();
            i2++;
            int i3 = i2;
            while (i3 < this.b.size() - 1) {
                er7 er7Var2 = this.b.get(i3);
                double dO = o(er7Var, er7Var2);
                i3++;
                int i4 = i;
                for (int i5 = i3; i5 < this.b.size(); i5++) {
                    er7 er7Var3 = this.b.get(i5);
                    if (er7Var3.i() <= 1.4f * fI) {
                        double dO2 = o(er7Var2, er7Var3);
                        double dO3 = o(er7Var, er7Var3);
                        if (dO < dO2) {
                            if (dO2 <= dO3) {
                                dO3 = dO2;
                                dO2 = dO3;
                            } else if (dO >= dO3) {
                                d = dO3;
                                dO3 = dO;
                                dAbs = Math.abs(dO2 - (dO3 * 2.0d)) + Math.abs(dO2 - (d * 2.0d));
                                if (dAbs >= d2) {
                                    er7VarArr[0] = er7Var;
                                    er7VarArr[1] = er7Var2;
                                    er7VarArr[i4] = er7Var3;
                                    d2 = dAbs;
                                }
                            }
                            d = dO;
                            dAbs = Math.abs(dO2 - (dO3 * 2.0d)) + Math.abs(dO2 - (d * 2.0d));
                            if (dAbs >= d2) {
                            }
                        } else {
                            if (dO2 >= dO3) {
                                d = dO3;
                                dO3 = dO2;
                            } else if (dO < dO3) {
                                d = dO2;
                                dO2 = dO3;
                                dO3 = dO;
                                dAbs = Math.abs(dO2 - (dO3 * 2.0d)) + Math.abs(dO2 - (d * 2.0d));
                                if (dAbs >= d2) {
                                }
                            } else {
                                d = dO2;
                            }
                            dO2 = dO;
                            dAbs = Math.abs(dO2 - (dO3 * 2.0d)) + Math.abs(dO2 - (d * 2.0d));
                            if (dAbs >= d2) {
                            }
                        }
                    }
                }
                i = i4;
            }
        }
        if (d2 != Double.MAX_VALUE) {
            return er7VarArr;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
