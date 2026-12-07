package com.oplus.aiunit.vision;

import com.google.zxing.NotFoundException;

/* loaded from: classes9.dex */
public final class hp5 {
    public final xl1 a;
    public final app b;

    public hp5(xl1 xl1Var) throws NotFoundException {
        this.a = xl1Var;
        this.b = new app(xl1Var);
    }

    public static v2h f(v2h v2hVar, float f, float f2) {
        float fC = v2hVar.c();
        float fD = v2hVar.d();
        return new v2h(fC < f ? fC - 1.0f : fC + 1.0f, fD < f2 ? fD - 1.0f : fD + 1.0f);
    }

    public static xl1 g(xl1 xl1Var, v2h v2hVar, v2h v2hVar2, v2h v2hVar3, v2h v2hVar4, int i, int i2) throws NotFoundException {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return uj8.b().c(xl1Var, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, v2hVar.c(), v2hVar.d(), v2hVar4.c(), v2hVar4.d(), v2hVar3.c(), v2hVar3.d(), v2hVar2.c(), v2hVar2.d());
    }

    public static v2h h(v2h v2hVar, v2h v2hVar2, int i) {
        float f = i + 1;
        return new v2h(v2hVar.c() + ((v2hVar2.c() - v2hVar.c()) / f), v2hVar.d() + ((v2hVar2.d() - v2hVar.d()) / f));
    }

    public final v2h a(v2h[] v2hVarArr) {
        v2h v2hVar = v2hVarArr[0];
        v2h v2hVar2 = v2hVarArr[1];
        v2h v2hVar3 = v2hVarArr[2];
        v2h v2hVar4 = v2hVarArr[3];
        int iJ = j(v2hVar, v2hVar4);
        v2h v2hVarH = h(v2hVar, v2hVar2, (j(v2hVar2, v2hVar4) + 1) * 4);
        v2h v2hVarH2 = h(v2hVar3, v2hVar2, (iJ + 1) * 4);
        int iJ2 = j(v2hVarH, v2hVar4);
        int iJ3 = j(v2hVarH2, v2hVar4);
        float f = iJ2 + 1;
        v2h v2hVar5 = new v2h(v2hVar4.c() + ((v2hVar3.c() - v2hVar2.c()) / f), v2hVar4.d() + ((v2hVar3.d() - v2hVar2.d()) / f));
        float f2 = iJ3 + 1;
        v2h v2hVar6 = new v2h(v2hVar4.c() + ((v2hVar.c() - v2hVar2.c()) / f2), v2hVar4.d() + ((v2hVar.d() - v2hVar2.d()) / f2));
        if (e(v2hVar5)) {
            if (!e(v2hVar6) || j(v2hVarH, v2hVar5) + j(v2hVarH2, v2hVar5) > j(v2hVarH, v2hVar6) + j(v2hVarH2, v2hVar6)) {
                return v2hVar5;
            }
        } else if (!e(v2hVar6)) {
            return null;
        }
        return v2hVar6;
    }

