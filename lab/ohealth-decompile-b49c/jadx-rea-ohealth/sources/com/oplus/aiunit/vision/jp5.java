package com.oplus.aiunit.vision;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import java.util.Map;

/* loaded from: classes9.dex */
public class jp5 {
    public final xl1 a;
    public w2h b;

    public jp5(xl1 xl1Var) {
        this.a = xl1Var;
    }

    public static int c(v2h v2hVar, v2h v2hVar2, v2h v2hVar3, float f) throws NotFoundException {
        int iC = (nib.c(v2h.b(v2hVar, v2hVar2) / f) + nib.c(v2h.b(v2hVar, v2hVar3) / f)) / 2;
        int i = iC + 7;
        int i2 = i & 3;
        if (i2 == 0) {
            return iC + 8;
        }
        if (i2 == 2) {
            return iC + 6;
        }
        if (i2 != 3) {
            return i;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static ree d(v2h v2hVar, v2h v2hVar2, v2h v2hVar3, v2h v2hVar4, int i) {
        float fC;
        float fD;
        float f;
        float f2 = i - 3.5f;
        if (v2hVar4 != null) {
            fC = v2hVar4.c();
            fD = v2hVar4.d();
            f = f2 - 3.0f;
        } else {
            fC = (v2hVar2.c() - v2hVar.c()) + v2hVar3.c();
            fD = (v2hVar2.d() - v2hVar.d()) + v2hVar3.d();
            f = f2;
        }
        return ree.b(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, v2hVar.c(), v2hVar.d(), v2hVar2.c(), v2hVar2.d(), fC, fD, v2hVar3.c(), v2hVar3.d());
    }

    public static xl1 h(xl1 xl1Var, ree reeVar, int i) throws NotFoundException {
        return uj8.b().d(xl1Var, i, i, reeVar);
    }

    public final float a(v2h v2hVar, v2h v2hVar2, v2h v2hVar3) {
        return (b(v2hVar, v2hVar2) + b(v2hVar, v2hVar3)) / 2.0f;
    }

    public final float b(v2h v2hVar, v2h v2hVar2) {
        float fJ = j((int) v2hVar.c(), (int) v2hVar.d(), (int) v2hVar2.c(), (int) v2hVar2.d());
        float fJ2 = j((int) v2hVar2.c(), (int) v2hVar2.d(), (int) v2hVar.c(), (int) v2hVar.d());
        return Float.isNaN(fJ) ? fJ2 / 7.0f : Float.isNaN(fJ2) ? fJ / 7.0f : (fJ + fJ2) / 14.0f;
    }

    public final kp5 e(Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.b = map == null ? null : (w2h) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        return g(new FinderPatternFinder(this.a, this.b).g(map));
    }

    public final t80 f(float f, int i, int i2, float f2) throws NotFoundException {
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        int iMin = Math.min(this.a.l() - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin < f3) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iMax2 = Math.max(0, i2 - i3);
        int iMin2 = Math.min(this.a.i() - 1, i2 + i3) - iMax2;
        if (iMin2 >= f3) {
            return new u80(this.a, iMax, iMax2, iMin, iMin2, f, this.b).c();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final kp5 g(gr7 gr7Var) throws NotFoundException, FormatException {
        t80 t80VarF;
        er7 er7VarB = gr7Var.b();
        er7 er7VarC = gr7Var.c();
        er7 er7VarA = gr7Var.a();
        float fA = a(er7VarB, er7VarC, er7VarA);
        if (fA < 1.0f) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iC = c(er7VarB, er7VarC, er7VarA, fA);
        tbo tboVarG = tbo.g(iC);
        int iE = tboVarG.e() - 7;
        if (tboVarG.d().length > 0) {
            float fC = (er7VarC.c() - er7VarB.c()) + er7VarA.c();
            float fD = (er7VarC.d() - er7VarB.d()) + er7VarA.d();
            float f = 1.0f - (3.0f / iE);
            int iC2 = (int) (er7VarB.c() + ((fC - er7VarB.c()) * f));
            int iD = (int) (er7VarB.d() + (f * (fD - er7VarB.d())));
            for (int i = 4; i <= 16; i <<= 1) {
                try {
                    t80VarF = f(fA, iC2, iD, i);
                    break;
                } catch (NotFoundException unused) {
                }
            }
            t80VarF = null;
        } else {
            t80VarF = null;
        }
        return new kp5(h(this.a, d(er7VarB, er7VarC, er7VarA, t80VarF, iC), iC), t80VarF == null ? new v2h[]{er7VarA, er7VarB, er7VarC} : new v2h[]{er7VarA, er7VarB, er7VarC, t80VarF});
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        if (r15 != r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0087, code lost:
    
        return com.oplus.aiunit.vision.nib.b(r5, r6, r1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        return Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float i(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        jp5 jp5Var;
        int i11;
        int i12 = 1;
        boolean z = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int iAbs = Math.abs(i7 - i5);
        int iAbs2 = Math.abs(i8 - i6);
        int i13 = 2;
        int i14 = (-iAbs) / 2;
        int i15 = i5 < i7 ? 1 : -1;
        int i16 = i6 < i8 ? 1 : -1;
        int i17 = i7 + i15;
        int i18 = i5;
        int i19 = i6;
        int i20 = 0;
        while (true) {
            if (i18 == i17) {
                i9 = i13;
                break;
            }
            int i21 = z ? i19 : i18;
            int i22 = z ? i18 : i19;
            boolean z2 = z;
            if (i20 == i12) {
                i10 = i12;
                i11 = iAbs;
                jp5Var = this;
            } else {
                i10 = 0;
                jp5Var = this;
                i11 = iAbs;
            }
            if (i10 == jp5Var.a.e(i21, i22)) {
                if (i20 == 2) {
                    return nib.b(i18, i19, i5, i6);
                }
                i20++;
            }
            i14 += iAbs2;
            if (i14 > 0) {
                if (i19 == i8) {
                    i9 = 2;
                    break;
                }
                i19 += i16;
                i14 -= i11;
            }
            i18 += i15;
            iAbs = i11;
            z = z2;
            i12 = 1;
            i13 = 2;
        }
    }

    public final float j(int i, int i2, int i3, int i4) {
        float fL;
        float fI;
        float fI2 = i(i, i2, i3, i4);
        int iL = i - (i3 - i);
        int i5 = 0;
        if (iL < 0) {
            fL = i / (i - iL);
            iL = 0;
        } else if (iL >= this.a.l()) {
            fL = ((this.a.l() - 1) - i) / (iL - i);
            iL = this.a.l() - 1;
        } else {
            fL = 1.0f;
        }
        float f = i2;
        int i6 = (int) (f - ((i4 - i2) * fL));
        if (i6 < 0) {
            fI = f / (i2 - i6);
        } else if (i6 >= this.a.i()) {
            fI = ((this.a.i() - 1) - i2) / (i6 - i2);
            i5 = this.a.i() - 1;
        } else {
            i5 = i6;
            fI = 1.0f;
        }
        return (fI2 + i(i, i2, (int) (i + ((iL - i) * fI)), i5)) - 1.0f;
    }
}
