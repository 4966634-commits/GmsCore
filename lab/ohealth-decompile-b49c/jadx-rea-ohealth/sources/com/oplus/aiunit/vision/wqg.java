package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class wqg {
    public final xc8 a;
    public final List<yc8> b;

    public wqg(xc8 xc8Var) {
        this.a = xc8Var;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new yc8(xc8Var, new int[]{1}));
    }

    public final yc8 a(int i) {
        if (i >= this.b.size()) {
            List<yc8> list = this.b;
            yc8 yc8VarI = list.get(list.size() - 1);
            for (int size = this.b.size(); size <= i; size++) {
                xc8 xc8Var = this.a;
                yc8VarI = yc8VarI.i(new yc8(xc8Var, new int[]{1, xc8Var.c((size - 1) + xc8Var.d())}));
                this.b.add(yc8VarI);
            }
        }
        return this.b.get(i);
    }

    public void b(int[] iArr, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        yc8 yc8VarA = a(i);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrE = new yc8(this.a, iArr2).j(i, 1).b(yc8VarA)[1].e();
        int length2 = i - iArrE.length;
        for (int i2 = 0; i2 < length2; i2++) {
            iArr[length + i2] = 0;
        }
        System.arraycopy(iArrE, 0, iArr, length + length2, iArrE.length);
    }
}
