package com.oplus.aiunit.vision;

import com.google.zxing.NotFoundException;

/* loaded from: classes9.dex */
public final class iz1 {
    public final xl1 a;
    public final v2h b;
    public final v2h c;
    public final v2h d;
    public final v2h e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public iz1(xl1 xl1Var, v2h v2hVar, v2h v2hVar2, v2h v2hVar3, v2h v2hVar4) throws NotFoundException {
        boolean z = v2hVar == null || v2hVar2 == null;
        boolean z2 = v2hVar3 == null || v2hVar4 == null;
        if (z && z2) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (z) {
            v2hVar = new v2h(0.0f, v2hVar3.d());
            v2hVar2 = new v2h(0.0f, v2hVar4.d());
        } else if (z2) {
            v2hVar3 = new v2h(xl1Var.l() - 1, v2hVar.d());
            v2hVar4 = new v2h(xl1Var.l() - 1, v2hVar2.d());
        }
        this.a = xl1Var;
        this.b = v2hVar;
        this.c = v2hVar2;
        this.d = v2hVar3;
        this.e = v2hVar4;
        this.f = (int) Math.min(v2hVar.c(), v2hVar2.c());
        this.g = (int) Math.max(v2hVar3.c(), v2hVar4.c());
        this.h = (int) Math.min(v2hVar.d(), v2hVar3.d());
        this.i = (int) Math.max(v2hVar2.d(), v2hVar4.d());
    }

    public static iz1 j(iz1 iz1Var, iz1 iz1Var2) throws NotFoundException {
        return iz1Var == null ? iz1Var2 : iz1Var2 == null ? iz1Var : new iz1(iz1Var.a, iz1Var.b, iz1Var.c, iz1Var2.d, iz1Var2.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public iz1 a(int i, int i2, boolean z) throws NotFoundException {
        v2h v2hVar;
        v2h v2hVar2;
        v2h v2hVar3;
        v2h v2hVar4;
        v2h v2hVar5 = this.b;
        v2h v2hVar6 = this.c;
        v2h v2hVar7 = this.d;
        v2h v2hVar8 = this.e;
        if (i > 0) {
            v2h v2hVar9 = z ? v2hVar5 : v2hVar7;
            int iD = ((int) v2hVar9.d()) - i;
            if (iD < 0) {
                iD = 0;
            }
            v2h v2hVar10 = new v2h(v2hVar9.c(), iD);
            if (!z) {
                v2hVar2 = v2hVar10;
                v2hVar = v2hVar5;
                if (i2 <= 0) {
                    v2h v2hVar11 = z ? this.c : this.e;
                    int iD2 = ((int) v2hVar11.d()) + i2;
                    if (iD2 >= this.a.i()) {
                        iD2 = this.a.i() - 1;
                    }
                    v2h v2hVar12 = new v2h(v2hVar11.c(), iD2);
                    if (!z) {
                        v2hVar4 = v2hVar12;
                        v2hVar3 = v2hVar6;
                        return new iz1(this.a, v2hVar, v2hVar3, v2hVar2, v2hVar4);
                    }
                    v2hVar3 = v2hVar12;
                } else {
                    v2hVar3 = v2hVar6;
                }
                v2hVar4 = v2hVar8;
                return new iz1(this.a, v2hVar, v2hVar3, v2hVar2, v2hVar4);
            }
            v2hVar = v2hVar10;
        } else {
            v2hVar = v2hVar5;
        }
        v2hVar2 = v2hVar7;
        if (i2 <= 0) {
        }
        v2hVar4 = v2hVar8;
        return new iz1(this.a, v2hVar, v2hVar3, v2hVar2, v2hVar4);
    }

    public v2h b() {
        return this.c;
    }

    public v2h c() {
        return this.e;
    }

    public int d() {
        return this.g;
    }

    public int e() {
        return this.i;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.h;
    }

    public v2h h() {
        return this.b;
    }

    public v2h i() {
        return this.d;
    }

    public iz1(iz1 iz1Var) {
        this.a = iz1Var.a;
        this.b = iz1Var.b;
        this.c = iz1Var.c;
        this.d = iz1Var.d;
        this.e = iz1Var.e;
        this.f = iz1Var.f;
        this.g = iz1Var.g;
        this.h = iz1Var.h;
        this.i = iz1Var.i;
    }
}
