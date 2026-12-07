package com.oplus.aiunit.vision;

import com.google.zxing.NotFoundException;

/* loaded from: classes9.dex */
public final class app {
    public final xl1 a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public app(xl1 xl1Var) throws NotFoundException {
        this(xl1Var, 10, xl1Var.l() / 2, xl1Var.i() / 2);
    }

    public final v2h[] a(v2h v2hVar, v2h v2hVar2, v2h v2hVar3, v2h v2hVar4) {
        float fC = v2hVar.c();
        float fD = v2hVar.d();
        float fC2 = v2hVar2.c();
        float fD2 = v2hVar2.d();
        float fC3 = v2hVar3.c();
        float fD3 = v2hVar3.d();
        float fC4 = v2hVar4.c();
        float fD4 = v2hVar4.d();
        return fC < ((float) this.c) / 2.0f ? new v2h[]{new v2h(fC4 - 1.0f, fD4 + 1.0f), new v2h(fC2 + 1.0f, fD2 + 1.0f), new v2h(fC3 - 1.0f, fD3 - 1.0f), new v2h(fC + 1.0f, fD - 1.0f)} : new v2h[]{new v2h(fC4 + 1.0f, fD4 + 1.0f), new v2h(fC2 + 1.0f, fD2 - 1.0f), new v2h(fC3 - 1.0f, fD3 + 1.0f), new v2h(fC - 1.0f, fD - 1.0f)};
    }

    public final boolean b(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.a.e(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.a.e(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }

    public v2h[] c() throws NotFoundException {
        int i = this.d;
        int i2 = this.e;
        int i3 = this.g;
        int i4 = this.f;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = true;
        while (z6) {
            boolean z7 = false;
            boolean zB = true;
            while (true) {
                if ((!zB && z2) || i2 >= this.c) {
                    break;
                }
                zB = b(i3, i4, i2, false);
                if (zB) {
                    i2++;
                    z2 = true;
                    z7 = true;
                } else if (!z2) {
                    i2++;
                }
            }
            if (i2 < this.c) {
                boolean zB2 = true;
                while (true) {
                    if ((!zB2 && z3) || i4 >= this.b) {
                        break;
                    }
                    zB2 = b(i, i2, i4, true);
                    if (zB2) {
                        i4++;
                        z3 = true;
                        z7 = true;
                    } else if (!z3) {
                        i4++;
                    }
                }
                if (i4 < this.b) {
                    boolean zB3 = true;
                    while (true) {
                        if ((!zB3 && z4) || i < 0) {
                            break;
                        }
                        zB3 = b(i3, i4, i, false);
                        if (zB3) {
                            i--;
                            z4 = true;
                            z7 = true;
                        } else if (!z4) {
                            i--;
                        }
                    }
                    if (i >= 0) {
                        z6 = z7;
                        boolean zB4 = true;
                        while (true) {
                            if ((!zB4 && z5) || i3 < 0) {
                                break;
                            }
                            zB4 = b(i, i2, i3, true);
                            if (zB4) {
                                i3--;
                                z6 = true;
                                z5 = true;
                            } else if (!z5) {
                                i3--;
                            }
                        }
                        if (i3 < 0) {
                        }
                    }
                }
            }
            z = true;
            break;
        }
        if (z) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = i2 - i;
        v2h v2hVarD = null;
        v2h v2hVarD2 = null;
        for (int i6 = 1; v2hVarD2 == null && i6 < i5; i6++) {
            v2hVarD2 = d(i, i4 - i6, i + i6, i4);
        }
        if (v2hVarD2 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        v2h v2hVarD3 = null;
        for (int i7 = 1; v2hVarD3 == null && i7 < i5; i7++) {
            v2hVarD3 = d(i, i3 + i7, i + i7, i3);
        }
        if (v2hVarD3 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        v2h v2hVarD4 = null;
        for (int i8 = 1; v2hVarD4 == null && i8 < i5; i8++) {
            v2hVarD4 = d(i2, i3 + i8, i2 - i8, i3);
        }
        if (v2hVarD4 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        for (int i9 = 1; v2hVarD == null && i9 < i5; i9++) {
            v2hVarD = d(i2, i4 - i9, i2 - i9, i4);
        }
        if (v2hVarD != null) {
            return a(v2hVarD, v2hVarD2, v2hVarD4, v2hVarD3);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final v2h d(float f, float f2, float f3, float f4) {
        int iC = nib.c(nib.a(f, f2, f3, f4));
        float f5 = iC;
        float f6 = (f3 - f) / f5;
        float f7 = (f4 - f2) / f5;
        for (int i = 0; i < iC; i++) {
            float f8 = i;
            int iC2 = nib.c((f8 * f6) + f);
            int iC3 = nib.c((f8 * f7) + f2);
            if (this.a.e(iC2, iC3)) {
                return new v2h(iC2, iC3);
            }
        }
        return null;
    }

    public app(xl1 xl1Var, int i, int i2, int i3) throws NotFoundException {
        this.a = xl1Var;
        int i4 = xl1Var.i();
        this.b = i4;
        int iL = xl1Var.l();
        this.c = iL;
        int i5 = i / 2;
        int i6 = i2 - i5;
        this.d = i6;
        int i7 = i2 + i5;
        this.e = i7;
        int i8 = i3 - i5;
        this.g = i8;
        int i9 = i3 + i5;
        this.f = i9;
        if (i8 < 0 || i6 < 0 || i9 >= i4 || i7 >= iL) {
            throw NotFoundException.getNotFoundInstance();
        }
    }
}