    public kp5 b() throws NotFoundException {
        int iMax;
        v2h[] v2hVarArrD = d(c(this.b.c()));
        v2h v2hVarA = a(v2hVarArrD);
        v2hVarArrD[3] = v2hVarA;
        if (v2hVarA == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        v2h[] v2hVarArrI = i(v2hVarArrD);
        v2h v2hVar = v2hVarArrI[0];
        v2h v2hVar2 = v2hVarArrI[1];
        v2h v2hVar3 = v2hVarArrI[2];
        v2h v2hVar4 = v2hVarArrI[3];
        int iJ = j(v2hVar, v2hVar4);
        int i = iJ + 1;
        int iJ2 = j(v2hVar3, v2hVar4);
        int i2 = iJ2 + 1;
        if ((i & 1) == 1) {
            i = iJ + 2;
        }
        if ((i2 & 1) == 1) {
            i2 = iJ2 + 2;
        }
        if (i * 4 >= i2 * 6 || i2 * 4 >= i * 6) {
            iMax = i;
        } else {
            iMax = Math.max(i, i2);
            i2 = iMax;
        }
        return new kp5(g(this.a, v2hVar, v2hVar2, v2hVar3, v2hVar4, iMax, i2), new v2h[]{v2hVar, v2hVar2, v2hVar3, v2hVar4});
    }

    public final v2h[] c(v2h[] v2hVarArr) {
        v2h v2hVar = v2hVarArr[0];
        v2h v2hVar2 = v2hVarArr[1];
        v2h v2hVar3 = v2hVarArr[3];
        v2h v2hVar4 = v2hVarArr[2];
        int iJ = j(v2hVar, v2hVar2);
        int iJ2 = j(v2hVar2, v2hVar3);
        int iJ3 = j(v2hVar3, v2hVar4);
        int iJ4 = j(v2hVar4, v2hVar);
        v2h[] v2hVarArr2 = {v2hVar4, v2hVar, v2hVar2, v2hVar3};
        if (iJ > iJ2) {
            v2hVarArr2[0] = v2hVar;
            v2hVarArr2[1] = v2hVar2;
            v2hVarArr2[2] = v2hVar3;
            v2hVarArr2[3] = v2hVar4;
            iJ = iJ2;
        }
        if (iJ > iJ3) {
            v2hVarArr2[0] = v2hVar2;
            v2hVarArr2[1] = v2hVar3;
            v2hVarArr2[2] = v2hVar4;
            v2hVarArr2[3] = v2hVar;
        } else {
            iJ3 = iJ;
        }
        if (iJ3 > iJ4) {
            v2hVarArr2[0] = v2hVar3;
            v2hVarArr2[1] = v2hVar4;
            v2hVarArr2[2] = v2hVar;
            v2hVarArr2[3] = v2hVar2;
        }
        return v2hVarArr2;
    }

    public final v2h[] d(v2h[] v2hVarArr) {
        v2h v2hVar = v2hVarArr[0];
        v2h v2hVar2 = v2hVarArr[1];
        v2h v2hVar3 = v2hVarArr[2];
        v2h v2hVar4 = v2hVarArr[3];
        int iJ = (j(v2hVar, v2hVar4) + 1) * 4;
        if (j(h(v2hVar2, v2hVar3, iJ), v2hVar) < j(h(v2hVar3, v2hVar2, iJ), v2hVar4)) {
            v2hVarArr[0] = v2hVar;
            v2hVarArr[1] = v2hVar2;
            v2hVarArr[2] = v2hVar3;
            v2hVarArr[3] = v2hVar4;
            return v2hVarArr;
        }
        v2hVarArr[0] = v2hVar2;
        v2hVarArr[1] = v2hVar3;
        v2hVarArr[2] = v2hVar4;
        v2hVarArr[3] = v2hVar;
        return v2hVarArr;
    }

    public final boolean e(v2h v2hVar) {
        return v2hVar.c() >= 0.0f && v2hVar.c() <= ((float) (this.a.l() - 1)) && v2hVar.d() > 0.0f && v2hVar.d() <= ((float) (this.a.i() - 1));
    }

    public final v2h[] i(v2h[] v2hVarArr) {
        v2h v2hVar = v2hVarArr[0];
        v2h v2hVar2 = v2hVarArr[1];
        v2h v2hVar3 = v2hVarArr[2];
        v2h v2hVar4 = v2hVarArr[3];
        int iJ = j(v2hVar, v2hVar4) + 1;
        v2h v2hVarH = h(v2hVar, v2hVar2, (j(v2hVar3, v2hVar4) + 1) * 4);
        v2h v2hVarH2 = h(v2hVar3, v2hVar2, iJ * 4);
        int iJ2 = j(v2hVarH, v2hVar4);
        int i = iJ2 + 1;
        int iJ3 = j(v2hVarH2, v2hVar4);
        int i2 = iJ3 + 1;
        if ((i & 1) == 1) {
            i = iJ2 + 2;
        }
        if ((i2 & 1) == 1) {
            i2 = iJ3 + 2;
        }
        float fC = (((v2hVar.c() + v2hVar2.c()) + v2hVar3.c()) + v2hVar4.c()) / 4.0f;
        float fD = (((v2hVar.d() + v2hVar2.d()) + v2hVar3.d()) + v2hVar4.d()) / 4.0f;
        v2h v2hVarF = f(v2hVar, fC, fD);
        v2h v2hVarF2 = f(v2hVar2, fC, fD);
        v2h v2hVarF3 = f(v2hVar3, fC, fD);
        v2h v2hVarF4 = f(v2hVar4, fC, fD);
        int i3 = i2 * 4;
        int i4 = i * 4;
        return new v2h[]{h(h(v2hVarF, v2hVarF2, i3), v2hVarF4, i4), h(h(v2hVarF2, v2hVarF, i3), v2hVarF3, i4), h(h(v2hVarF3, v2hVarF4, i3), v2hVarF2, i4), h(h(v2hVarF4, v2hVarF3, i3), v2hVarF, i4)};
    }

    public final int j(v2h v2hVar, v2h v2hVar2) {
        int iC = (int) v2hVar.c();
        int iD = (int) v2hVar.d();
        int iC2 = (int) v2hVar2.c();
        int iMin = Math.min(this.a.i() - 1, (int) v2hVar2.d());
        int i = 0;
        boolean z = Math.abs(iMin - iD) > Math.abs(iC2 - iC);
        if (z) {
            iD = iC;
            iC = iD;
            iMin = iC2;
            iC2 = iMin;
        }
        int iAbs = Math.abs(iC2 - iC);
        int iAbs2 = Math.abs(iMin - iD);
        int i2 = (-iAbs) / 2;
        int i3 = iD < iMin ? 1 : -1;
        int i4 = iC >= iC2 ? -1 : 1;
        boolean zE = this.a.e(z ? iD : iC, z ? iC : iD);
        while (iC != iC2) {
            boolean zE2 = this.a.e(z ? iD : iC, z ? iC : iD);
            if (zE2 != zE) {
                i++;
                zE = zE2;
            }
            i2 += iAbs2;
            if (i2 > 0) {
                if (iD == iMin) {
                    return i;
                }
                iD += i3;
                i2 -= iAbs;
            }
            iC += i4;
        }
        return i;
    }
}
