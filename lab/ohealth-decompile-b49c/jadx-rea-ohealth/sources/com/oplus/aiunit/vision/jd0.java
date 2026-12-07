package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes7.dex */
public class jd0 extends g41<ti8, ti8> {
    public jd0(List<gla<ti8>> list) {
        super(e(list));
    }

    public static gla<ti8> d(gla<ti8> glaVar) {
        ti8 ti8Var = glaVar.b;
        ti8 ti8Var2 = glaVar.c;
        if (ti8Var == null || ti8Var2 == null || ti8Var.d().length == ti8Var2.d().length) {
            return glaVar;
        }
        float[] fArrF = f(ti8Var.d(), ti8Var2.d());
        return glaVar.b(ti8Var.a(fArrF), ti8Var2.a(fArrF));
    }

    public static List<gla<ti8>> e(List<gla<ti8>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, d(list.get(i)));
        }
        return list;
    }

    public static float[] f(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    @Override // com.oplus.aiunit.vision.le0
    public jb1<ti8, ti8> a() {
        return new vi8(this.a);
    }

    @Override // com.oplus.aiunit.vision.g41, com.oplus.aiunit.vision.le0
    public /* bridge */ /* synthetic */ List b() {
        return super.b();
    }

    @Override // com.oplus.aiunit.vision.g41, com.oplus.aiunit.vision.le0
    public /* bridge */ /* synthetic */ boolean c() {
        return super.c();
    }

    @Override // com.oplus.aiunit.vision.g41
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
