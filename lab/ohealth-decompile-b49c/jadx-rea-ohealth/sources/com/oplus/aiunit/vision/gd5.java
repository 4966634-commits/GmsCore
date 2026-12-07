package com.oplus.aiunit.vision;

import com.google.zxing.NotFoundException;

/* loaded from: classes9.dex */
public final class gd5 extends uj8 {
    @Override // com.oplus.aiunit.vision.uj8
    public xl1 c(xl1 xl1Var, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws NotFoundException {
        return d(xl1Var, i, i2, ree.b(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16));
    }

    @Override // com.oplus.aiunit.vision.uj8
    public xl1 d(xl1 xl1Var, int i, int i2, ree reeVar) throws NotFoundException {
        if (i <= 0 || i2 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        xl1 xl1Var2 = new xl1(i, i2);
        int i3 = i * 2;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i2; i4++) {
            float f = i4 + 0.5f;
            for (int i5 = 0; i5 < i3; i5 += 2) {
                fArr[i5] = (i5 / 2) + 0.5f;
                fArr[i5 + 1] = f;
            }
            reeVar.f(fArr);
            uj8.a(xl1Var, fArr);
            for (int i6 = 0; i6 < i3; i6 += 2) {
                try {
                    if (xl1Var.e((int) fArr[i6], (int) fArr[i6 + 1])) {
                        xl1Var2.p(i6 / 2, i4);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
        }
        return xl1Var2;
    }
}
