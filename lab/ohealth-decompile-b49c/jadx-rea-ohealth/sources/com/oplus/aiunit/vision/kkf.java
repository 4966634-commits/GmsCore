package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class kkf extends l8 {
    public static final int[] i = {1, 10, 34, 70, 126};
    public static final int[] j = {4, 20, 48, 81};
    public static final int[] k = {0, 161, 961, 2015, 2715};
    public static final int[] l = {0, 336, 1036, 1516};
    public static final int[] m = {8, 6, 4, 3, 1};
    public static final int[] n = {2, 4, 6, 8};
    public static final int[][] o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};
    public final List<w5e> g = new ArrayList();
    public final List<w5e> h = new ArrayList();

    public static void r(Collection<w5e> collection, w5e w5eVar) {
        if (w5eVar == null) {
            return;
        }
        for (w5e w5eVar2 : collection) {
            if (w5eVar2.b() == w5eVar.b()) {
                w5eVar2.e();
                return;
            }
        }
        collection.add(w5eVar);
    }

    public static boolean t(w5e w5eVar, w5e w5eVar2) {
        int iA = (w5eVar.a() + (w5eVar2.a() * 16)) % 79;
        int iC = (w5eVar.d().c() * 9) + w5eVar2.d().c();
        if (iC > 72) {
            iC--;
        }
        if (iC > 8) {
            iC--;
        }
        return iA == iC;
    }

    public static m2h u(w5e w5eVar, w5e w5eVar2) {
        String strValueOf = String.valueOf((w5eVar.b() * 4537077) + w5eVar2.b());
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(strValueOf);
        int i2 = 0;
        for (int i3 = 0; i3 < 13; i3++) {
            int iCharAt = sb.charAt(i3) - '0';
            if ((i3 & 1) == 0) {
                iCharAt *= 3;
            }
            i2 += iCharAt;
        }
        int i4 = 10 - (i2 % 10);
        if (i4 == 10) {
            i4 = 0;
        }
        sb.append(i4);
        v2h[] v2hVarArrA = w5eVar.d().a();
        v2h[] v2hVarArrA2 = w5eVar2.d().a();
        m2h m2hVar = new m2h(sb.toString(), null, new v2h[]{v2hVarArrA[0], v2hVarArrA[1], v2hVarArrA2[0], v2hVarArrA2[1]}, BarcodeFormat.RSS_14);
        m2hVar.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]e0");
        return m2hVar;
    }

    @Override // com.oplus.aiunit.vision.zgd
    public m2h c(int i2, ul1 ul1Var, Map<DecodeHintType, ?> map) throws NotFoundException {
        r(this.g, w(ul1Var, false, i2, map));
        ul1Var.p();
        r(this.h, w(ul1Var, true, i2, map));
        ul1Var.p();
        for (w5e w5eVar : this.g) {
            if (w5eVar.c() > 1) {
                for (w5e w5eVar2 : this.h) {
                    if (w5eVar2.c() > 1 && t(w5eVar, w5eVar2)) {
                        return u(w5eVar, w5eVar2);
                    }
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.oplus.aiunit.vision.zgd, com.oplus.aiunit.vision.ylf
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[PHI: r6 r7
  0x002a: PHI (r6v5 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002a: PHI (r7v5 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[PHI: r6 r7
  0x002d: PHI (r6v4 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002d: PHI (r7v4 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(boolean z, int i2) throws NotFoundException {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int iD = nib.d(m());
        int iD2 = nib.d(k());
        boolean z6 = true;
        if (z) {
            if (iD > 12) {
                z3 = true;
                z2 = false;
            } else if (iD < 4) {
                z2 = true;
                z3 = false;
            } else {
                z2 = false;
                z3 = false;
            }
            if (iD2 <= 12) {
                if (iD2 < 4) {
                    z4 = true;
                    z5 = false;
                } else {
                    z4 = false;
                    z5 = false;
                }
            }
            z5 = true;
            z4 = false;
        } else {
            if (iD > 11) {
                z3 = true;
                z2 = false;
            } else if (iD < 5) {
                z2 = true;
                z3 = false;
            } else {
                z2 = false;
                z3 = false;
            }
            if (iD2 <= 10) {
                if (iD2 < 4) {
                }
            }
            z5 = true;
            z4 = false;
        }
        int i3 = (iD + iD2) - i2;
        boolean z7 = (iD & 1) == z;
        boolean z8 = (iD2 & 1) == 1;
        if (i3 != -1) {
            if (i3 != 0) {
                if (i3 != 1) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (z7) {
                    if (z8) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z3 = true;
                } else {
                    if (!z8) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z5 = true;
                }
            } else if (z7) {
                if (!z8) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (iD < iD2) {
                    z5 = true;
                } else {
                    z4 = true;
                    z3 = true;
                }
            } else if (z8) {
                throw NotFoundException.getNotFoundInstance();
            }
            z6 = z2;
        } else if (z7) {
            if (z8) {
                throw NotFoundException.getNotFoundInstance();
            }
        } else {
            if (!z8) {
                throw NotFoundException.getNotFoundInstance();
            }
            z4 = true;
            z6 = z2;
        }
        if (z6) {
            if (z3) {
                throw NotFoundException.getNotFoundInstance();
            }
            l8.o(m(), n());
        }
        if (z3) {
            l8.h(m(), n());
        }
        if (z4) {
            if (z5) {
                throw NotFoundException.getNotFoundInstance();
            }
            l8.o(k(), n());
        }
        if (z5) {
            l8.h(k(), l());
        }
    }

    public final bw4 v(ul1 ul1Var, fr7 fr7Var, boolean z) throws NotFoundException {
        int[] iArrI = i();
        Arrays.fill(iArrI, 0);
        if (z) {
            zgd.g(ul1Var, fr7Var.b()[0], iArrI);
        } else {
            zgd.f(ul1Var, fr7Var.b()[1], iArrI);
            int i2 = 0;
            for (int length = iArrI.length - 1; i2 < length; length--) {
                int i3 = iArrI[i2];
                iArrI[i2] = iArrI[length];
                iArrI[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float fD = nib.d(iArrI) / i4;
        int[] iArrM = m();
        int[] iArrK = k();
        float[] fArrN = n();
        float[] fArrL = l();
        for (int i5 = 0; i5 < iArrI.length; i5++) {
            float f = iArrI[i5] / fD;
            int i6 = (int) (0.5f + f);
            if (i6 < 1) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                iArrM[i7] = i6;
                fArrN[i7] = f - i6;
            } else {
                iArrK[i7] = i6;
                fArrL[i7] = f - i6;
            }
        }
        s(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = iArrM.length - 1; length2 >= 0; length2--) {
            int i10 = iArrM[length2];
            i8 = (i8 * 9) + i10;
            i9 += i10;
        }
        int i11 = 0;
        int i12 = 0;
        for (int length3 = iArrK.length - 1; length3 >= 0; length3--) {
            int i13 = iArrK[length3];
            i11 = (i11 * 9) + i13;
            i12 += i13;
        }
        int i14 = i8 + (i11 * 3);
        if (!z) {
            if ((i12 & 1) != 0 || i12 > 10 || i12 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i15 = (10 - i12) / 2;
            int i16 = n[i15];
            return new bw4((mkf.b(iArrK, 9 - i16, false) * j[i15]) + mkf.b(iArrM, i16, true) + l[i15], i14);
        }
        if ((i9 & 1) != 0 || i9 > 12 || i9 < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i17 = (12 - i9) / 2;
        int i18 = m[i17];
        return new bw4((mkf.b(iArrM, i18, false) * i[i17]) + mkf.b(iArrK, 9 - i18, true) + k[i17], i14);
    }

    public final w5e w(ul1 ul1Var, boolean z, int i2, Map<DecodeHintType, ?> map) {
        try {
            fr7 fr7VarY = y(ul1Var, i2, z, x(ul1Var, z));
            w2h w2hVar = map == null ? null : (w2h) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            if (w2hVar != null) {
                int[] iArrB = fr7VarY.b();
                float fL = ((iArrB[0] + iArrB[1]) - 1) / 2.0f;
                if (z) {
                    fL = (ul1Var.l() - 1) - fL;
                }
                w2hVar.a(new v2h(fL, i2));
            }
            bw4 bw4VarV = v(ul1Var, fr7VarY, true);
            bw4 bw4VarV2 = v(ul1Var, fr7VarY, false);
            return new w5e((bw4VarV.b() * 1597) + bw4VarV2.b(), bw4VarV.a() + (bw4VarV2.a() * 4), fr7VarY);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public final int[] x(ul1 ul1Var, boolean z) throws NotFoundException {
        int[] iArrJ = j();
        iArrJ[0] = 0;
        iArrJ[1] = 0;
        iArrJ[2] = 0;
        iArrJ[3] = 0;
        int iL = ul1Var.l();
        int i2 = 0;
        boolean z2 = false;
        while (i2 < iL) {
            z2 = !ul1Var.g(i2);
            if (z == z2) {
                break;
            }
            i2++;
        }
        int i3 = 0;
        int i4 = i2;
        while (i2 < iL) {
            if (ul1Var.g(i2) != z2) {
                iArrJ[i3] = iArrJ[i3] + 1;
            } else {
                if (i3 != 3) {
                    i3++;
                } else {
                    if (l8.p(iArrJ)) {
                        return new int[]{i4, i2};
                    }
                    i4 += iArrJ[0] + iArrJ[1];
                    iArrJ[0] = iArrJ[2];
                    iArrJ[1] = iArrJ[3];
                    iArrJ[2] = 0;
                    iArrJ[3] = 0;
                    i3--;
                }
                iArrJ[i3] = 1;
                z2 = !z2;
            }
            i2++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final fr7 y(ul1 ul1Var, int i2, boolean z, int[] iArr) throws NotFoundException {
        int i3;
        boolean zG = ul1Var.g(iArr[0]);
        int i4 = iArr[0] - 1;
        while (i4 >= 0 && zG != ul1Var.g(i4)) {
            i4--;
        }
        int i5 = i4 + 1;
        int i6 = iArr[0] - i5;
        int[] iArrJ = j();
        System.arraycopy(iArrJ, 0, iArrJ, 1, iArrJ.length - 1);
        iArrJ[0] = i6;
        int iQ = l8.q(iArrJ, o);
        int iL = iArr[1];
        if (z) {
            int iL2 = (ul1Var.l() - 1) - i5;
            iL = (ul1Var.l() - 1) - iL;
            i3 = iL2;
        } else {
            i3 = i5;
        }
        return new fr7(iQ, new int[]{i5, iArr[1]}, i3, iL, i2);
    }
}
