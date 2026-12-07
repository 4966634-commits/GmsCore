package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class fp5 extends ep5 {
    public final boolean c;

    public fp5(iz1 iz1Var, boolean z) {
        super(iz1Var);
        this.c = z;
    }

    public void g(z21 z21Var) {
        rc3[] rc3VarArrD = d();
        m();
        l(rc3VarArrD, z21Var);
        iz1 iz1VarA = a();
        v2h v2hVarH = this.c ? iz1VarA.h() : iz1VarA.i();
        v2h v2hVarB = this.c ? iz1VarA.b() : iz1VarA.c();
        int iE = e((int) v2hVarH.d());
        int iE2 = e((int) v2hVarB.d());
        int iC = -1;
        int i = 0;
        int iMax = 1;
        while (iE < iE2) {
            rc3 rc3Var = rc3VarArrD[iE];
            if (rc3Var != null) {
                int iC2 = rc3Var.c() - iC;
                if (iC2 == 0) {
                    i++;
                } else {
                    if (iC2 == 1) {
                        iMax = Math.max(iMax, i);
                        iC = rc3Var.c();
                    } else if (iC2 < 0 || rc3Var.c() >= z21Var.c() || iC2 > iE) {
                        rc3VarArrD[iE] = null;
                    } else {
                        if (iMax > 2) {
                            iC2 *= iMax - 2;
                        }
                        boolean z = iC2 >= iE;
                        for (int i2 = 1; i2 <= iC2 && !z; i2++) {
                            z = rc3VarArrD[iE - i2] != null;
                        }
                        if (z) {
                            rc3VarArrD[iE] = null;
                        } else {
                            iC = rc3Var.c();
                        }
                    }
                    i = 1;
                }
            }
            iE++;
        }
    }

    public final void h(z21 z21Var) {
        iz1 iz1VarA = a();
        v2h v2hVarH = this.c ? iz1VarA.h() : iz1VarA.i();
        v2h v2hVarB = this.c ? iz1VarA.b() : iz1VarA.c();
        int iE = e((int) v2hVarB.d());
        rc3[] rc3VarArrD = d();
        int iC = -1;
        int i = 0;
        int iMax = 1;
        for (int iE2 = e((int) v2hVarH.d()); iE2 < iE; iE2++) {
            rc3 rc3Var = rc3VarArrD[iE2];
            if (rc3Var != null) {
                rc3Var.j();
                int iC2 = rc3Var.c() - iC;
                if (iC2 == 0) {
                    i++;
                } else {
                    if (iC2 == 1) {
                        iMax = Math.max(iMax, i);
                        iC = rc3Var.c();
                    } else if (rc3Var.c() >= z21Var.c()) {
                        rc3VarArrD[iE2] = null;
                    } else {
                        iC = rc3Var.c();
                    }
                    i = 1;
                }
            }
        }
    }

    public z21 i() {
        rc3[] rc3VarArrD = d();
        e31 e31Var = new e31();
        e31 e31Var2 = new e31();
        e31 e31Var3 = new e31();
        e31 e31Var4 = new e31();
        for (rc3 rc3Var : rc3VarArrD) {
            if (rc3Var != null) {
                rc3Var.j();
                int iE = rc3Var.e() % 30;
                int iC = rc3Var.c();
                if (!this.c) {
                    iC += 2;
                }
                int i = iC % 3;
                if (i == 0) {
                    e31Var2.b((iE * 3) + 1);
                } else if (i == 1) {
                    e31Var4.b(iE / 3);
                    e31Var3.b(iE % 3);
                } else if (i == 2) {
                    e31Var.b(iE + 1);
                }
            }
        }
        if (e31Var.a().length == 0 || e31Var2.a().length == 0 || e31Var3.a().length == 0 || e31Var4.a().length == 0 || e31Var.a()[0] < 1 || e31Var2.a()[0] + e31Var3.a()[0] < 3 || e31Var2.a()[0] + e31Var3.a()[0] > 90) {
            return null;
        }
        z21 z21Var = new z21(e31Var.a()[0], e31Var2.a()[0], e31Var3.a()[0], e31Var4.a()[0]);
        l(rc3VarArrD, z21Var);
        return z21Var;
    }

    public int[] j() {
        int iC;
        z21 z21VarI = i();
        if (z21VarI == null) {
            return null;
        }
        h(z21VarI);
        int iC2 = z21VarI.c();
        int[] iArr = new int[iC2];
        for (rc3 rc3Var : d()) {
            if (rc3Var != null && (iC = rc3Var.c()) < iC2) {
                iArr[iC] = iArr[iC] + 1;
            }
        }
        return iArr;
    }

    public boolean k() {
        return this.c;
    }

    public final void l(rc3[] rc3VarArr, z21 z21Var) {
        for (int i = 0; i < rc3VarArr.length; i++) {
            rc3 rc3Var = rc3VarArr[i];
            if (rc3Var != null) {
                int iE = rc3Var.e() % 30;
                int iC = rc3Var.c();
                if (iC > z21Var.c()) {
                    rc3VarArr[i] = null;
                } else {
                    if (!this.c) {
                        iC += 2;
                    }
                    int i2 = iC % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2 && iE + 1 != z21Var.a()) {
                                rc3VarArr[i] = null;
                            }
                        } else if (iE / 3 != z21Var.b() || iE % 3 != z21Var.d()) {
                            rc3VarArr[i] = null;
                        }
                    } else if ((iE * 3) + 1 != z21Var.e()) {
                        rc3VarArr[i] = null;
                    }
                }
            }
        }
    }

    public final void m() {
        for (rc3 rc3Var : d()) {
            if (rc3Var != null) {
                rc3Var.j();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ep5
    public String toString() {
        return "IsLeft: " + this.c + '\n' + super.toString();
    }
}
