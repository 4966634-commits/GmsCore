package com.oplus.aiunit.vision;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.pdf417.decoder.DecodedBitStreamParser;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class u1e {
    public static final jz6 a = new jz6();

    public static iz1 a(fp5 fp5Var) throws NotFoundException {
        int[] iArrJ;
        if (fp5Var == null || (iArrJ = fp5Var.j()) == null) {
            return null;
        }
        int iP = p(iArrJ);
        int i = 0;
        int i2 = 0;
        for (int i3 : iArrJ) {
            i2 += iP - i3;
            if (i3 > 0) {
                break;
            }
        }
        rc3[] rc3VarArrD = fp5Var.d();
        for (int i4 = 0; i2 > 0 && rc3VarArrD[i4] == null; i4++) {
            i2--;
        }
        for (int length = iArrJ.length - 1; length >= 0; length--) {
            int i5 = iArrJ[length];
            i += iP - i5;
            if (i5 > 0) {
                break;
            }
        }
        for (int length2 = rc3VarArrD.length - 1; i > 0 && rc3VarArrD[length2] == null; length2--) {
            i--;
        }
        return fp5Var.a().a(i2, i, fp5Var.k());
    }

    public static void b(dp5 dp5Var, e31[][] e31VarArr) throws NotFoundException {
        e31 e31Var = e31VarArr[0][1];
        int[] iArrA = e31Var.a();
        int iJ = (dp5Var.j() * dp5Var.l()) - r(dp5Var.k());
        if (iArrA.length == 0) {
            if (iJ < 1 || iJ > 928) {
                throw NotFoundException.getNotFoundInstance();
            }
            e31Var.b(iJ);
            return;
        }
        if (iArrA[0] == iJ || iJ < 1 || iJ > 928) {
            return;
        }
        e31Var.b(iJ);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
    
        r0 = -r0;
        r8 = !r8;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(xl1 xl1Var, int i, int i2, boolean z, int i3, int i4) {
        int i5 = z ? -1 : 1;
        int i6 = 0;
        int i7 = i3;
        while (i6 < 2) {
            while (true) {
                if (z) {
                    if (i7 >= i) {
                        if (z == xl1Var.e(i7, i4)) {
                            if (Math.abs(i3 - i7) > 2) {
                                return i3;
                            }
                            i7 += i5;
                        }
                    }
                } else if (i7 < i2) {
                }
            }
        }
        return i7;
    }

    public static boolean d(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    public static int e(int[] iArr, int[] iArr2, int i) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return a.a(iArr, i, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    public static e31[][] f(dp5 dp5Var) {
        int iC;
        e31[][] e31VarArr = (e31[][]) Array.newInstance((Class<?>) e31.class, dp5Var.l(), dp5Var.j() + 2);
        for (e31[] e31VarArr2 : e31VarArr) {
            int i = 0;
            while (true) {
                if (i < e31VarArr2.length) {
                    e31VarArr2[i] = new e31();
                    i++;
                }
            }
        }
        int i2 = 0;
        for (ep5 ep5Var : dp5Var.o()) {
            if (ep5Var != null) {
                for (rc3 rc3Var : ep5Var.d()) {
                    if (rc3Var != null && (iC = rc3Var.c()) >= 0 && iC < e31VarArr.length) {
                        e31VarArr[iC][i2].b(rc3Var.e());
                    }
                }
            }
            i2++;
        }
        return e31VarArr;
    }

    public static o85 g(dp5 dp5Var) throws NotFoundException, ChecksumException, FormatException {
        e31[][] e31VarArrF = f(dp5Var);
        b(dp5Var, e31VarArrF);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[dp5Var.l() * dp5Var.j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < dp5Var.l(); i++) {
            int i2 = 0;
            while (i2 < dp5Var.j()) {
                int i3 = i2 + 1;
                int[] iArrA = e31VarArrF[i][i3].a();
                int iJ = (dp5Var.j() * i) + i2;
                if (iArrA.length == 0) {
                    arrayList.add(Integer.valueOf(iJ));
                } else if (iArrA.length == 1) {
                    iArr[iJ] = iArrA[0];
                } else {
                    arrayList3.add(Integer.valueOf(iJ));
                    arrayList2.add(iArrA);
                }
                i2 = i3;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return h(dp5Var.k(), iArr, q1e.b(arrayList), q1e.b(arrayList3), iArr2);
    }

    public static o85 h(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws ChecksumException, FormatException {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i2 = 100;
        while (true) {
            int i3 = i2 - 1;
            if (i2 <= 0) {
                throw ChecksumException.getChecksumInstance();
            }
            for (int i4 = 0; i4 < length; i4++) {
                iArr[iArr3[i4]] = iArr4[i4][iArr5[i4]];
            }
            try {
                return j(iArr, i, iArr2);
            } catch (ChecksumException unused) {
                if (length == 0) {
                    throw ChecksumException.getChecksumInstance();
                }
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        break;
                    }
                    int i6 = iArr5[i5];
                    if (i6 < iArr4[i5].length - 1) {
                        iArr5[i5] = i6 + 1;
                        break;
                    }
                    iArr5[i5] = 0;
                    if (i5 == length - 1) {
                        throw ChecksumException.getChecksumInstance();
                    }
                    i5++;
                }
                i2 = i3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o85 i(xl1 xl1Var, v2h v2hVar, v2h v2hVar2, v2h v2hVar3, v2h v2hVar4, int i, int i2) throws NotFoundException, ChecksumException, FormatException {
        fp5 fp5VarS;
        iz1 iz1Var;
        dp5 dp5VarV;
        ep5 fp5Var;
        ep5 ep5Var;
        int i3;
        rc3 rc3VarK;
        fp5 fp5Var2 = null;
        boolean z = true;
        iz1 iz1Var2 = new iz1(xl1Var, v2hVar, v2hVar2, v2hVar3, v2hVar4);
        fp5 fp5VarS2 = null;
        boolean z2 = true;
        while (true) {
            fp5VarS = v2hVar != null ? s(xl1Var, iz1Var2, v2hVar, true, i, i2) : fp5Var2;
            if (v2hVar3 != null) {
                fp5VarS2 = s(xl1Var, iz1Var2, v2hVar3, false, i, i2);
            }
            iz1Var = iz1Var2;
            dp5VarV = v(fp5VarS, fp5VarS2);
            if (dp5VarV == null) {
                throw NotFoundException.getNotFoundInstance();
            }
            iz1Var2 = dp5VarV.m();
            if (!z2 || iz1Var2 == null || (iz1Var2.g() >= iz1Var.g() && iz1Var2.e() <= iz1Var.e())) {
                break;
            }
            fp5Var2 = fp5VarS;
            z2 = false;
        }
        dp5VarV.p(iz1Var);
        int iJ = dp5VarV.j() + 1;
        dp5VarV.q(0, fp5VarS);
        dp5VarV.q(iJ, fp5VarS2);
        boolean z3 = fp5VarS != null;
        int i4 = i;
        int i5 = i2;
        int i6 = 1;
        while (i6 <= iJ) {
            int i7 = z3 ? i6 : iJ - i6;
            if (dp5VarV.n(i7) == null) {
                if (i7 == 0 || i7 == iJ) {
                    fp5Var = new fp5(iz1Var, i7 == 0 ? z : false);
                } else {
                    fp5Var = new ep5(iz1Var);
                }
                dp5VarV.q(i7, fp5Var);
                int i8 = -1;
                int iMin = i4;
                int iMax = i5;
                int iG = iz1Var.g();
                int i9 = -1;
                while (iG <= iz1Var.e()) {
                    int iT = t(dp5VarV, i7, iG, z3);
                    if (iT >= 0 && iT <= iz1Var.d()) {
                        ep5Var = fp5Var;
                        i3 = i8;
                        int i10 = iT;
                        rc3VarK = k(xl1Var, iz1Var.f(), iz1Var.d(), z3, i10, iG, iMin, iMax);
                        if (rc3VarK == null) {
                        }
                    } else if (i9 == i8) {
                        ep5Var = fp5Var;
                        i3 = i8;
                    } else {
                        iT = i9;
                        ep5Var = fp5Var;
                        i3 = i8;
                        int i102 = iT;
                        rc3VarK = k(xl1Var, iz1Var.f(), iz1Var.d(), z3, i102, iG, iMin, iMax);
                        if (rc3VarK == null) {
                            ep5Var.f(iG, rc3VarK);
                            iMin = Math.min(iMin, rc3VarK.f());
                            iMax = Math.max(iMax, rc3VarK.f());
                            i9 = i102;
                        }
                    }
                    iG++;
                    fp5Var = ep5Var;
                    i8 = i3;
                }
                i4 = iMin;
                i5 = iMax;
            }
            i6++;
            z = true;
        }
        return g(dp5VarV);
    }

    public static o85 j(int[] iArr, int i, int[] iArr2) throws ChecksumException, FormatException {
        if (iArr.length == 0) {
            throw FormatException.getFormatInstance();
        }
        int i2 = 1 << (i + 1);
        int iE = e(iArr, iArr2, i2);
        w(iArr, i2);
        o85 o85VarB = DecodedBitStreamParser.b(iArr, String.valueOf(i));
        o85VarB.n(Integer.valueOf(iE));
        o85VarB.m(Integer.valueOf(iArr2.length));
        return o85VarB;
    }

    public static rc3 k(xl1 xl1Var, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int iD;
        int iA;
        int iC = c(xl1Var, i, i2, z, i3, i4);
        int[] iArrQ = q(xl1Var, i, i2, z, iC, i4);
        if (iArrQ == null) {
            return null;
        }
        int iD2 = nib.d(iArrQ);
        if (z) {
            i7 = iC + iD2;
        } else {
            for (int i8 = 0; i8 < iArrQ.length / 2; i8++) {
                int i9 = iArrQ[i8];
                iArrQ[i8] = iArrQ[(iArrQ.length - 1) - i8];
                iArrQ[(iArrQ.length - 1) - i8] = i9;
            }
            iC -= iD2;
            i7 = iC;
        }
        if (d(iD2, i5, i6) && (iA = q1e.a((iD = p1e.d(iArrQ)))) != -1) {
            return new rc3(iC, i7, n(iD), iA);
        }
        return null;
    }

    public static z21 l(fp5 fp5Var, fp5 fp5Var2) {
        z21 z21VarI;
        z21 z21VarI2;
        if (fp5Var == null || (z21VarI = fp5Var.i()) == null) {
            if (fp5Var2 == null) {
                return null;
            }
            return fp5Var2.i();
        }
        if (fp5Var2 == null || (z21VarI2 = fp5Var2.i()) == null || z21VarI.a() == z21VarI2.a() || z21VarI.b() == z21VarI2.b() || z21VarI.c() == z21VarI2.c()) {
            return z21VarI;
        }
        return null;
    }

    public static int[] m(int i) {
        int[] iArr = new int[8];
        int i2 = 0;
        int i3 = 7;
        while (true) {
            int i4 = i & 1;
            if (i4 != i2) {
                i3--;
                if (i3 < 0) {
                    return iArr;
                }
                i2 = i4;
            }
            iArr[i3] = iArr[i3] + 1;
            i >>= 1;
        }
    }

    public static int n(int i) {
        return o(m(i));
    }

    public static int o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    public static int p(int[] iArr) {
        int iMax = -1;
        for (int i : iArr) {
            iMax = Math.max(iMax, i);
        }
        return iMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int[] q(xl1 xl1Var, int i, int i2, boolean z, int i3, int i4) {
        int[] iArr = new int[8];
        int i5 = z ? 1 : -1;
        int i6 = 0;
        boolean z2 = z;
        while (true) {
            if (!z) {
                if (i3 < i) {
                    break;
                }
            } else {
                if (i3 >= i2) {
                    break;
                }
                if (i6 >= 8) {
                    break;
                }
                if (xl1Var.e(i3, i4) == z2) {
                    iArr[i6] = iArr[i6] + 1;
                    i3 += i5;
                } else {
                    i6++;
                    z2 = !z2;
                }
            }
        }
        if (i6 != 8) {
            if (z) {
                i = i2;
            }
            if (i3 != i || i6 != 7) {
                return null;
            }
        }
        return iArr;
    }

    public static int r(int i) {
        return 2 << i;
    }

    public static fp5 s(xl1 xl1Var, iz1 iz1Var, v2h v2hVar, boolean z, int i, int i2) {
        fp5 fp5Var = new fp5(iz1Var, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int iC = (int) v2hVar.c();
            for (int iD = (int) v2hVar.d(); iD <= iz1Var.e() && iD >= iz1Var.g(); iD += i4) {
                rc3 rc3VarK = k(xl1Var, 0, xl1Var.l(), z, iC, iD, i, i2);
                if (rc3VarK != null) {
                    fp5Var.f(iD, rc3VarK);
                    iC = z ? rc3VarK.d() : rc3VarK.b();
                }
            }
            i3++;
        }
        return fp5Var;
    }

    public static int t(dp5 dp5Var, int i, int i2, boolean z) {
        int i3 = z ? 1 : -1;
        int i4 = i - i3;
        rc3 rc3VarB = u(dp5Var, i4) ? dp5Var.n(i4).b(i2) : null;
        if (rc3VarB != null) {
            return z ? rc3VarB.b() : rc3VarB.d();
        }
        rc3 rc3VarC = dp5Var.n(i).c(i2);
        if (rc3VarC != null) {
            return z ? rc3VarC.d() : rc3VarC.b();
        }
        if (u(dp5Var, i4)) {
            rc3VarC = dp5Var.n(i4).c(i2);
        }
        if (rc3VarC != null) {
            return z ? rc3VarC.b() : rc3VarC.d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!u(dp5Var, i)) {
                iz1 iz1VarM = dp5Var.m();
                return z ? iz1VarM.f() : iz1VarM.d();
            }
            for (rc3 rc3Var : dp5Var.n(i).d()) {
                if (rc3Var != null) {
                    return (z ? rc3Var.b() : rc3Var.d()) + (i3 * i5 * (rc3Var.b() - rc3Var.d()));
                }
            }
            i5++;
        }
    }

    public static boolean u(dp5 dp5Var, int i) {
        return i >= 0 && i <= dp5Var.j() + 1;
    }

    public static dp5 v(fp5 fp5Var, fp5 fp5Var2) throws NotFoundException {
        z21 z21VarL;
        if ((fp5Var == null && fp5Var2 == null) || (z21VarL = l(fp5Var, fp5Var2)) == null) {
            return null;
        }
        return new dp5(z21VarL, iz1.j(a(fp5Var), a(fp5Var2)));
    }

    public static void w(int[] iArr, int i) throws FormatException {
        if (iArr.length < 4) {
            throw FormatException.getFormatInstance();
        }
        int i2 = iArr[0];
        if (i2 > iArr.length) {
            throw FormatException.getFormatInstance();
        }
        if (i2 == 0) {
            if (i >= iArr.length) {
                throw FormatException.getFormatInstance();
            }
            iArr[0] = iArr.length - i;
        }
    }
}
