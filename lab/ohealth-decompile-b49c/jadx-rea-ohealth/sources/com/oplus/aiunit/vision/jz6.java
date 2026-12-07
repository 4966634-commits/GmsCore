package com.oplus.aiunit.vision;

import com.google.zxing.ChecksumException;

/* loaded from: classes9.dex */
public final class jz6 {
    public final hdc a = hdc.f;

    public int a(int[] iArr, int i, int[] iArr2) throws ChecksumException {
        idc idcVar = new idc(this.a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int iB = idcVar.b(this.a.c(i2));
            iArr3[i - i2] = iB;
            if (iB != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        idc idcVarD = this.a.d();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int iC = this.a.c((iArr.length - 1) - i3);
                hdc hdcVar = this.a;
                idcVarD = idcVarD.g(new idc(hdcVar, new int[]{hdcVar.j(0, iC), 1}));
            }
        }
        idc[] idcVarArrD = d(this.a.b(i, 1), new idc(this.a, iArr3), i);
        idc idcVar2 = idcVarArrD[0];
        idc idcVar3 = idcVarArrD[1];
        int[] iArrB = b(idcVar2);
        int[] iArrC = c(idcVar3, idcVar2, iArrB);
        for (int i4 = 0; i4 < iArrB.length; i4++) {
            int length = (iArr.length - 1) - this.a.h(iArrB[i4]);
            if (length < 0) {
                throw ChecksumException.getChecksumInstance();
            }
            iArr[length] = this.a.j(iArr[length], iArrC[i4]);
        }
        return iArrB.length;
    }

    public final int[] b(idc idcVar) throws ChecksumException {
        int iD = idcVar.d();
        int[] iArr = new int[iD];
        int i = 0;
        for (int i2 = 1; i2 < this.a.e() && i < iD; i2++) {
            if (idcVar.b(i2) == 0) {
                iArr[i] = this.a.g(i2);
                i++;
            }
        }
        if (i == iD) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    public final int[] c(idc idcVar, idc idcVar2, int[] iArr) {
        int iD = idcVar2.d();
        if (iD < 1) {
            return new int[0];
        }
        int[] iArr2 = new int[iD];
        for (int i = 1; i <= iD; i++) {
            iArr2[iD - i] = this.a.i(i, idcVar2.c(i));
        }
        idc idcVar3 = new idc(this.a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int iG = this.a.g(iArr[i2]);
            iArr3[i2] = this.a.i(this.a.j(0, idcVar.b(iG)), this.a.g(idcVar3.b(iG)));
        }
        return iArr3;
    }

    public final idc[] d(idc idcVar, idc idcVar2, int i) throws ChecksumException {
        if (idcVar.d() < idcVar2.d()) {
            idcVar2 = idcVar;
            idcVar = idcVar2;
        }
        idc idcVarF = this.a.f();
        idc idcVarD = this.a.d();
        while (true) {
            idc idcVar3 = idcVar2;
            idcVar2 = idcVar;
            idcVar = idcVar3;
            idc idcVar4 = idcVarD;
            idc idcVar5 = idcVarF;
            idcVarF = idcVar4;
            if (idcVar.d() < i / 2) {
                int iC = idcVarF.c(0);
                if (iC == 0) {
                    throw ChecksumException.getChecksumInstance();
                }
                int iG = this.a.g(iC);
                return new idc[]{idcVarF.f(iG), idcVar.f(iG)};
            }
            if (idcVar.e()) {
                throw ChecksumException.getChecksumInstance();
            }
            idc idcVarF2 = this.a.f();
            int iG2 = this.a.g(idcVar.c(idcVar.d()));
            while (idcVar2.d() >= idcVar.d() && !idcVar2.e()) {
                int iD = idcVar2.d() - idcVar.d();
                int i2 = this.a.i(idcVar2.c(idcVar2.d()), iG2);
                idcVarF2 = idcVarF2.a(this.a.b(iD, i2));
                idcVar2 = idcVar2.j(idcVar.h(iD, i2));
            }
            idcVarD = idcVarF2.g(idcVarF).j(idcVar5).i();
        }
    }
}
