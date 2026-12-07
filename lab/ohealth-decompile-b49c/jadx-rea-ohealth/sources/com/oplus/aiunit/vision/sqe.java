package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class sqe implements rqe {
    @Override // com.oplus.aiunit.vision.rqe
    public double distance(double[] dArr, double[] dArr2) {
        double d = dArr[0] - dArr2[0];
        double d2 = dArr[1] - dArr2[1];
        double d3 = dArr[2] - dArr2[2];
        return (d * d) + (d2 * d2) + (d3 * d3);
    }

    @Override // com.oplus.aiunit.vision.rqe
    public double[] fromInt(int i) {
        double[] dArrJ = yg3.j(i);
        return new double[]{dArrJ[0], dArrJ[1], dArrJ[2]};
    }

    @Override // com.oplus.aiunit.vision.rqe
    public int toInt(double[] dArr) {
        return yg3.a(dArr[0], dArr[1], dArr[2]);
    }
}
