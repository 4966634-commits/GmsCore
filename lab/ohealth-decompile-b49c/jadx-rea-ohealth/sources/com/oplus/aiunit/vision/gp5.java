package com.oplus.aiunit.vision;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import kotlin.text.Typography;

/* loaded from: classes9.dex */
public final class gp5 {
    public static final int[] g = {3808, 476, 2107, 1799};
    public final xl1 a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;

    public static final class a {
        public final int a;
        public final int b;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }
    }

    public static final class b {
        public final int a;
        public final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }

        public v2h c() {
            return new v2h(this.a, this.b);
        }

        public String toString() {
            return "<" + this.a + ' ' + this.b + Typography.greater;
        }
    }

    public gp5(xl1 xl1Var) {
        this.a = xl1Var;
    }

    public static float b(b bVar, b bVar2) {
        return nib.b(bVar.a(), bVar.b(), bVar2.a(), bVar2.b());
    }

    public static float c(v2h v2hVar, v2h v2hVar2) {
        return nib.a(v2hVar.c(), v2hVar.d(), v2hVar2.c(), v2hVar2.d());
    }

    public static v2h[] d(v2h[] v2hVarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float fC = v2hVarArr[0].c() - v2hVarArr[2].c();
        float fD = v2hVarArr[0].d() - v2hVarArr[2].d();
        float fC2 = (v2hVarArr[0].c() + v2hVarArr[2].c()) / 2.0f;
        float fD2 = (v2hVarArr[0].d() + v2hVarArr[2].d()) / 2.0f;
        float f2 = fC * f;
        float f3 = fD * f;
        v2h v2hVar = new v2h(fC2 + f2, fD2 + f3);
        v2h v2hVar2 = new v2h(fC2 - f2, fD2 - f3);
        float fC3 = v2hVarArr[1].c() - v2hVarArr[3].c();
        float fD3 = v2hVarArr[1].d() - v2hVarArr[3].d();
        float fC4 = (v2hVarArr[1].c() + v2hVarArr[3].c()) / 2.0f;
        float fD4 = (v2hVarArr[1].d() + v2hVarArr[3].d()) / 2.0f;
        float f4 = fC3 * f;
        float f5 = f * fD3;
        return new v2h[]{v2hVar, new v2h(fC4 + f4, fD4 + f5), v2hVar2, new v2h(fC4 - f4, fD4 - f5)};
    }

    public static a h(long j, boolean z) throws NotFoundException {
        int i;
        int i2;
        if (z) {
            i = 7;
            i2 = 2;
        } else {
            i = 10;
            i2 = 4;
        }
        int i3 = i - i2;
        int[] iArr = new int[i];
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iArr[i4] = ((int) j) & 15;
            j >>= 4;
        }
        try {
            int iA = new vqg(xc8.k).a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return new a(i5, iA);
        } catch (ReedSolomonException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public static int m(int[] iArr, int i) throws NotFoundException {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(g[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public hy0 a(boolean z) throws NotFoundException {
        v2h[] v2hVarArrF = f(k());
        if (z) {
            v2h v2hVar = v2hVarArrF[0];
            v2hVarArrF[0] = v2hVarArrF[2];
            v2hVarArrF[2] = v2hVar;
        }
        int iE = e(v2hVarArrF);
        xl1 xl1Var = this.a;
        int i = this.f;
        return new hy0(q(xl1Var, v2hVarArrF[i % 4], v2hVarArrF[(i + 1) % 4], v2hVarArrF[(i + 2) % 4], v2hVarArrF[(i + 3) % 4]), l(v2hVarArrF), this.b, this.d, this.c, iE);
    }

    public final int e(v2h[] v2hVarArr) throws NotFoundException {
        long j;
        long j2;
        if (!o(v2hVarArr[0]) || !o(v2hVarArr[1]) || !o(v2hVarArr[2]) || !o(v2hVarArr[3])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i = this.e * 2;
        int[] iArr = {r(v2hVarArr[0], v2hVarArr[1], i), r(v2hVarArr[1], v2hVarArr[2], i), r(v2hVarArr[2], v2hVarArr[3], i), r(v2hVarArr[3], v2hVarArr[0], i)};
        this.f = m(iArr, i);
        long j3 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[(this.f + i2) % 4];
            if (this.b) {
                j = j3 << 7;
                j2 = (i3 >> 1) & 127;
            } else {
                j = j3 << 10;
                j2 = ((i3 >> 2) & 992) + ((i3 >> 1) & 31);
            }
            j3 = j + j2;
        }
        a aVarH = h(j3, this.b);
        int iA = aVarH.a();
        if (this.b) {
            this.c = (iA >> 6) + 1;
            this.d = (iA & 63) + 1;
        } else {
            this.c = (iA >> 11) + 1;
            this.d = (iA & 2047) + 1;
        }
        return aVarH.b();
    }

    public final v2h[] f(b bVar) throws NotFoundException {
        this.e = 1;
        b bVar2 = bVar;
        b bVar3 = bVar2;
        b bVar4 = bVar3;
        boolean z = true;
        while (this.e < 9) {
            b bVarJ = j(bVar, z, 1, -1);
            b bVarJ2 = j(bVar2, z, 1, 1);
            b bVarJ3 = j(bVar3, z, -1, 1);
            b bVarJ4 = j(bVar4, z, -1, -1);
            if (this.e > 2) {
                double dB = (b(bVarJ4, bVarJ) * this.e) / (b(bVar4, bVar) * (this.e + 2));
                if (dB < 0.75d || dB > 1.25d || !p(bVarJ, bVarJ2, bVarJ3, bVarJ4)) {
                    break;
                }
            }
            z = !z;
            this.e++;
            bVar4 = bVarJ4;
            bVar = bVarJ;
            bVar2 = bVarJ2;
            bVar3 = bVarJ3;
        }
        int i = this.e;
        if (i != 5 && i != 7) {
            throw NotFoundException.getNotFoundInstance();
        }
        this.b = i == 5;
        return d(new v2h[]{new v2h(bVar.a() + 0.5f, bVar.b() - 0.5f), new v2h(bVar2.a() + 0.5f, bVar2.b() + 0.5f), new v2h(bVar3.a() - 0.5f, bVar3.b() + 0.5f), new v2h(bVar4.a() - 0.5f, bVar4.b() - 0.5f)}, (r14 * 2) - 3, this.e * 2);
    }

    public final int g(b bVar, b bVar2) {
        float fB = b(bVar, bVar2);
        if (fB == 0.0f) {
            return 0;
        }
        float fA = (bVar2.a() - bVar.a()) / fB;
        float fB2 = (bVar2.b() - bVar.b()) / fB;
        float fA2 = bVar.a();
        float fB3 = bVar.b();
        boolean zE = this.a.e(bVar.a(), bVar.b());
        int iFloor = (int) Math.floor(fB);
        int i = 0;
        for (int i2 = 0; i2 < iFloor; i2++) {
            if (this.a.e(nib.c(fA2), nib.c(fB3)) != zE) {
                i++;
            }
            fA2 += fA;
            fB3 += fB2;
        }
        float f = i / fB;
        if (f <= 0.1f || f >= 0.9f) {
            return (f <= 0.1f) == zE ? 1 : -1;
        }
        return 0;
    }

    public final int i() {
        if (this.b) {
            return (this.c * 4) + 11;
        }
        int i = this.c;
        return (i * 4) + ((((i * 2) + 6) / 15) * 2) + 15;
    }

    public final b j(b bVar, boolean z, int i, int i2) {
        int iA = bVar.a() + i;
        int iB = bVar.b();
        while (true) {
            iB += i2;
            if (!n(iA, iB) || this.a.e(iA, iB) != z) {
                break;
            }
            iA += i;
        }
        int i3 = iA - i;
        int i4 = iB - i2;
        while (n(i3, i4) && this.a.e(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (n(i5, i4) && this.a.e(i5, i4) == z) {
            i4 += i2;
        }
        return new b(i5, i4 - i2);
    }

    public final b k() {
        v2h v2hVarC;
        v2h v2hVar;
        v2h v2hVar2;
        v2h v2hVar3;
        v2h v2hVarC2;
        v2h v2hVarC3;
        v2h v2hVarC4;
        v2h v2hVarC5;
        try {
            v2h[] v2hVarArrC = new app(this.a).c();
            v2hVar2 = v2hVarArrC[0];
            v2hVar3 = v2hVarArrC[1];
            v2hVar = v2hVarArrC[2];
            v2hVarC = v2hVarArrC[3];
        } catch (NotFoundException unused) {
            int iL = this.a.l() / 2;
            int i = this.a.i() / 2;
            int i2 = iL + 7;
            int i3 = i - 7;
            v2h v2hVarC6 = j(new b(i2, i3), false, 1, -1).c();
            int i4 = i + 7;
            v2h v2hVarC7 = j(new b(i2, i4), false, 1, 1).c();
            int i5 = iL - 7;
            v2h v2hVarC8 = j(new b(i5, i4), false, -1, 1).c();
            v2hVarC = j(new b(i5, i3), false, -1, -1).c();
            v2hVar = v2hVarC8;
            v2hVar2 = v2hVarC6;
            v2hVar3 = v2hVarC7;
        }
        int iC = nib.c((((v2hVar2.c() + v2hVarC.c()) + v2hVar3.c()) + v2hVar.c()) / 4.0f);
        int iC2 = nib.c((((v2hVar2.d() + v2hVarC.d()) + v2hVar3.d()) + v2hVar.d()) / 4.0f);
        try {
            v2h[] v2hVarArrC2 = new app(this.a, 15, iC, iC2).c();
            v2hVarC2 = v2hVarArrC2[0];
            v2hVarC3 = v2hVarArrC2[1];
            v2hVarC4 = v2hVarArrC2[2];
            v2hVarC5 = v2hVarArrC2[3];
        } catch (NotFoundException unused2) {
            int i6 = iC + 7;
            int i7 = iC2 - 7;
            v2hVarC2 = this.j(new b(i6, i7), false, 1, -1).c();
            int i8 = iC2 + 7;
            v2hVarC3 = this.j(new b(i6, i8), false, 1, 1).c();
            int i9 = iC - 7;
            v2hVarC4 = this.j(new b(i9, i8), false, -1, 1).c();
            v2hVarC5 = this.j(new b(i9, i7), false, -1, -1).c();
        }
        return new b(nib.c((((v2hVarC2.c() + v2hVarC5.c()) + v2hVarC3.c()) + v2hVarC4.c()) / 4.0f), nib.c((((v2hVarC2.d() + v2hVarC5.d()) + v2hVarC3.d()) + v2hVarC4.d()) / 4.0f));
    }

    public final v2h[] l(v2h[] v2hVarArr) {
        return d(v2hVarArr, this.e * 2, i());
    }

    public final boolean n(int i, int i2) {
        return i >= 0 && i < this.a.l() && i2 >= 0 && i2 < this.a.i();
    }

    public final boolean o(v2h v2hVar) {
        return n(nib.c(v2hVar.c()), nib.c(v2hVar.d()));
    }

    public final boolean p(b bVar, b bVar2, b bVar3, b bVar4) {
        b bVar5 = new b(Math.max(0, bVar.a() - 3), Math.min(this.a.i() - 1, bVar.b() + 3));
        b bVar6 = new b(Math.max(0, bVar2.a() - 3), Math.max(0, bVar2.b() - 3));
        b bVar7 = new b(Math.min(this.a.l() - 1, bVar3.a() + 3), Math.max(0, Math.min(this.a.i() - 1, bVar3.b() - 3)));
        b bVar8 = new b(Math.min(this.a.l() - 1, bVar4.a() + 3), Math.min(this.a.i() - 1, bVar4.b() + 3));
        int iG = g(bVar8, bVar5);
        return iG != 0 && g(bVar5, bVar6) == iG && g(bVar6, bVar7) == iG && g(bVar7, bVar8) == iG;
    }

    public final xl1 q(xl1 xl1Var, v2h v2hVar, v2h v2hVar2, v2h v2hVar3, v2h v2hVar4) throws NotFoundException {
        uj8 uj8VarB = uj8.b();
        int i = i();
        float f = i / 2.0f;
        int i2 = this.e;
        float f2 = f - i2;
        float f3 = f + i2;
        return uj8VarB.c(xl1Var, i, i, f2, f2, f3, f2, f3, f3, f2, f3, v2hVar.c(), v2hVar.d(), v2hVar2.c(), v2hVar2.d(), v2hVar3.c(), v2hVar3.d(), v2hVar4.c(), v2hVar4.d());
    }

    public final int r(v2h v2hVar, v2h v2hVar2, int i) {
        float fC = c(v2hVar, v2hVar2);
        float f = fC / i;
        float fC2 = v2hVar.c();
        float fD = v2hVar.d();
        float fC3 = ((v2hVar2.c() - v2hVar.c()) * f) / fC;
        float fD2 = (f * (v2hVar2.d() - v2hVar.d())) / fC;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.a.e(nib.c((f2 * fC3) + fC2), nib.c((f2 * fD2) + fD))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }
}
